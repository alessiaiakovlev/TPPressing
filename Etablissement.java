/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Scanner;

public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;  // Tableaux contenant les clients, les dépôts et les tarifs
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 50;  // Capacités maximales des tableaux
    private static final int MAX_DEPOTS = 200;
    
    public Etablissement(String nom,double[][] tabTarifs){
       this.nom = nom;
       this.tabTarifs = tabTarifs;
       this.nbreClients = 0;
       this.nbreDepots = 0;
       this.tabClients = new Client[MAX_CLIENTS];
       this.tabDepots = new Depot[MAX_DEPOTS];
    }
    public void afficher(){  // Va Afficher le nom, le tableau des tarifs et la liste des clients
       System.out.println(nom +",tableau des tarifs: ");
       for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tabTarifs[i][j] + " ");
            }
            System.out.println();
        }
       System.out.println(nbreClients+" Clients");
       for(int i=0; i<nbreClients; i++){
           System.out.println(tabClients[i]);
       }
    }
    // Méthode qui permet d'ajouter un client (sans email) en gardant le tableau trié
    public Client ajouter(String nom, String tel) { 
    if (nbreClients >= MAX_CLIENTS) {
        return null;
    }
    Client nouveau = new Client(nom, tel);
    int i = nbreClients - 1;
    while (i >= 0 && tabClients[i].placerApres(nouveau)) {
        tabClients[i + 1] = tabClients[i];
        i--;
    }
    tabClients[i + 1] = nouveau;
    nbreClients++;
    return nouveau;
}
// Méthode qui permet d'ajouter un client (avec email) en gardant le tableau trié
public Client ajouter(String nom, String tel, String email) {
    if (nbreClients >= MAX_CLIENTS) {
        return null;
    }
    Client nouveau = new Client(nom, tel, email);
    int i = nbreClients - 1;
    while (i >= 0 && tabClients[i].placerApres(nouveau)) {
        tabClients[i + 1] = tabClients[i];
        i--;
    }
    tabClients[i + 1] = nouveau;
    nbreClients++;
    return nouveau;
}
    // Méthode qui permet de rechercher un client par nom et téléphone
public Client rechercher(String nom, String tel) {
    for (int i = 0; i < nbreClients; i++) {
        if (tabClients[i].getnom().equals(nom) && tabClients[i].gettel().equals(tel)) {
            return tabClients[i];
        }
    }
    return null;  // Si il n'existe pas
}
    
//méthode qui permet d’ajouter un dépôt pour une prestation express
public double ajouter(Client client, char categorie, boolean repassage) {
    if (nbreDepots >= MAX_DEPOTS) {
        return 0;
    }
    Prestation p = new PrestationExpress(categorie, repassage);
    double prix = p.nettoyage(tabTarifs);
    Depot d = new Depot(nbreDepots + 1, p, prix, LocalDateTime.now());
    d.setClient(client);
    tabDepots[nbreDepots] = d;
    nbreDepots++;
    return prix;
}
//méthode qui permet d’ajouter un dépôt pour une prestation standard
public double ajouter(Client client, char categorie) {
    if (nbreDepots >= MAX_DEPOTS) {
        return 0;
    }
    Prestation p = new PrestationStandard(categorie);
    double prix = p.nettoyage(tabTarifs);
    Depot d = new Depot(nbreDepots + 1, p, prix, LocalDateTime.now());
    d.setClient(client);
    tabDepots[nbreDepots] = d;
    nbreDepots++;
    return prix;
}
//méthode qui permet d’ajouter un dépôt pour une prestation intensive
public double ajouter(Client client, char categorie, int typeTache) {
    if (nbreDepots >= MAX_DEPOTS) {
        return 0;
    }
    Prestation p = new PrestationIntensive(categorie, typeTache);
    double prix = p.nettoyage(tabTarifs);
    Depot d = new Depot(nbreDepots + 1, p, prix, LocalDateTime.now());
    d.setClient(client);
    tabDepots[nbreDepots] = d;
    nbreDepots++;
    return prix;
}
static final String FICH_CLIENTS="FichierClients.txt";  // Nom du fichier texte de sauvegarde des clients
    
// Méthode qui permet d'enregistrer tous les clients dans le fichier texte
public void versFichierClients() throws IOException{  
    FileWriter fich=new FileWriter(FICH_CLIENTS);
    for(int i=0; i<nbreClients; i++){
        Client c= tabClients[i];
        String ligne= c.versFichier();
        fich.write(ligne+System.lineSeparator());       
        }
        fich.close();
    }
 
// Méthode qui permet de charger les clients depuis le fichier texte
public void depuisFichierClients() throws IOException {
    FileReader fich = new FileReader(FICH_CLIENTS);
    BufferedReader br = new BufferedReader(fich);

    nbreClients = 0;
    String ligne = br.readLine();

    while (ligne != null) {  
        System.out.println(ligne);
        String tab[] = ligne.split(" : ");
        System.out.println(tab.length);
        Client c;
        if (tab.length == 2) {
            c = new Client(tab[0], tab[1]);
        } else { 
            c = new Client(tab[0], tab[1], tab[2]);
        }
        tabClients[nbreClients] = c;
        nbreClients++;
        ligne = br.readLine();
    }

    fich.close(); 
}
    
static final String FICH_DEPOTS="FichierDepots.txt";  // Nom du fichier texte de sauvegarde des dépôts
  
// Méthode qui permet d'enregistrer tous les dépôts dans le fichier texte
public void versFichierDepots() throws IOException{
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            fich.write(d.versFichier() + System.lineSeparator());
        }
        fich.close();
    }
    
// Méthode qui permet de charger les dépôts depuis le fichier texte
public void depuisFichierDepots() throws IOException {
    FileReader fich = new FileReader(FICH_DEPOTS);
    BufferedReader br = new BufferedReader(fich);

    nbreDepots = 0;
    String ligne = br.readLine();

    while (ligne != null) {
        if (ligne.trim().isEmpty()) {  // trim() retire les espaces au début et à la fin et isEmpty() vérifie si la ligne est vide
            ligne = br.readLine();
            continue;
        }

        String[] tab = ligne.split(" : ");
        int num = Integer.parseInt(tab[0].trim());
        LocalDateTime dateDepot = LocalDateTime.parse(tab[1].trim());
        LocalDateTime dateRetrait = null;
        if (tab.length >= 3) {
            dateRetrait = LocalDateTime.parse(tab[2].trim());
        }

        String ligneClient = br.readLine();
        String[] tabClient = ligneClient.split(" : ");
        Client c = rechercher(tabClient[0].trim(), tabClient[1].trim());

        String lignecat = br.readLine();
        String[] tabcat = lignecat.split(" : ");
        char cat = tabcat[0].trim().charAt(0);

        Prestation p;
        if (tabcat.length == 2) {
             p = new PrestationStandard(cat);
        } else if (tabcat[1].trim().equals("true") || tabcat[1].trim().equals("false")) {
             boolean repassage = Boolean.parseBoolean(tabcat[1].trim());
        p = new PrestationExpress(cat, repassage);
        } else {
             int typeTache = Integer.parseInt(tabcat[1].trim());
             p = new PrestationIntensive(cat, typeTache);
        }
        double prix = Double.parseDouble(tabcat[tabcat.length - 1].trim());
        Depot d = new Depot(num, p, prix, dateDepot);
        d.setClient(c); 
        if (dateRetrait != null) {
            d.retirer();
        }

        tabDepots[nbreDepots] = d;
        nbreDepots++;

        ligne = br.readLine();
    }

    br.close();
    fich.close();
}
    
//méthode qui permet d’enregistrer le dépôt d’un vêtement 
public void deposer() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Nom du client : ");
    String nom = sc.next();

    System.out.print("Telephone du client : ");
    String tel = sc.next();

    Client client = rechercher(nom, tel);  // Crée le client si il n'existe pas
    if (client == null) {
        ajouter(nom, tel);
        client = rechercher(nom, tel); 
    }

    System.out.print("Combien de vetements a deposer : ");
    int nb = sc.nextInt();

    for (int i = 0; i < nb; i++) {
        System.out.print("Categorie (A, B ou C) : ");
        char cat = sc.next().charAt(0);

        while (cat != 'A' && cat != 'B' && cat != 'C') {
             System.out.print("Categorie (A, B ou C) : ");
             cat = sc.next().charAt(0);
        }

        System.out.println("1 : Standard, 2 : Express, 3 : Intensive");
        System.out.print("Choix : ");
        int choix = sc.nextInt();

        double prix = 0;
        if (choix == 1) {
            prix = ajouter(client, cat);
        } else if (choix == 2) {
            System.out.print("Repassage (true ou false) : ");
            boolean repassage = sc.nextBoolean();
            prix = ajouter(client, cat, repassage);
        } else if (choix == 3) {
            System.out.print("Type de tache : ");
            int typeTache = sc.nextInt();
            prix = ajouter(client, cat, typeTache);
        }

        System.out.println("Prix : " + prix);
    }
}
    
//méthode qui permet d’enregistrer la récupération d’un vêtement
public void retirer() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Nom du client : ");
    String nom = sc.next();

    System.out.print("Telephone du client : ");
    String tel = sc.next();

    Client c = rechercher(nom, tel);
    if (c == null) {
        System.out.println("Client introuvable.");
        return;
    }

    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        if (d.getClient() == c && d.getDateR() == null) {
            System.out.println(d);
            d.retirer();
        }
    }
}
    
//méthode qui affiche la liste de tous les dépôts effectués à une date donnée
public void lister(LocalDateTime dateD) {
    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        if (d.getDateD().equals(dateD)) {
            System.out.println(d);
        }
    }
}
   
//méthode qui affiche la liste de tous les dépôts effectués par un client entre deux dates données
public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
    Client c = rechercher(nom, tel);
    if (c == null) {
        System.out.println("Client introuvable.");
        return;
    }

    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        if (d.getClient() == c && d.getDateD() != null) {
            LocalDate dateDepot = d.getDateD().toLocalDate();
            if (!dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                System.out.println(d);
            }
        }
    }
}
    
}
    
    
   


