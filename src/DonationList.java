import java.util.Arrays;

public class DonationList {
    private final Donation[] donations;

    public DonationList(Donation[] donations) {
        this.donations = donations.clone();
    }

    public Donation findByDonorName(String name) {
        for (Donation donation : donations) {
            if (donation.getDonor().getName().equals(name)) {
                return donation;
            }
        }
        return null;
    }

    public Donation[] filterByCharity(Charity charity) {
        Donation[] matches = new Donation[donations.length];
        int count = 0;

        for (Donation donation : donations) {
            if (donation.getCharity().equals(charity)) {
                matches[count] = donation;
                count++;
            }
        }
        return Arrays.copyOf(matches, count);
    }

    public Donation[] sortByAmount() {
        Donation[] sorted = donations.clone();

        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                if (sorted[j].getAmount() > sorted[j + 1].getAmount()) {
                    Donation temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }
}
