/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
public class Client {
   
    private String nom;  // Attributs privés d'un client
    private String tel;
    private String email;
   
   
    public Client (String nom, String tel){  // Constructeur sans email
        this.nom=nom;
        this.tel=tel;
    }
    public Client (String nom, String tel, String email) {  //constructeur avec email
        this.nom=nom;
        this.tel=tel;
        this.email=email;
    }
    public String getnom(){   // Accesseurs (getters) pour lire les attributs privés
        return nom;
    }
    public String gettel(){
        return tel;
    }
    public String getemail(){
        return email;
    }
    public String toString(){  //Permet de faire l'affichage d'un client
        return "Client (Nom : " + nom + ", Tel : " + tel + ", Email : " + email+ ")";
    }
    public boolean placerApres(Client autre) {  // Indique si le client courant vient après "autre" dans l'ordre alphabétique
        if (this.nom.compareTo(autre.nom) > 0) {   // Compare les noms
        return true;
    }
    if (this.nom.compareTo(autre.nom) == 0) {  // Si les noms sont identiques, le programme va comparer les numéros de téléphones
        return this.tel.compareTo(autre.tel) > 0;
    }
    return false;
    }
    
    public String versFichier() {  // Prépare la ligne texte à enregistrer dans le fichier clients
    if (email == null) {  // N'ajoute pas l'email s'il n'a pas été renseigné
        return nom + " : " + tel;
    } else {
        return nom + " : " + tel + " : " + email;
    }
    }
    
    
}
