/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
public class PrestationStandard extends Prestation{
    public PrestationStandard(char categorie){
        super (categorie);    
    }
    public String toString() {  // Reprend l'affichage de Prestation
        return super.toString();
    }
    
  public double nettoyage(double[][] tabTarifs) {  // Calcule détachage + lavage + séchage + repassage
    double repassagePrix;  // Récupère le tarif de repassage selon la catégorie
    if (getPrestation() == 'A') {
        repassagePrix = tabTarifs[3][0];
    } else if (getPrestation() == 'B') {
        repassagePrix = tabTarifs[3][1];
    } else {
        repassagePrix = tabTarifs[3][2];
    }
    // Retourne la somme de toutes les étapes
    return detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + repassagePrix;
    }
}
