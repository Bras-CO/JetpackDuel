package com.grupodosfixes.jetpackduel.input;


import com.codeforall.online.simplegraphics.keyboard.Keyboard;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.codeforall.online.simplegraphics.keyboard.KeyboardEventType;
import com.codeforall.online.simplegraphics.keyboard.KeyboardHandler;

import java.util.HashSet;
import java.util.Set;

public class GameKeyboard implements KeyboardHandler {

    private Keyboard keyboard;
    private boolean spaceHeld = false;
    private final Set<Integer> pressedKeys = new HashSet<>();

    public void init() {
        //keyboard needs reference to the keyboard handler
        keyboard = new Keyboard(this);

        //set up the events
        //input from the user is called an event
        KeyboardEvent spacePressed = new KeyboardEvent();
        KeyboardEvent spaceReleased = new KeyboardEvent();

        //set the keys
        spacePressed.setKey(KeyboardEvent.KEY_SPACE);
        spaceReleased.setKey(KeyboardEvent.KEY_SPACE);

        //set which sort of event the key should handle
        spacePressed.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        spaceReleased.setKeyboardEventType(KeyboardEventType.KEY_RELEASED);

        //keyboard should listen to events
        keyboard.addEventListener(spacePressed);
        keyboard.addEventListener(spaceReleased);
        addPressedEvent(KeyboardEvent.KEY_UP);
        addPressedEvent(KeyboardEvent.KEY_DOWN);
        addPressedEvent(KeyboardEvent.KEY_LEFT);
        addPressedEvent(KeyboardEvent.KEY_RIGHT);
        addPressedEvent(KeyboardEvent.KEY_ENTER);
        addPressedEvent(KeyboardEvent.KEY_ESC);
    }

    @Override
    public void keyPressed(KeyboardEvent keyboardEvent) {
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_SPACE) {
            spaceHeld = true;
        }

        pressedKeys.add(keyboardEvent.getKey());

    }

    @Override
    public void keyReleased(KeyboardEvent keyboardEvent) {
        if (keyboardEvent.getKey() == KeyboardEvent.KEY_SPACE) {
            spaceHeld = false;
        }
    }

    public boolean isSpaceHeld() {
        return spaceHeld;
    }

    private void addPressedEvent(int key) {
        KeyboardEvent event = new KeyboardEvent();
        event.setKey(key);
        event.setKeyboardEventType(KeyboardEventType.KEY_PRESSED);
        keyboard.addEventListener(event);
    }

    public boolean wasPressed(int key) {
        return pressedKeys.remove(key);
    }

    public void clearPressedKeys() {
        pressedKeys.clear();
        spaceHeld = false;
    }

}
