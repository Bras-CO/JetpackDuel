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

    public boolean qualifies(int completedRounds) {
        if (completedRounds <= 0) {
            return false;
        }

        return entries.size() < MAX_ENTRIES || completedRounds > entries.get(entries.size() - 1).getCompletedRounds();
    }

    public void addScore(String name, int completedRounds) throws IOException {
        if (name == null || !name.matches("[A-Z0-9]{3}")) {
            throw new IllegalArgumentException("Name must be exactly three uppercase letters or digits.");
        }
        if (!qualifies(completedRounds)) {
            throw new IllegalArgumentException("Score does not qualify for the leaderboard.");
        }

        List<Entry> updatedEntries = new ArrayList<>(entries);
        updatedEntries.add(new Entry(name, completedRounds));
        sortAndTrim(updatedEntries);
        save(updatedEntries);

        entries.clear();
        entries.addAll(updatedEntries);
    }

    private void load() throws IOException {
        if (!Files.exists(file)) {
            return;
        }

        int lineNumber = 0;
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(",", -1);
            if (fields.length != 2 || !fields[0].matches("[A-Z0-9]{3}")) {
                throw new IOException("Invalid leaderboard entry on line " + lineNumber);
            }

            int completedRounds;
            try {
                completedRounds = Integer.parseInt(fields[1]);
            } catch (NumberFormatException exception) {
                throw new IOException("Invalid score on leaderboard line " + lineNumber, exception);
            }

            if (completedRounds <= 0) {
                throw new IOException("Invalid score on leaderboard line " + lineNumber);
            }

            entries.add(new Entry(fields[0], completedRounds));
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
                lines.add(entry.getName() + "," + entry.getCompletedRounds());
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
        scores.sort(Comparator.comparingInt(Entry::getCompletedRounds).reversed());

        while (scores.size() > MAX_ENTRIES) {
            scores.remove(scores.size() - 1);
        }
    }

    public static final class Entry {
        private final String name;
        private final int completedRounds;

        public Entry(String name, int completedRounds) {
            this.name = name;
            this.completedRounds = completedRounds;
        }

        public String getName() {
            return name;
        }

        public int getCompletedRounds() {
            return completedRounds;
        }
    }
}
