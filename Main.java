public class Main{ 
public static void main(String args[]) {
		JCC j=new JCC(2021,0);
		Documentaire f1=new Documentaire("Le dernier refuge","Ousman","Mali",86,"La guerre civile");
		f1.setNbPlace(30);
		Film f2=new Film("Insurrection","Jilani Saadi","Tunisie",105);
		f2.setNbPlace(45);
		j.ajoutFilm(f1);
		f1.setNbEtudiant(9);
		j.ajoutFilm(f2);
		f2.setNbEtudiant(17);
		j.listeFilmsJCC();
		System.out.println("Le montant des ventes de billets pour les JCC "+j.totalVenteBilletsJCC()+"DT");
	}}