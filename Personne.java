package ds2024;

public class Personne {
	protected String nom;
	protected String prenom;
	protected int age;
	public Personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
	public void afficherInfos() {
		System.out.println("Nom: " + nom + ", Prénom: "+prenom+ ", Age: "+age);
	}
	public void setAge(int age) {
		if(age>0) {
			this.age=age;
		}
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public int getAge() {
		return age;
	}
}