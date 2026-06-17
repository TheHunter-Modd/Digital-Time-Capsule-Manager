package main.service;

import main.model.TimeCapsule; // THE MAP TO FIND TIMECAPSULE
import main.exception.CapsuleLockedException; // THE MAP TO FIND YOUR EXCEPTION
import java.time.LocalDateTime;
import java.util.ArrayList;

public class CapsuleManager {
    private ArrayList<TimeCapsule> capsules;
    private int nextId;

    public CapsuleManager() {
        this.capsules = new ArrayList<>();
        this.nextId = 1;
    }

    public void addCapsule(String creator, String msg, LocalDateTime unlockDate, String category) {
        TimeCapsule newCapsule = new TimeCapsule(nextId, creator, msg, unlockDate, category);
        capsules.add(newCapsule);
        nextId++;
    }

    public ArrayList<TimeCapsule> getAllCapsules() {
        return capsules;
    }

    public String openCapsule(int id) throws CapsuleLockedException {
        for (TimeCapsule tc : capsules) {
            if (tc.getId() == id) {
                if (!tc.isUnlocked()) {
                    throw new CapsuleLockedException("Access Denied! This capsule is sealed until: " + tc.getUnlockDateTime());
                }
                return tc.readMessage();
            }
        }
        return "Error: Capsule ID not found.";
    }

    // This is used when loading from the file so IDs don't overlap
    public void loadExistingCapsules(ArrayList<TimeCapsule> loadedCapsules) {
        this.capsules = loadedCapsules;
        int maxId = 0;
        for (TimeCapsule tc : capsules) {
            if (tc.getId() > maxId) {
                maxId = tc.getId();
            }
        }
        this.nextId = maxId + 1;
    }
}