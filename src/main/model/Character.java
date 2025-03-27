package model;

import java.io.File;


// Character class represents a non-playable character (NPC) with a name, trait, file of events,
// and friendship level. Manages the character progression through events and interactions with the player based on
// the user's choices during events. 
//
// Attributes:
// - name: The character's name.
// - trait: A unique trait or characteristic of the character.
// - friendship: The current friendship level with the player, which is bounded between -50 and 100.
// - eventCounter: The number of events that have occurred with the character.
// - threshold: A value that determines when certain events can occur or conditions are met.
// - events: A file containing the events associated with this character.
//
// Methods:
// - nextEvent: Advances the event counter by one
// - setEvent: Sets the event counter to a specific value
// - greatChoice, goodChoice, fairChoice, questionableChoice, poorChoice, badChoice, horribleChoice: 
//   Methods for modifying the character's friendship based on player choices
// - resetFriendship: Resets the character's friendship level to the initial value
// - setFriendship: Manually setting the friendship level, ensuring it stays within the valid range
 
public class Character {

    public static final int INITIAL_FRIENDSHIP = 0;
    public static final int INITIAL_EVENT_COUNTER = 0;
    private String name;
    private String trait;
    private int friendship;
    private int eventCounter;
    private int threshold;
    private File events;

    // EFFECTS: constructs character with name, trait, INITIAL_FRIENDSHIP,
    // and INITIAL_EVENT_COUNTER
    public Character(String name, String trait, int threshold, File events) {
        this.name = name;
        this.trait = trait;
        this.friendship = INITIAL_FRIENDSHIP;
        eventCounter = INITIAL_EVENT_COUNTER;
        this.threshold = threshold;
        this.events = events;
    }

    public int getThreshold() {
        return threshold;
    }

    public File getEvents() {
        return events;
    }

    public int getEventCount() {
        return eventCounter;
    }

    public String getName() {
        return name;
    }

    public String getTrait() {
        return trait;
    }

    public int getFriendship() {
        return friendship;
    }

    // MODIFIES: this
    // EFFECTS: increases eventCount by 1, up to 6
    public void nextEvent() {
        if (eventCounter < 5) {
            eventCounter++;
            EventLog.getInstance().logEvent(new Event("character event increased by 1"));
        } else {
            eventCounter = 100;
        }
    }

    // REQUIRES: eventCounter >= 0 and eventCounter <= 6
    // MODIFIES: this
    // EFFECTS: sets this.eventCounter to eventCounter
    public void setEvent(int eventCount) {
        this.eventCounter = eventCount;
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 30
    // friendship must stay between -50 and 100
    public void greatChoice() {
        if ((friendship + 30) <= 100) {
            friendship += 30;
        } else {
            friendship = 100;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 20
    // friendship must stay between -50 and 100
    public void goodChoice() {
        if ((friendship + 20) <= 100) {
            friendship += 20;
        } else {
            friendship = 100;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship increases by 10
    // friendship must stay between -50 and 100
    public void fairChoice() {
        if ((friendship + 10) <= 100) {
            friendship += 10;
        } else {
            friendship = 100;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 10
    // friendship must stay between -50 and 100
    public void questionableChoice() {
        if ((friendship - 10) >= -50) {
            friendship -= 10;
        } else {
            friendship = -50;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 20
    // friendship must stay between -50 and 100
    public void poorChoice() {
        if ((friendship - 20) >= -50) {
            friendship -= 20;
        } else {
            friendship = -50;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 30
    // friendship must stay between -50 and 100
    public void badChoice() {
        if ((friendship - 30) >= -50) {
            friendship -= 30;
        } else {
            friendship = -50;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship decreases by 70
    // friendship must stay between -50 and 100
    public void horribleChoice() {
        if ((friendship - 70) >= -50) {
            friendship -= 70;
        } else {
            friendship = -50;
        }
    }

    // MODIFIES: this
    // EFFECTS: friendship reset to INITIAL_FRIENDSHIP
    public void resetFriendship() {
        friendship = INITIAL_FRIENDSHIP;
    }

    // REQUIRES: friendship >= -50 and friendship <= 100
    // MODIFIES: this
    // EFFECTS: this.friendship set to friendship
    // friendship must stay between -50 and 100
    public void setFriendship(int friendship) {
        this.friendship = friendship;
    }

}
