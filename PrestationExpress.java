/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
public class PrestationExpress extends Prestation{   // Sous-classe de Prestation : ajoute l'option de repassage
    private boolean repassage;
   
    public PrestationExpress(char categorie, boolean repassage){
        super (categorie);
        this.repassage=repassage;    
    }
   
    public String toString() {  // Reprend l'affichage de Prestation et ajoute l'état du repassage
        return super.toString()+ repassage;
    }
    
    public double nettoyage(double[][] tabTarifs) {  // Calcule lavage + séchage, puis ajoute le tarif de repassage si demandé
    double prix = lavage(tabTarifs) + sechage(tabTarifs);
    if (repassage) {
        if (getPrestation() == 'A') {
            prix += tabTarifs[3][0];
        } else if (getPrestation() == 'B') {
            prix += tabTarifs[3][1];
        } else {
            prix += tabTarifs[3][2];
        }
    }
    return prix;
}
    
    public String versFichier() {  // L'option repassage est ajouté
    return super.versFichier() + " : " + repassage;
}
}
