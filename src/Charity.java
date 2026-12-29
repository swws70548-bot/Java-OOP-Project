public class Charity {
    private String name;
    private String purpose;

    public Charity(String name, String purpose) {
        setName(name);
        setPurpose(purpose);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Charity name is required");
        }
        this.name = name;
    }

    public String getPurpose() {
        return purpose;
    }

    public final void setPurpose(String purpose) {
        if (purpose == null || purpose.length() == 0) {
            throw new IllegalArgumentException("Purpose is required");
        }
        this.purpose = purpose;
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return name + " (" + purpose + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Charity other = (Charity) obj;
        return name.equals(other.name) && purpose.equals(other.purpose);
    }

    @Override
    public int hashCode() {
        return 31 * name.hashCode() + purpose.hashCode();
    }
}
