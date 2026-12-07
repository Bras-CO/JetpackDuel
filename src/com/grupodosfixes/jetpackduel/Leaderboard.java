package com.grupodosfixes.jetpackduel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.*;

public final class Leaderboard {

    public static final int MAX_ENTRIES = 5;

    private final Path file;
    private final List<Entry> entries = new ArrayList<>();

    public Leaderboard(Path file) throws IOException {
        this.file = file;
        load();
    }

    public List<Entry> getEntries() {
        return Collections.unmodifiableList(new ArrayList<>(entries));
    }

    public boolean qualifies(int completedRounds, long durationMillis) {
        if (completedRounds <= 0 || durationMillis < 0) {
            return false;
        }

        if (entries.size() < MAX_ENTRIES) {
            return true;
        }

        Entry worstEntry = entries.get(entries.size() - 1);
        return completedRounds > worstEntry.getCompletedRounds()
                || (completedRounds == worstEntry.getCompletedRounds()
                && durationMillis < worstEntry.getDurationMillis());
    }

    public void addScore(String name, int completedRounds, long durationMillis) throws IOException {
        if (name == null || !name.matches("[A-Z0-9]{3}")) {
            throw new IllegalArgumentException("Name must be exactly three uppercase letters or digits.");
        }
        if (durationMillis < 0) {
            throw new IllegalArgumentException("Run duration cannot be negative.");
        }
        if (!qualifies(completedRounds, durationMillis)) {
            throw new IllegalArgumentException("Score does not qualify for the leaderboard.");
        }

        List<Entry> updatedEntries = new ArrayList<>(entries);
        updatedEntries.add(new Entry(name, completedRounds, durationMillis));
        sortAndTrim(updatedEntries);
        save(updatedEntries);

        entries.clear();
        entries.addAll(updatedEntries);
    }

    private void load() throws IOException {
        if (!Files.exists(file)) {
            return;
        }

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        boolean hasLegacyRows = false;
        boolean hasTimedRows = false;

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }

            int columnCount = line.split(",", -1).length;
            if (columnCount == 2) {
                hasLegacyRows = true;
            } else if (columnCount == 3) {
                hasTimedRows = true;
            } else {
                throw new IOException("Invalid leaderboard row: " + line);
            }
        }

        if (hasLegacyRows && hasTimedRows) {
            throw new IOException("Leaderboard contains mixed old and timed data.");
        }

        if (hasLegacyRows) {
            save(Collections.emptyList());
            return;
        }

        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(",", -1);
            if (!fields[0].matches("[A-Z0-9]{3}")) {
                throw new IOException("Invalid leaderboard name on line " + lineNumber);
            }

            int completedRounds;
            long durationMillis;
            try {
                completedRounds = Integer.parseInt(fields[1]);
                durationMillis = Long.parseLong(fields[2]);
            } catch (NumberFormatException exception) {
                throw new IOException("Invalid leaderboard data on line " + lineNumber, exception);
            }

            if (completedRounds <= 0 || durationMillis < 0) {
                throw new IOException("Invalid leaderboard data on line " + lineNumber);
            }

            entries.add(new Entry(fields[0], completedRounds, durationMillis));
        }

        sortAndTrim(entries);
    }


    private void save(List<Entry> scores) throws IOException {
        Path absoluteFile = file.toAbsolutePath();
        Path directory = absoluteFile.getParent();
        Files.createDirectories(directory);

        Path temporaryFile = Files.createTempFile(directory, "leaderboard-", ".tmp");
        try {
            List<String> lines = new ArrayList<>();
            for (Entry entry : scores) {
                lines.add(entry.getName() + "," + entry.getCompletedRounds() + "," + entry.getDurationMillis());
            }

            Files.write(
                    temporaryFile,
                    lines,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

            try {
                Files.move(
                        temporaryFile,
                        absoluteFile,
                        StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING
                );
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(
                        temporaryFile,
                        absoluteFile,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    private void sortAndTrim(List<Entry> scores) {
        scores.sort(Comparator.comparingInt(Entry::getCompletedRounds).reversed().thenComparingLong(Entry::getDurationMillis));

        while (scores.size() > MAX_ENTRIES) {
            scores.remove(scores.size() - 1);
        }
    }

    public static final class Entry {
        private final String name;
        private final int completedRounds;
        private final long durationMillis;

        public Entry(String name, int completedRounds, long durationMillis) {
            this.name = name;
            this.completedRounds = completedRounds;
            this.durationMillis = durationMillis;
        }

        public String getName() {
            return name;
        }

        public int getCompletedRounds() {
            return completedRounds;
        }

        public long getDurationMillis() {
            return durationMillis;
        }
    }
}
