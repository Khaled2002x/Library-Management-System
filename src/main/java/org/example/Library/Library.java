package org.example.Library;

import org.example.LibraryItem.LibraryItem;
import org.example.Member.Member;

public class Library {
    private LibraryItem[] LibraryItem = new LibraryItem[10];
    private Member members[] = new Member[10];
    private int libraryItemcounts = 0;
    private int memberCounts = 0;

    public int getLibraryItemcounts() {
        return libraryItemcounts;
    }

    public int getMemberCounts() {
        return memberCounts;
    }

    public LibraryItem[] getLibraryItem() {
        return LibraryItem;
    }

    public Member[] getMember() {
        return members;
    }

    public Member findMember(int id) {
        if (id <= 0) return null;
        for (int i = 0; i < memberCounts; i++) {
            if (members[i].getMembershipID() == id) {
                return members[i];
            }
        }
        return null;
    }

    public LibraryItem findLibraryItem(int id) {
        if (id <= 0) return null;
        for (int i = 0; i < libraryItemcounts; i++) {
            if (LibraryItem[i].getCatalogueId() == id) {
                return LibraryItem[i];
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Invalid item.");
            return false;
        }
        if (item.getCatalogueId() <= 0 || item.getTitle().isBlank() || item.getTitle() == null) {
            System.out.println("Invalid item details.");
            return false;
        }
        if (getLibraryItemcounts() >= getLibraryItem().length) {
            System.out.println("Item catalogue is full.");
            return false;
        }
        if (findLibraryItem(item.getCatalogueId()) != null) {
            System.out.println("Item ID already exists.");
            return false;
        }
        LibraryItem[getLibraryItemcounts()] = item;
        libraryItemcounts++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Invalid member.");
            return false;
        }
        if (member.getMembershipID() <= 0 || member.getName().isBlank() || member.getName() == null) {
            System.out.println("Invalid item details.");
            return false;
        }
        if (findMember(member.getMembershipID()) != null) {
            System.out.println("member ID already exists.");
            return false;
        }
        if (memberCounts >= members.length) {
            System.out.println("members is full.");
            return false;
        }
        members[memberCounts] = member;
        memberCounts++;
        return true;
    }

    public boolean borrowItem(int memberId, int itemId) {
        if (memberId <= 0 || itemId <= 0) {
            System.out.println("invalid credentials");
            return false;
        }
        Member member = findMember(memberId);
        LibraryItem item = findLibraryItem(itemId);
        if (member == null) {
            System.out.println("member not exist");
            return false;
        }
        if (item == null) {
            System.out.println("item not exist");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("item not available");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("member can not borrow");
            return false;
        }
        if (!item.borrowBy(memberId)) {
            System.out.println("failed");
            return false;
        }
        ;
        member.addBorrowed();
        return true;
    }
public double returnItem(int memberId,int itemId,int daysLate){
    Member member = findMember(memberId);
    LibraryItem item = findLibraryItem(itemId);

    if (member == null) {
        System.out.println("Member not found.");
        return -1.0;
    }

    if (item == null) {
        System.out.println("Item not found.");
        return -1.0;
    }

    if (daysLate < 0) {
        System.out.println("Invalid late days.");
        return -1.0;
    }

    if (item.getBorrowerId() != memberId) {
        System.out.println("This member does not hold this item.");
        return -1.0;
    }

    if (member.getHeldCount() <= 0) {
        System.out.println("Invalid member borrowing count.");
        return -1.0;
    }
    double calcFee=item.calculateLateFee(daysLate);
    if(!item.returnBy(memberId)){
        System.out.println("Return failed.");
        return -1.0;
    }
    member.removeBorrowed();
    return calcFee;
}
    public void displayItems() {

        if (libraryItemcounts == 0) {
            System.out.println("No items registered.");
            return;
        }

        for (int i = 0; i < libraryItemcounts; i++) {
            System.out.println(LibraryItem[i].getSummary());
        }
    }

    // Display Members
    public void displayMembers() {

        if (memberCounts == 0) {
            System.out.println("No members registered.");
            return;
        }

        for (int i = 0; i <memberCounts; i++) {
            System.out.println(members[i].getSummary());
        }
    }

}
