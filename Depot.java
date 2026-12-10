/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
import java.time.LocalDateTime;
public class Depot {
    private int num;  // Attributs privés du dépôt
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
   
    public Depot (int num, Prestation prest, double prix, LocalDateTime dateD){  // Constructeur d'un dépôt
    this.num = num;
    this.client = client;
    this.prest = prest;
    this.prix = prix;
    this.dateD = dateD;
    }

public String versFichier() {  // Sert à afficher le dépôt pour l'enregistrement dans le fichier dépôts
    String ligne1 = num + " : " + dateD;
    if (dateR != null) {
        ligne1 += " : " + dateR;
    }
    String ligne2 = (client != null) ? client.getnom() + " : " + client.gettel() : "inconnu : inconnu";
    String ligne3 = prest.versFichier() + " : " + prix;
    return ligne1 + System.lineSeparator() + ligne2 + System.lineSeparator() + ligne3;
}


public void setClient(Client client) {  // Modifie le client associé au dépôt
    this.client = client;
}

public double getPrix() {  // Accesseurs (getters) pour lire les attributs du dépôt
    return prix;
}

public Client getClient() {
    return client;
}

public LocalDateTime getDateR() {
    return dateR;
}

public LocalDateTime getDateD() {
    return dateD;
}

public void retirer() {  // Enregistre la date et l'heure actuelles lors du retrait du dépôt
    this.dateR = LocalDateTime.now();
}

public String toString() {   // Permet l'affichage du dépôt
    return "Numero depot : " + num + " : " + prest + " (Prix : " + prix + ", Retrait : " + dateR + ")";
}

}
    
  

