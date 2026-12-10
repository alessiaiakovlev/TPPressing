/*
Laura Hestin
Alessia Iakovlev
Groupe AB
TP Pressing
 */
package tppressing;

/**
 *
 * @author aless
 */
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class TPPressing {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) throws IOException {
    // Création d'objets de test pour vérifier les classes de base
    Client c1 = new Client("alessia", "073338487Z7");
    System.out.println(c1);

    // Prestation est abstraite, donc on instancie ses sous-classes
    Prestation p1 = new PrestationExpress('A', false);
    System.out.println(p1);
    PrestationExpress p2 = new PrestationExpress('A', true);
    System.out.println(p2);
    PrestationIntensive p3 = new PrestationIntensive('A', 2);
    System.out.println(p3);
    PrestationStandard p4 = new PrestationStandard('A');
    System.out.println(p4);

    // Création d'un dépôt avec la date/heure actuelle
    Depot d1 = new Depot(1, p2, 15.0, LocalDateTime.now());
    System.out.println(d1);

    // Tableau des tarifs : lignes = services, colonnes = catégories A, B, C
    double[][] tarifs = {
        {8.0, 12.0, 14.0},   // lavage
        {4.0, 4.20, 4.40},   // séchage
        {3.0, 4.50, 5.25},   // détachage
        {5.0, 5.0, 8.0}      // repassage
    };

    // Création de l'établissement avec son nom et sa grille de tarifs
    Etablissement e1 = new Etablissement("Pressing Central", tarifs);

    // Chargement des données enregistrées dans les fichiers texte au démarrage
    e1.depuisFichierClients();
    e1.depuisFichierDepots();

    // Scanner pour lire ce que l'utilisateur tape au clavier
    Scanner sc = new Scanner(System.in);
    int choix = -1; // -1 au départ pour entrer dans la boucle (car 0 sert à quitter)

    // Tant que l'utilisateur ne choisit pas 0 on va réafficher le menu
    while (choix != 0) {
        System.out.println("\nMENU PRESSING");
        System.out.println("1. Afficher l'etablissement");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Deposer");
        System.out.println("4. Retirer");
        System.out.println("5. Lister les depots a une date");
        System.out.println("6. Lister les depots d'un client entre deux dates");
        System.out.println("0. Quitter et sauvegarder");
        System.out.print("Choix : ");

        // Lit la ligne puis la convertit en entier avec parseInt
        choix = Integer.parseInt(sc.nextLine());

        if (choix == 1) {
            // Affiche les informations et le contenu de l'établissement
            e1.afficher();
        } else if (choix == 2) {
            // Demande nom et téléphone puis ajoute le client
            System.out.print("Nom : ");
            String nom = sc.nextLine();
            System.out.print("Telephone : ");
            String tel = sc.nextLine();
            e1.ajouter(nom, tel);
        } else if (choix == 3) {
            // Lance la procédure de dépôt
            e1.deposer();
        } else if (choix == 4) {
            // Lance la procédure de retrait
            e1.retirer();
        } else if (choix == 5) {
            // Lit une date au format AAAA-MM-JJ et la passe en LocalDateTime (00h00)
            System.out.print("Date (AAAA-MM-JJ) : ");
            LocalDate dateD = LocalDate.parse(sc.nextLine());
            e1.lister(dateD.atStartOfDay());
        } else if (choix == 6) {
            // Demande le client puis deux dates (AAAA-MM-JJ) pour filtrer ses dépôts
            System.out.print("Nom : ");
            String nom = sc.nextLine();
            System.out.print("Telephone : ");
            String tel = sc.nextLine();
            System.out.print("Date debut (AAAA-MM-JJ) : ");
            LocalDate dateDeb = LocalDate.parse(sc.nextLine());
            System.out.print("Date fin (AAAA-MM-JJ) : ");
            LocalDate dateFin = LocalDate.parse(sc.nextLine());
            e1.lister(nom, tel, dateDeb, dateFin);
        } else if (choix != 0) {
            // Message si le numéro tapé ne correspond à aucune option
            System.out.println("Choix invalide.");
        }
    }

    // Sauvegarde finale dans les fichiers texte avant de fermer le programme
    e1.versFichierClients();
    e1.versFichierDepots();
    System.out.println("Sauvegarde effectuee.");
    }
}
