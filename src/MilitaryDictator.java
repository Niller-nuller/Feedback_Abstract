public class MilitaryDictator extends Leader implements PowerActions {
    private final String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;

    }
    @Override
    public void giveSpeech() { System.out.println(getName() + " Military dictator give speech"); }

    @Override
    public void implementPolicy() {
        System.out.println(getName() + " indfører en streng militærlov");
    }

    @Override
    public void repressOpposition() { System.out.println(getName() + " bruger hæren til at undertrykke oppositionen."); }

    @Override
    public void holdParade () { System.out.println(getName() + " holder en stor militærparade med tanks og fly");}

    public String getMilitaryRank() { return militaryRank; }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Rank: " + getMilitaryRank() );
    }
}
