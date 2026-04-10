public class Voiture extends Vehicule {
    private int nbPortes;

    public Voiture(String matricule, String marque, int nbPortes) {
        super(matricule, marque); // كتعيط على لبناء ديال الكلاس الأم
        this.nbPortes = nbPortes;
    }

    @Override
    public void stationner() {
        System.out.println("La voiture se gare dans une place standard.");
    }

    @Override
    public void afficher() {
        super.afficher(); // كطبع الماتريكول والماركة
        System.out.println("Nombre de portes : " + nbPortes);
    }
}