import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MilitaryDictator zod = new MilitaryDictator("General Zod", "Krypton", 15, "General");
        PoliticalDictator palpatine = new PoliticalDictator("Chancellor Palpatine", "Det Galaktiske imperium", 20, "Imperial Party");

        List<Leader> leaders = new ArrayList<>();
        leaders.add(zod); // En måde til at tilføjerer eksiterende objecter til en arrayliste.
        leaders.add(palpatine);

        System.out.println("DIKTATORERNES HIERAKI");

        // Kalder alle fælles metoder (Polymorf)
        for (Leader l : leaders) {
            l.printDetails();
            l.giveSpeech();
            System.out.println();
        }

        // Bruger instanceof for at kalde PowerActions
        for (Leader l : leaders) {
            if (l instanceof PowerActions p) {
                p.implementPolicy();
                p.repressOpposition();
                p.holdParade();

            }
        }
    }
}
