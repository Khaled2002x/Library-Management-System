package org.example.Member;

public  class Member {
    private final int MembershipID;
    private final String name;
    private String typeName;
    private int borrowingLimit;
    private int heldCount;

    Member(int MembershipID, String name,
           String typeName, int borrowingLimit) {
        if (MembershipID <= 0) {
            throw new IllegalArgumentException("Invalid membership ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }

        if (borrowingLimit <= 0) {
            throw new IllegalArgumentException("Invalid borrowing limit");
        }

        this.MembershipID = MembershipID;
        this.name = name;
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    public String getTypeName() {
        return typeName;
    }

    public String getName() {
        return name;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }

    public int getMembershipID() {
        return MembershipID;
    }

    public boolean canBorrow() {
        return heldCount < borrowingLimit;
    }

    public void setBorrowingLimit(int borrowingLimit) {
        this.borrowingLimit = borrowingLimit;
    }

    public void setHeldCount(int heldCount) {
        this.heldCount = heldCount;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public void addBorrowed() {
        if (canBorrow()) {
            this.heldCount++;
        }
    }

    public void removeBorrowed() {
        if (getHeldCount() > 0) {
            this.heldCount--;
        }
    }

    public String getExtraDetail(){
        return "";
    };

    public String getSummary() {
        return typeName +
                " | ID: " + getMembershipID() +
                " | Name: " + name +
                " | " + getExtraDetail() +
                " | Held: " + heldCount + "/" + borrowingLimit;
    }
}


