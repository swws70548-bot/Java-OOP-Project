public class Main {
    public static void main(String[] args) {
        Donor donor1 = new Donor("Aigerim", "Astana");
        Donor donor2 = new Donor("Timur", "Almaty");
        Donor donor3 = new Donor("Erkin", "Aktau");

        Charity charity1 = new Charity("School Fund", "Buy school supplies");
        Charity charity2 = new Charity("Animal Shelter", "Buy food for animals");

        Donation donation1 = new Donation(donor1, charity1, 5000);
        Donation donation2 = new Donation(donor2, charity2, 3000);
        Donation donation3 = new Donation(donor3, charity2, 2000);
        Donation donation4 = new MonthlyDonation(donor1, charity2, 1000);

        Donation[] donations = {donation1, donation2, donation3, donation4};
        DonationList list = new DonationList(donations);

        System.out.println("Donations by amount:");
        for (Donation donation : list.sortByAmount()) {
            donation.printInfo();
        }

        System.out.println();
        System.out.println("Donations to " + charity2.getName() + ":");
        for (Donation donation : list.filterByCharity(charity2)) {
            donation.printInfo();
        }

        System.out.println();
        String name = "Erkin";
        System.out.println("Search for " + name + ":");
        Donation found = list.findByDonorName(name);
        if (found != null) {
            found.printInfo();
        } else {
            System.out.println("Donation not found.");
        }
    }
}
