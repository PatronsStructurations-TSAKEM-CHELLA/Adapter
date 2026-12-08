public class App {
    public static void main(String[] args) {
        // 1. EXEMPLE 1 : ServeurWeb (HTML et PDF)
        System.out.println("=== EXEMPLE 1 : DOCUMENTS HTML & PDF ===");
        exemple1.Document docHtml = new exemple1.DocumentHtml();
        docHtml.setContenu("Facture véhicule #01");
        docHtml.dessine();
        docHtml.imprime();

        exemple1.Document docPdf = new exemple1.DocumentPdf();
        docPdf.setContenu("Bon de livraison #02");
        docPdf.dessine();
        docPdf.imprime();

        // 2. EXEMPLE 2 (Cours) : Carré et Rectangle
        System.out.println("\n=== EXEMPLE 2 (COURS) : CARRE & RECTANGLE ===");
        exemple2_cours.Icarre carre = new exemple2_cours.Carre(10);
        System.out.println("Carré -> Aire : " + carre.aire() + " | Périmètre : " + carre.perimetre());

        exemple2_cours.Icarre rectAdapte = new exemple2_cours.AdaptRectangle(
            new exemple2_cours.Rectangle(12, 2)
        );
        System.out.println("Rectangle -> Aire : " + rectAdapte.aire() + " | Périmètre : " + rectAdapte.perimetre());

        // 3. EXEMPLE 3 (Modifié) : Ajout du Trapèze
        System.out.println("\n=== EXEMPLE 3 (MODIFIE) : AJOUT DU TRAPEZE ===");
        exemple3_modifie.Icarre trapezeAdapte = new exemple3_modifie.AdaptTrapeze(
            new exemple3_modifie.Trapeze(10, 6, 4, 5, 5)
        );
        System.out.println("Trapèze -> Aire : " + trapezeAdapte.aire() + " | Périmètre : " + trapezeAdapte.perimetre());
    }
}