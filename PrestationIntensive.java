/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author aless
 */
public class PrestationIntensive extends PrestationStandard{   // Sous-classe de PrestationStandard : gère un type de tache avec majoration
    private int typeTache;  // Type de tâche (en fonction de 1 à 4 par exemple)
    private static final double[]MAJORATION={1.1,1.2,1.3,1.4};  // Coefficients de majoration constants partagés par toutes les instances
    public PrestationIntensive (char categorie, int typeTache){
        super (categorie);
        this.typeTache=typeTache;    
    }
    public String toString() {  // Reprend l'affichage de Prestation et ajoute le type de tache
        return super.toString()+ typeTache;
    }
   
 public double nettoyage(double[][] tabTarifs) {  // Calcule détachage + lavage + séchage + repassage, puis applique la majoration
    double repassagePrix;
    if (getPrestation() == 'A') {
        repassagePrix = tabTarifs[3][0];
    } else if (getPrestation() == 'B') {
        repassagePrix = tabTarifs[3][1];
    } else {
        repassagePrix = tabTarifs[3][2];
    }
    // Additionne toutes les étapes de nettoyage
    double total = detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + repassagePrix;
    if (typeTache == 1) {  // Ajoute les majorations en fonction de type de tache
        total = total * MAJORATION[0];
    } else if (typeTache == 2) {
        total = total * MAJORATION[1];
    } else if (typeTache == 3) {
        total = total * MAJORATION[2];
    } else if (typeTache == 4) {
        total = total * MAJORATION[3];
    }
    return total;
}
}
