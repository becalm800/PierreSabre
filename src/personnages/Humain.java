package personnages;

public class Humain {
	private static final int TAILLE_MEMOIRE = 30; 
	
	private String nom;
	private String boissonFavorite;
	private int argent;
	protected int nbConnaissance = 0;
	protected Humain[] memoire = new Humain[TAILLE_MEMOIRE];
	
	public Humain(String nom, String boissonFavorite, int argent) {
		super();
		this.nom = nom;
		this.boissonFavorite = boissonFavorite;
		this.argent = argent;
	}

	public String getNom() {
		return nom;
	}
	
	public int getArgent() {
		return argent;
	}
	
	protected void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}
	
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boissonFavorite + ".");
	}
	
	public void boire() {
		parler("Mmmm, un bon verre de " + boissonFavorite + " ! GLOUPS !");
	}
	
	protected void gagnerArgent(int gain) {
		argent += gain;
	}
	
	protected void perdreArgent(int perte) {
		argent = (perte > argent) ? 0 : argent - perte;
	}
	
	public void acheter(String bien, int prix) {
		if (argent >= prix) {
			parler("J'ai " + argent + " sous en poche. Je vais pouvoir m'offrir " + bien + " à " + prix + " sous");
			perdreArgent(prix);
		}
		else {
			parler("Je n'ai plus que " + argent + " sous en poche. Je ne peux même pas m'offrir " + bien + " à " + prix + " sous.");
		}
	}
	
	public void faireConnaissanceAvec(Humain humain) {
		direBonjour();
		repondre(humain);
		humain.memoriser(this);
		memoriser(humain);
	}
	
	private void memoriser(Humain humain) {
		if (nbConnaissance < TAILLE_MEMOIRE) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		}
		else {
			for (int i = 0; i < nbConnaissance-1; i++) {
				memoire[i] = memoire[i+1];
			}
			memoire[nbConnaissance - 1] = humain;
		}
	}
	
	private void repondre(Humain humain) {
		humain.direBonjour();	
	}
	
	public void listerConnaissance() {
		String texte = "(" + getNom() + ") - Je connais beaucoup de monde dont: ";
		for (int i = 0; i < nbConnaissance; i++) {
			if (i < nbConnaissance - 1) {
				texte += memoire[i].getNom();
				texte += ", ";
			}
			else {
				texte += memoire[i].getNom();
			}
		}
		System.out.println(texte);
	}
	
}
