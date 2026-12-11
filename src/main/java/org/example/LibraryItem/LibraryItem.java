package org.example.LibraryItem;

public abstract class LibraryItem {
    private int catalogueId;
    private String title;
    private int borrowerId;
    private final String typeName;
    private final double dailyLateFee;

    LibraryItem(int catalogueId, String title, String typeName, int borrowerId, double dailyLateFee) {
        if (catalogueId < 0) {
            throw new IllegalArgumentException("catalogueId cannot be lower than 0");
        }
        this.catalogueId = catalogueId;
        if (title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        this.title = title;
        if (borrowerId < 0) {
            throw new IllegalArgumentException("borrowerId can not be lower than 0");
        }
        this.borrowerId = borrowerId;
        if (typeName.isBlank()) {
            throw new IllegalArgumentException("typeName can not be null");

        }
        this.typeName = typeName;
        if (dailyLateFee < 0) {
            throw new IllegalArgumentException("dailyLateFee cannot be lower than 0");
        }

        this.dailyLateFee = dailyLateFee;


    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public boolean isAvailable() {
        return this.borrowerId == 0;
    }

    ;

    public boolean borrowBy(int memberId) {
        if (memberId < 0 || !isAvailable()) {
            return false;
        }
        this.borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId < 0 || borrowerId != memberId) {
            return false;
        }
        this.borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("daysLate can not be lower than zero");
        }
        return this.dailyLateFee * daysLate;
    }

    public abstract String getExtraDetail();

    public String getSummary() {
        String status = isAvailable()
                ? "Available"
                : "Borrowed by Member: " + borrowerId;

        return typeName + " | ID: " + catalogueId
                + " | Title: " + title
                + " | " + getExtraDetail()
                + " | " + status;
    }

    public void setBorrowerId(int borrowerId) {
        if (borrowerId < 0) throw new IllegalArgumentException("borrowerId must be greeter than zero");
        this.borrowerId = borrowerId;
    }

    public void setCatalogueId(int catalogueId) {
        if (catalogueId < 0) throw new IllegalArgumentException("catalogueId must be greeter than zero");

        this.catalogueId = catalogueId;
    }
}
