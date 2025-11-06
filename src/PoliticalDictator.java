public class PoliticalDictator extends Leader implements PowerActions {
   String partyName;
    public PoliticalDictator(String name, String country, int yearsInPower, String partyName) {
       super(name, country, yearsInPower);
       this.partyName = partyName;
   }
   @Override
    public void giveSpeech(){
        System.out.println(name + " giver en tale om hvor meget han elsker demokrati");
   }
   @Override
    public void implementPolicy(){
        System.out.println(name + " implementer politik imod minoriteter");
   }
   @Override
    public void repressOpposition(){
        System.out.println(name + " undertrykker oppositionen ved brug af politisk knep");
   }
   @Override
    public void holdParade(){
        System.out.println(name + " holder en politisk parade");
   }
   @Override
    public void printDetails(){
            System.out.println("Navn: " + name);
            System.out.println("Land: " + country);
            System.out.println("År ved magten: " + yearsInPower);
            System.out.println("Party: " + partyName);
    }
}
