public abstract class Leader {
    private final String name;
    private final String country;
    private final int yearsInPower;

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
        System.out.println("Navn: " + getName());
        System.out.println("Land: " + getCountry());
        System.out.println("År ved magten: " + getYearsInPower());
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
