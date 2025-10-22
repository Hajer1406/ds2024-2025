package ds2024;

public class Enfant extends Personne {
	private static int compteur=1;
	private int idEnfant;
	private String classe;
	public Enfant(String nom, String prenom, int age) {
		super(nom, prenom, age);
		this.idEnfant=compteur++;
		this.classe="";
	}
	public Enfant(String nom, String prenom, int age, String classe) {
		super(nom, prenom, age);
		this.idEnfant=compteur++;
		this.classe=classe;
	}
	public void afficherInfos() {
		super.afficherInfos();
		System.out.println("ID Enfant: "+idEnfant+", Classe scolaire: " + classe);
	}
	public String getClasse() {
		return this.classe;
	}
}