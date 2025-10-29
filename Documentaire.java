public class Documentaire extends Film{
	private String sujet;
	private final float tarif=2;
	public Documentaire(String titre, String r, String pays, int d,String sujet){
		super(titre,r,pays,d);
		this.sujet=sujet;
	}
	public String toString() {
		return  titre + " de " + realisateur + " (" + pays + ") - " + duree
				+ "min -" + "Sujet "+sujet;
	}
	public  float totalVenteBillets() {
		return this.getNbPlace()*tarif;
	}
}