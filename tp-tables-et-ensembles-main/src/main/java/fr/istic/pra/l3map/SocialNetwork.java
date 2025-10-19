package fr.istic.pra.l3map;


//import fr.istic.pra.map.util.L3HashMap; // a commenter en partie 3.2
import fr.istic.pra.l3map.util.L3HashMap; // a décommenter en partie 3.2
//import fr.istic.pra.map.util.L3HashSet; // a commenter en partie 3.2
import fr.istic.pra.l3map.util.L3HashSet; // a décommenter en partie 3.2
import java.util.Iterator;

public class SocialNetwork extends L3HashMap <String, L3HashSet<String>> {
	// constructeur
	public SocialNetwork() {
		super();
	}

	/**
	* @return true si la relation (x,y) appartient à this, false sinon
	*/
	public boolean isDefined(String x, String y) {
		L3HashSet<String> set = this.getValue(x);
		return set != null && set.contains(y);
	}

	/**
	* @return nombre d’entiers y tels que (x, y) appartient à this.
	*/
	public int numberOfYs(String x) {
		L3HashSet<String> set = this.getValue(x);
		return (set == null) ? 0 : set.size();
	}

	/**
	* @return nombre total de doublets (x,y) dans this
	*/
	public int numberOfPairs() {
		int nb = 0;
		L3HashMapKeyIterator it = super.keyIterator();
		while (it.hasNext()) {
			L3HashSet<String> set = super.getValue(it.next());
			nb += set.size();
		}
		return nb;
	}
	
	/**
	* @return true si this est identique à net, false sinon
	*/
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		else if (!(o instanceof SocialNetwork net)) return false;
		else if (this.size() == net.size()) {
			boolean egaux = true;
			L3HashMapKeyIterator it = super.keyIterator();
			while (it.hasNext() && egaux) {
				String x = it.next();
				L3HashSet<String> set1 = super.getValue(x);
				L3HashSet<String> set2 = net.getValue(x);
				egaux = set2 != null && set1.equals(set2);
			}
			return egaux;
		}
		return false;
	}

	/**
	* Ajouter la relation (x,y) à this (sans effet si (x, y) est
	* déjà présent)
	*/
	public void addRelation(String x, String y) {
		L3HashSet<String> set = super.getValue(x);
		if (set == null) {
			set = new L3HashSet<>();
			set.add(y);
			this.addValue(x, set);
		} else {
			set.add(y); 
		}
	}

	/**
	* Supprimer la relation (x,y) de this (sans effet si (x, y) n’est
	* pas présent).
	*/
	public void removeRelation(String x, String y) {
		L3HashSet<String> set = super.getValue(x);
		if (set != null && !set.isEmpty() && set.contains(y)) {
			set.remove(y);
			if (set.isEmpty()) super.removeValue(x, set);
		}
	}

	/**
	* @return nombre de triplets (x, y, z) tels que (x,y) appartient
	* à this et (y,z) appartient à net
	*/
	public int nbTriplets(SocialNetwork net) {
		int nb = 0;
		L3HashMapKeyIterator it = super.keyIterator();
		while (it.hasNext()) {
			String y = it.next();
			nb += net.numberOfYs(y);
		}
		return nb;
	}

	/**
	* @return relation symétrique de this, la relation constituée des
	* (y, x) tels que (x, y) appartient à this.
	*/
	public SocialNetwork symmetricRelation() {
		// TODO : compléter la méthode symmetricRelation()
		SocialNetwork symNet = new SocialNetwork();
		L3HashMapKeyIterator it = this.keyIterator();// permet d'itérer sur chaque personne x
		while (it.hasNext()) {
			String x = it.next();
			L3HashSet<String> ys = this.getValue(x);
			for (String y : ys) {
				symNet.addRelation(y, x);
			}
			
		}
		
		return symNet;
	}

	/**
	* @return true si this est une relation réflexive (i.e. si pour
	* toute entrée x de this, (x, x) appartient à this), false sinon
	*/
	public boolean isReflexive() {
		// TODO : compléter la méthode isReflexive()
		L3HashMapKeyIterator it = this.keyIterator();
		while (it.hasNext()) {
			String x = it.next();
			if (!this.isDefined(x, x)) {
				return false;
				
			}
		}
		return true;
	}

	/**
	* @return true si this est inclus dans net, false sinon
	*/
	public boolean isIncludedIn(SocialNetwork net) {
		// TODO : compléter la méthode isIncludedIn(net)
		L3HashMapKeyIterator it = this.keyIterator();
		while (it.hasNext()) {
			String x = it.next();
			L3HashSet<String> ys_this = this.getValue(x);
			L3HashSet<String> ys_net = net.getValue(x);
			if (ys_net == null) {
				return false;
			}
			for (String y : ys_this) {
				if (!ys_net.contains(y)) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	* @return intersection de this et net
	*/
	   public SocialNetwork intersection(SocialNetwork net) {
        SocialNetwork intersectionNet = new SocialNetwork();
        L3HashMapKeyIterator it = this.keyIterator();
        // Itérer sur les clés 'x' dans le réseau actuel 'this'.
        while (it.hasNext()) {
            String x = it.next();
            // Vérifier si la personne 'x' existe aussi dans l'autre réseau 'net'.
            if (net.getValue(x) != null) {
                L3HashSet<String> ys_this = this.getValue(x);
                L3HashSet<String> ys_net = net.getValue(x);
                
                // Calculer l'intersection des deux ensembles de relations.
                L3HashSet<String> ys_intersection = new L3HashSet<>();
                for (String y : ys_this) {
                    if (ys_net.contains(y)) {
                        ys_intersection.add(y);
                    }
                }
 
                // Si l'intersection résultante n'est pas vide, l'ajouter au nouveau réseau.
                if (!ys_intersection.isEmpty()) {
                    intersectionNet.addValue(x, ys_intersection);
                }
            }
        }
        return intersectionNet;
    }
	/**
	* this devient l’intersection de this et net.
	*/
	 public void intersectionBis(SocialNetwork net) {
        // Utiliser un ensemble auxiliaire pour stocker les clés à supprimer,
        // afin d'éviter les problèmes de modification concurrente.
        L3HashSet<String> keysToRemove = new L3HashSet<>();
        L3HashMapKeyIterator it = this.keyIterator();
 
        // Premier passage : identifier toutes les modifications requises.
        while (it.hasNext()) {
            String x = it.next();
            L3HashSet<String> ys_this = this.getValue(x);
            L3HashSet<String> ys_net = net.getValue(x);
 
            if (ys_net == null) {
                // Si la clé 'x' n'est pas dans 'net', la marquer pour suppression de 'this'.
                keysToRemove.add(x);
            } else {
                // Pour trouver l'intersection, marquer pour suppression toutes les valeurs 'y'
                // dans ys_this qui ne sont pas dans ys_net.
                L3HashSet<String> y_values_to_remove = new L3HashSet<>();
                for (String y : ys_this) {
                    if (!ys_net.contains(y)) {
                        y_values_to_remove.add(y);
                    }
                }
                
                // Effectuer la suppression de l'ensemble 'ys_this'.
                for (String y : y_values_to_remove) {
                    ys_this.remove(y);
                }
 
                // Si l'ensemble de relations pour 'x' devient vide, marquer 'x' pour suppression.
                if (ys_this.isEmpty()) {
                    keysToRemove.add(x);
                }
            }
        }
        
        // Second passage : appliquer les suppressions collectées.
        for (String x : keysToRemove) {
            this.removeValue(x, this.getValue(x));
        }
    }
 

	/**
	* this devient l’union de this et net.
	*/
	 public void union(SocialNetwork net) {
        L3HashMapKeyIterator it = net.keyIterator();
        // Itérer à travers le second réseau 'net'.
        while (it.hasNext()) {
            String x = it.next();
            L3HashSet<String> ys_net = net.getValue(x);
            L3HashSet<String> ys_this = this.getValue(x);
 
            if (ys_this == null) {
                // Si la personne 'x' de 'net' n'est pas dans 'this', l'ajouter avec ses relations.
                // Un nouvel ensemble est créé pour éviter de partager le même objet entre les réseaux.
                L3HashSet<String> new_ys = new L3HashSet<>();
                for (String y : ys_net) {
                    new_ys.add(y);
                }
                this.addValue(x, new_ys);
            } else {
                // Si la personne 'x' est dans les deux, ajouter toutes les relations de 'net' à 'this'.
                // La méthode add gère automatiquement les doublons.
                for (String y : ys_net) {
                    ys_this.add(y);
                }
            }
        }
    }
}
