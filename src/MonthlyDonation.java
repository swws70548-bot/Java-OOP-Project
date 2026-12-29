public class MonthlyDonation extends Donation {
    public MonthlyDonation(Donor donor, Charity charity, int amount) {
        super(donor, charity, amount);
    }

    @Override
    public String toString() {
        return super.toString() + " per month";
    }
}
