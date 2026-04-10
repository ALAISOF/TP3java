public class TestParking {
    public static void main(String[] args) {
        
        // a. إنشاء جدول ديال 4 المركبات
        Vehicule[] v = new Vehicule[4];

        // b. نعمروا الجدول بـ 2 طوموبيلات، موطور، وكاميو
        v[0] = new Voiture("A-123", "Dacia", 4);
        v[1] = new Voiture("B-456", "Renault", 5);
        v[2] = new Moto("M-789", "Yamaha", true);
        v[3] = new Camion("C-000", "Volvo", 15.5);

        // c. ندوزو على الجدول ونعيطو لـ stationner و afficher
        System.out.println("--- Tous les vehicules ---");
        for (int i = 0; i < v.length; i++) {
            v[i].afficher();
            v[i].stationner();
            System.out.println("--------------------"); // سطر باش نفرقو بيناتهم
        }

        // d. نبينو غير المركبات لي هما من نوع Voiture
        System.out.println("--- Uniquement les voitures ---");
        for (int i = 0; i < v.length; i++) {
            // instanceof كتعني "واش هاد العنصر عبارة عن طوموبيل؟"
            if (v[i] instanceof Voiture) {
                v[i].afficher();
                System.out.println("--------------------");
            }
        }

        /* * e. جواب السؤال الأخير:
         * واش هاد الكود غايخدم صحيح؟ 
         * الجواب: لا! غادي يعطينا خطأ سميتو (ClassCastException).
         * علاش؟ حيت لوبجي (x) فالحقيقة راه موطور (Moto)، وحنا بغينا نبززو عليه يولي طوموبيل (Voiture).
         * الجافا ماكتقبلش هادشي حيت الموطور ماشي طوموبيل.
         * * التصحيح (La version corrigee):
         * خاصنا نحولوه لـ Moto ماشي Voiture.
         */
         
         System.out.println("--- Test du code e (Corrigé) ---");
         Vehicule x = new Moto("11C22", "Yamaha", true);
         
         // التصحيح هو هادا:
         Moto m1 = (Moto) x; 
         m1.afficher();
         System.out.println("Downcasting reussi vers Moto !");
    }
}