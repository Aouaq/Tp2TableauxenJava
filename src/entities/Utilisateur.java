package entities;

public class Utilisateur extends Personne {
	private String login;
	private String password;
	private String service;
	private Profil profil;

	public Utilisateur(String nom, String prenom, String mail, String telephone, double salaire, String login,
			String password, String service, Profil profil) {

		super(nom, prenom, mail, telephone, salaire);

		this.login = login;
		this.password = password;
		this.service = service;
		this.profil = profil;
	}

	public double calculerSalaire() {
		if (this.profil.getCode() == "MN")
			return super.calculerSalaire() + 0.1 * super.calculerSalaire();
		else if (this.profil.getCode() == "DG")
			return super.calculerSalaire() + 0.4 * super.calculerSalaire();
		else
			return super.calculerSalaire();

	}

}
