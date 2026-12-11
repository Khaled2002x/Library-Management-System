package org.example.LibraryItem;
public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title, "Magazine", 0,0.25);

        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Invalid issue");
        }

        this.issueNumber = issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}