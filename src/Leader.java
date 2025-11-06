public abstract class Leader {
    protected String name;
    protected String country;
    protected int yearsInPower;

    public Leader(String name, String country, int yearsInPower) {
        this.name = name;
        this.country = country;
        this.yearsInPower = yearsInPower;
    }

    public abstract void giveSpeech();

    public void printDetails() {
        System.out.println("Navn: " + name);
        System.out.println("Land: " + country);
        System.out.println("År ved magten: " + yearsInPower);
    }
}
