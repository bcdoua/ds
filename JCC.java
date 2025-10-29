public class JCC {
	private Film[] competition;
	private int annee;
	public static final int NBFMAX=30;
	private int nbF=0;
	public JCC(int annee, int nbF) {
		this.nbF=nbF;
		this.annee=annee;
		this.competition=new Film[NBFMAX];
	}
	public void ajoutFilm(Film f) {
		if(this.nbF<NBFMAX) {
			competition[this.nbF]=f;
			this.nbF++;
		}
		else {
			System.out.println("La competition est au complet");
		}
	}
	public void listeFilmsJCC() {
		for(int i=0;i<nbF;i++) {
			System.out.println(competition[i].toString());
		}
	}
	public float totalVenteBilletsJCC()  {
		float s=0;
		for(int i=0;i<nbF;i++) {
			s=s+competition[i].totalVenteBillets(); 
		}
		return s;
	}
}