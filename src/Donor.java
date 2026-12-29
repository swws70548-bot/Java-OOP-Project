public class Donor {
    private String name;
    private String city;

    public Donor(String name, String city) {
        setName(name);
        setCity(city);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Donor name is required");
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public final void setCity(String city) {
        if (city == null || city.length() == 0) {
            throw new IllegalArgumentException("City is required");
        }
        this.city = city;
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return name + " from " + city;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Donor other = (Donor) obj;
        return name.equals(other.name) && city.equals(other.city);
    }

    @Override
    public int hashCode() {
        return 31 * name.hashCode() + city.hashCode();
    }
}
