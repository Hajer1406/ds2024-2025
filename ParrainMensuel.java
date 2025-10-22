package ds2024;

public class ParrainMensuel extends Parrain {
	private double virementMensuel;
	public ParrainMensuel(String nom,String prenom,int age,double virementMensuel) {
		super(nom,prenom,age);
		this.virementMensuel=virementMensuel;
	}
	public double calculerVirementTotal() {
		return virementMensuel * getnbreEnfantsParraines();
	}
	public void afficherInfos() {
		super.afficherInfos();
		System.out.println("Le montant total du virement mensuel : "+calculerVirementTotal());
	}
	public double getvirementMensuel() {
		return virementMensuel;
	}
}
