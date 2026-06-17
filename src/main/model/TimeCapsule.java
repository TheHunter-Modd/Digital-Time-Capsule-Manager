package main.model;

import java.time.LocalDateTime;

public class TimeCapsule {
    private int id;
    private String creatorName;
    private String message;
    private LocalDateTime unlockDateTime;
    private String category;

    public TimeCapsule(int id, String creatorName, String message, LocalDateTime unlockDateTime, String category) {
        this.id = id;
        this.creatorName = creatorName;
        this.message = message;
        this.unlockDateTime = unlockDateTime;
        this.category = category;
    }

    public int getId() { return id; }
    public String getCategory() { return category; }
    public LocalDateTime getUnlockDateTime() { return unlockDateTime; }
    public String getCreatorName() { return creatorName; }

    // Dynamic time check
    public boolean isUnlocked() {
        return LocalDateTime.now().isAfter(this.unlockDateTime);
    }

    public String readMessage() {
        if (isUnlocked()) {
            return this.message;
        }
        return "[SEALED]";
    }

    // Used by FileHandler to save to text file
    @Override
    public String toString() {
        return id + "|" + creatorName + "|" + message + "|" + unlockDateTime + "|" + category;
    }
}