package entities;

public class Personne {
	protected int id;
	protected String nom;
	protected String prenom;
	protected String mail;
	protected String telephone;
	protected double salaire;

	private static int comp;

	public Personne(String nom, String prenom, String mail, String telephone, double salaire) {
		this.id = ++comp;
		this.nom = nom;
		this.prenom = prenom;
		this.mail = mail;
		this.telephone = telephone;
		this.salaire = salaire;
	}

	public double calculerSalaire() {
		return this.salaire;
	}

	public void affiche() {
		System.out.println("Je suis " + this.nom + " " + this.prenom + " mon email " + this.mail + " mon telephone "
				+ this.telephone + " mon salaire est : " + calculerSalaire());
	}

}
