public class Main {
    public static void main(String[] args) {
        Donor donor1 = new Donor("Aigerim", "Astana");
        Donor donor2 = new Donor("Timur", "Almaty");

        Charity charity1 = new Charity("School Fund", "Buy school supplies");
        Charity charity2 = new Charity("Animal Shelter", "Buy food for animals");

        Donation donation1 = new Donation(donor1, charity1, 5000);
        Donation donation2 = new Donation(donor2, charity2, 3000);

        donation1.printInfo();
        System.out.println();
        donation2.printInfo();
        System.out.println();

        if (donation1.getAmount() > donation2.getAmount()) {
            System.out.println(donor1.getName() + " donated more.");
        } else if (donation1.getAmount() < donation2.getAmount()) {
            System.out.println(donor2.getName() + " donated more.");
        } else {
            System.out.println("Both donors donated the same amount.");
        }
    }
}
