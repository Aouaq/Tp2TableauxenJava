package test;

import entities.Profil;
import entities.Utilisateur;

public class Test {

	public static void main(String[] args) {
		Profil[] profils = new Profil[5];
		profils[0] = new Profil("CP", "Chef de projet");
		profils[1] = new Profil("MN", "Manager");
		profils[2] = new Profil("DP", "Directeur de projet");
		profils[3] = new Profil("DRH", "Directeur des ressources humaines");
		profils[4] = new Profil("DG", "Directeur général");

		Utilisateur[] utilisateurs = new Utilisateur[3];

		utilisateurs[0] = new Utilisateur("Safi", "Ali", "safi@gmail.com", "05674567", 1000, "safi", "password", "info",
				profils[1]);
		utilisateurs[1] = new Utilisateur("Rami", "Amal", "safi@gmail.com", "05674567", 1000, "safi", "password",
				"info", profils[4]);
		utilisateurs[2] = new Utilisateur("Alami", "Samir", "safi@gmail.com", "05674567", 1000, "safi", "password",
				"info", profils[0]);

		for (Utilisateur u : utilisateurs)
			u.affiche();

	}

}
