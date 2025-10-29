public class Film {
	protected String titre;
	protected String realisateur;
	protected String pays;
	protected int duree;
	protected int nbPlace;
	private int nbEtudiant;
	public int getNbPlace() {
		return nbPlace;
	}
	public void setNbPlace(int nbPlace) {
		this.nbPlace = nbPlace;
	}
	public void setNbEtudiant(int nbEtudiant) {
		this.nbEtudiant = nbEtudiant;
	}
	@Override
	public String toString() {
		return  titre + " de " + realisateur + " (" + pays + ") - " + duree + "min." ;
	}
	public Film(String titre, String r, String pays, int d) {
		this.titre = titre;
		this.realisateur = r;
		this.pays = pays;
		this.duree = d;
	}
	public float totalVenteBillets() {
         return nbEtudiant*2+(nbPlace-nbEtudiant)*3;	
	}
}