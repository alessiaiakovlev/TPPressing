/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
public abstract class Prestation {  
    private char categorie ;  // Catégorie du vêtement ('A', 'B' ou 'C')
    
   // Un constructeur ne peut jamais etre declare abstract
    public Prestation(char categorie) {
        this.categorie = categorie;
    }
    
    // Ne doit pas etre abstract : cette methode a une implementation concrete et retourne directement l'attribut categorie de Prestation.
    public char getPrestation() {
        return categorie;
    }
    
    // Ne doit pas etre abstract : elle fournit un affichage par defaut commun base sur l'attribut categorie de Prestation.
    public String toString() {
        return "Prestation (Type : " + categorie + ")";
    }
    
    // Ne doit pas etre abstract : le calcul du tarif de lavage est deja implemente ici a partir de categorie et de tabTarifs.
    public double lavage(double[][] tabTarifs) {   // Tarif de lavage selon la catégorie
    if (categorie == 'A') {
        return tabTarifs[0][0];
    } else if (categorie == 'B') {
        return tabTarifs[0][1];
    } else {
        return tabTarifs[0][2];
    }
}
    
    // Ne doit pas etre abstract : le calcul du tarif de sechage est deja implemente ici a partir de categorie et de tabTarifs.
    public double sechage(double[][] tabTarifs) {  // Tarif de séchage selon la catégorie
         if (categorie == 'A') {
             return tabTarifs[1][0];
        } else if (categorie == 'B') {
             return tabTarifs[1][1];
        } else {
             return tabTarifs[1][2];
        }
    }
    
    // Ne doit pas etre abstract : le calcul du tarif de detachage est deja implemente ici a partir de categorie et de tabTarifs.
    public double detachage(double[][] tabTarifs) {  // Tarif de détachage selon la catégorie
        if (categorie == 'A') {
             return tabTarifs[2][0];
        } else if (categorie == 'B') {
             return tabTarifs[2][1];
        } else {
             return tabTarifs[2][2];
        }
    }
    
    // Ne doit pas etre abstract : elle combine deja lavage(...) et sechage(...) avec une implementation complete dans Prestation.
    public double nettoyage(double[][] tabTarifs) {  // Calcule le nettoyage de base (lavage + séchage)
        return lavage(tabTarifs) + sechage(tabTarifs);
    }
    
    // Ne doit pas etre abstract : la conversion de categorie en chaine pour le fichier est deja definie ici.
    public String versFichier() {  // Ca permet de convertir la catégorie en texte pour la sauvegarde dans un fichier
        return String.valueOf(categorie);
    }
    

}
