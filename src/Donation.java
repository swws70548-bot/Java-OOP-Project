public class Donation {
    private Donor donor;
    private Charity charity;
    private int amount;

    public Donation(Donor donor, Charity charity, int amount) {
        this.donor = donor;
        this.charity = charity;
        this.amount = amount;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }

    public Charity getCharity() {
        return charity;
    }

    public void setCharity(Charity charity) {
        this.charity = charity;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void printInfo() {
        donor.printInfo();
        charity.printInfo();
        System.out.println("Amount: " + amount + " KZT");
    }
}
