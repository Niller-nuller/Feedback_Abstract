public class PoliticalDictator extends Leader implements PowerActions {
    private final String partyName;

    public PoliticalDictator(String name, String country, int yearsInPower, String partyName) {
       super(name, country, yearsInPower);
       this.partyName = partyName;
   }
   @Override
    public void giveSpeech(){
        System.out.println(getName() + " giver en tale om hvor meget han elsker demokrati");
   }
   @Override
    public void implementPolicy(){
        System.out.println(getName() + " implementer politik imod minoriteter");
   }
   @Override
    public void repressOpposition(){
        System.out.println(getName() + " undertrykker oppositionen ved brug af politisk knep");
   }
   @Override
    public void holdParade(){
        System.out.println(getName() + " holder en politisk parade");
   }
   @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Party: " + getPartyName());
    }
    public String getPartyName() {
        return partyName;
    }
}
