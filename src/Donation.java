public class Donation {
    private Donor donor;
    private Charity charity;
    private int amount;

    public Donation(Donor donor, Charity charity, int amount) {
        setDonor(donor);
        setCharity(charity);
        setAmount(amount);
    }

    public Donor getDonor() {
        return donor;
    }

    public final void setDonor(Donor donor) {
        if (donor == null) {
            throw new IllegalArgumentException("Donor is required");
        }
        this.donor = donor;
    }

    public Charity getCharity() {
        return charity;
    }

    public final void setCharity(Charity charity) {
        if (charity == null) {
            throw new IllegalArgumentException("Charity is required");
        }
        this.charity = charity;
    }

    public int getAmount() {
        return amount;
    }

    public final void setAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return donor + " donated to " + charity + ": " + amount + " KZT";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Donation other = (Donation) obj;
        return donor.equals(other.donor) && charity.equals(other.charity) && amount == other.amount;
    }

    @Override
    public int hashCode() {
        int result = donor.hashCode();
        result = 31 * result + charity.hashCode();
        result = 31 * result + amount;
        return result;
    }
}
