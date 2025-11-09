public abstract class Leader {
    private String name;
    private String country;
    private int yearsInPower;

    public Leader(String name, String country, int yearsInPower) {
        if (name == null || country == null || yearsInPower <= 0){
            throw new IllegalArgumentException();
        }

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
    public String getName() {
    return  name;
    }
    public String getCountry() {
        return  country;
    }
    public int getYearsInPower() {
        return  yearsInPower;
    }
}
