public class Moto extends Vehicule {
    private boolean avecCasque;

    public Moto(String matricule, String marque, boolean avecCasque) {
        super(matricule, marque);
        this.avecCasque = avecCasque;
    }

    @Override
    public void stationner() {
        System.out.println("La moto se gare dans une place reservee aux deux-roues.");
    }

    @Override
    public void afficher() {
        super.afficher();
        // هاد السطر كيطبع "Oui" يلا كان الخودة (Casque) كاين، و "Non" يلا مكانش
        System.out.println("Avec casque : " + (avecCasque ? "Oui" : "Non"));
    }
}