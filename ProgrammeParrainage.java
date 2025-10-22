package ds2024;

public class ProgrammeParrainage {
    public static void main(String[] args) {
        // Création des parrains
        Parrain[] parrains = new Parrain[10];
        parrains[0] = new Parrain("Ali", "Ben Ali", 40);
        parrains[1] = new Parrain("Salah", "Ben Salah", 35);
        parrains[2] = new ParrainMensuel("Tounes", "Ben Tounes", 45, 100.0);
        // Création des enfants
        Enfant[] enfants=new Enfant[1025];
        enfants[0]=new Enfant("Farah", "ben Farah", 10, " quatrième année ");
        enfants[1]=new Enfant("Amel", "ben  Amel", 12, "Sixième année");
        enfants[2]=new Enfant("Fedy", "Ben Fedy", 11, "Sixième année");
        enfants[3]=new Enfant("Sarra", "Ben Sarra", 9, "Troisième année");
        // Parrainage des enfants
        // (a)  Ali ben Ali parraine Farah
        parrains[0].ajouterEnfant(enfants[0]);
        // (b) Tounes ben Tounes parraine Amel et Fedy
        ((ParrainMensuel)parrains[2]).ajouterEnfant(enfants[1]);
        ((ParrainMensuel)parrains[2]).ajouterEnfant(enfants[2]);
        //(c)Affichage du nombre total d'enfants parrainés)
        for(int i=0;i<10;i++) {
        	if(parrains[i] !=null) {
        		System.out.println(parrains[i].getNom()+" a parrainé "+parrains[i].getnbreEnfantsParraines()+" enfants.");
        	}
        }
        //(d)Affichage des enfants parrainés en "Sixième année"
        System.out.println("Enfants parrainés en 'Sixième année' :");
        for (int i=0;i<10; i++) {
            if (parrains[i] instanceof ParrainMensuel) {
                ParrainMensuel pm=(ParrainMensuel) parrains[i];
                for (int j=0;j<pm.getnbreEnfantsParraines();j++) {
                    if (pm.mesEnfants[j].getClasse().trim().equalsIgnoreCase("Sixième année")) {
                        pm.mesEnfants[j].afficherInfos();
                    }
                }
            }
        }
        //(e)Affichage du montant total des virements mensuels pour tous les parrains mensuels 
        double total=0;
        for(int i=0;i<10;i++) {
        	if(parrains[i] instanceof ParrainMensuel) {
        		total+=((ParrainMensuel) parrains[i]).calculerVirementTotal();
        	}
        }
        System.out.println("Montant total des virements mensuels: "+total);
        }
}