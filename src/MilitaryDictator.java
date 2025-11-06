public class MilitaryDictator extends Leader implements PowerActions {
    private final String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;
    }
    @Override
    public void giveSpeech() { System.out.println(name + "Military dictator give speech"); }

    @Override
    public void implementPolicy() {
        System.out.println(name + " indfører en streng militærlov");
    }

    @Override
    public void repressOpposition() { System.out.println(name + " bruger hæren til at undertrykke oppositionen."); }

    @Override
    public void holdParade () { System.out.println(name + " holder en stor militærparade med tanks og fly");}

    public String getMilitaryRank() { return militaryRank; }

    @Override
    public void printDetails() {
        System.out.println("Navn: " + name);
        System.out.println("Rank: " + getMilitaryRank() );
        System.out.println("Land: " + country);
        System.out.println("År ved magten: " + yearsInPower);
    }
}
