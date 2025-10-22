package ds2024;

public class Parrain extends Personne{
	protected static int compteur=1;
	protected int idParrain;
	protected int nombreEnfantsParraines=0;
	protected static final int Max=100;
	protected Enfant[] mesEnfants=new Enfant[Max];
	public Parrain(String nom, String prenom, int age) {
		super(nom, prenom, age);
		this.idParrain=compteur++;
	}
	public void ajouterEnfant(Enfant enfant) {
		if(nombreEnfantsParraines<Max) {
		mesEnfants[nombreEnfantsParraines++]=enfant;
	}
	}
	public void afficherInfos() {
		super.afficherInfos();
		System.out.println("ID Parrain: "+idParrain+" Nombre d'enfants: "+nombreEnfantsParraines);
		for(int i=0;i<nombreEnfantsParraines;i++) {
			mesEnfants[i].afficherInfos();
		}
	}
	public int getnbreEnfantsParraines () {
		return nombreEnfantsParraines;
	}
}