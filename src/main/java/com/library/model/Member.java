package com.library.model;

public class Member {
    private String id;
    private String name;
    private String email;
    private String phone;
    private Address address;
    private boolean active;
    private int loanCount;
    private double fineBalance;
    private int membershipYears;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public int getLoanCount() { return loanCount; }
    public void setLoanCount(int loanCount) { this.loanCount = loanCount; }
    public double getFineBalance() { return fineBalance; }
    public void setFineBalance(double fineBalance) { this.fineBalance = fineBalance; }
    public int getMembershipYears() { return membershipYears; }
    public void setMembershipYears(int years) { this.membershipYears = years; }
        public boolean isEligibleForPromotion() {
        if (!this.active) return false;
        if (this.loanCount < 10) return false;
        if (this.fineBalance > 0) return false;
        if (this.membershipYears < 1) return false;
        return this.email != null && this.email.contains("@") && !this.email.endsWith("@spam.com");
    }
}
