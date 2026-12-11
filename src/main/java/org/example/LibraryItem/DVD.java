package org.example.LibraryItem;

public class DVD extends LibraryItem {

    private int duration;

    public DVD(int id, String title, int duration) {
        super(id, title, "DVD",0, 1.00);

        if (duration <= 0) {
            throw new IllegalArgumentException("Invalid duration");
        }

        this.duration = duration;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + duration + " minutes";
    }
}
