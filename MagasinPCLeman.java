package ch.schulz.pcleamn;

import java.util.ArrayList;


public class MagasinPCLeman {

    public static void main(String[] args) {
    	
    	ArrayList<Produit> stock = new ArrayList<>();
    	
    	stock.add(new Produit("PC-001", "Dell XPS 13", 1299.00, 5));
    	stock.add(new Produit("PC-002", "MacBook Air M2", 1499.00, 3));
    	stock.add(new Produit("PE-010", "Souris Logitech MX", 89.50, 12));
    	stock.add(new Produit("PE-011", "Clavier Keychron", 145.00, 8));
    	stock.add(new Produit("AC-100", "Sac à dos Targus", 49.90, 8));

    	
    	for (Produit p : stock) {
    		System.out.println(p.getReference() + " - " + p.getNom() +  " - " + p.getPrix() + " - " + "CHF" + " - " + "Stock:" + p.getQuantiteStock());
    	}
    }
    	
	public static int rechercherproduit(ArrayList<Produit> stock, String reference) {
		
		for (int i = 0; i < stock.size(); i++) {
			//parcourir tous les produit avec leur index
	        		
	        		if (stock.get(i).getReference().equals(reference)){
	 // prendre le produit à l'index - récupérer sa ref - vérifier si c'est celle recherchée
				
				return i;
				//si trouver, renvoyer l'index
				
			}
		
				
		}
		
		return -1;
		// si  non renvoyer -1
	
		
		
		
	}

    	
    	
    	/*Consigne : rechercher un produit et retourner l'index de ce dernier ou - un si non trouvé
    	 * rechercherProduit (ArrayListe <Produit> stock, String reference)
    	 * 
    	 * 
    	 * 
    	 * Comment la boucle fonctionne  : 
    	 *  Tu as :

    		stock.get(0) → produit avec ref "PC-001"
    		stock.get(1) → produit avec ref "PC-002"
    		stock.get(2) → produit avec ref "PE-010"

    		Tu cherches "PE-010"

    		La boucle fait :

    		tour 1
    		i = 0
    		produit = stock.get(0)
    		référence = "PC-001"
    		pas bon
    		tour 2
    		i = 1
    		produit = stock.get(1)
    		référence = "PC-002"
    		pas bon
    		tour 3
    		i = 2
    		produit = stock.get(2)
    		référence = "PE-010"
    		trouvé  */
    	
    	
    	
    	
    	
    }
}