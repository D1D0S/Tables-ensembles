package fr.istic.pra.l3map.util;
 
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
 
import fr.istic.pra.lang.L3Collection;
 
public class L3HashSet<T> implements L3Collection<T> {
    
    public class L3HashSetIterator implements Iterator<T> {
        private int bucketIndex = 0;
        private Iterator<T> bucketIterator = null;
        // Initialisation de l'itérateur 
        public L3HashSetIterator() {
            // Trouver le premier bucket non vide
            while (bucketIndex < buckets.length) {
                if (buckets[bucketIndex] != null && !buckets[bucketIndex].isEmpty()) {
                    bucketIterator = buckets[bucketIndex].iterator();
                    break;
                }
                // Passer au bucket suivant
                bucketIndex++;
            }
        }
 
        // Vérifier s'il y a un élément suivant
        @Override
        public boolean hasNext() {
            if (bucketIterator != null && bucketIterator.hasNext()) {
                return true;
            }
            // Passer au bucket suivant
            bucketIndex++;
            while (bucketIndex < buckets.length) {
                if (buckets[bucketIndex] != null && !buckets[bucketIndex].isEmpty()) {
                    bucketIterator = buckets[bucketIndex].iterator();
                    return bucketIterator.hasNext();
                }
                bucketIndex++;
            }
            // Aucun élément suivant trouvé
            bucketIterator = null; 
            return false;
        }
 
        // Obtenir l'élément suivant
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return bucketIterator.next();
        }
 
        // Supprimer l'élément courant
        @Override
        public void remove() {
            if (bucketIterator == null) {
                throw new IllegalStateException();
            }
            bucketIterator.remove();
            size--; 
        }
    }
 
    // Taille initiale du tableau de buckets
    private static final int DEFAULT_CAPACITY = 16;
    private ArrayList<T>[] buckets;
    private int size;
    // Constructeur par défaut
    @SuppressWarnings("unchecked")
    public L3HashSet() {
        this.buckets = (ArrayList<T>[]) new ArrayList[DEFAULT_CAPACITY];
        this.size = 0;
    }
 
    // Constructeur de copie
    @SuppressWarnings("unchecked")
    public L3HashSet(L3HashSet<T> set) {
        this.buckets = (ArrayList<T>[]) new ArrayList[set.buckets.length];
        this.size = 0; 
        for (T element : set) {
            this.add(element);
        }
    }
    // Calcul de l'index du bucket pour une valeur donnée
    private int hashIndex(T value) {
        return Math.abs(value.hashCode()) % buckets.length;
    }
 
    @Override
    public boolean contains(T value) {
        int index = hashIndex(value);
        ArrayList<T> bucket = buckets[index];

        if (bucket != null) {
            return bucket.contains(value);
        }
        return false;
    }
 
   
    @Override
    public void add(T value) {
        if (value == null) return; 
        
        int index = hashIndex(value);
        ArrayList<T> bucket = buckets[index];
        
        if (bucket == null) {
            
            bucket = new ArrayList<>();
            buckets[index] = bucket;
        }
        
        
        if (!bucket.contains(value)) {
            bucket.add(value);
            size++;
        }
    }
 
    @Override
    public void remove(T value) {
        if (value == null) return;
 
        int index = hashIndex(value);
        ArrayList<T> bucket = buckets[index];
        
        if (bucket != null) {
            
            if (bucket.remove(value)) {
                size--;
               
            }
        }
    }
 
    @Override
    public int size() {
        return size;
    }
 
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        this.buckets = (ArrayList<T>[]) new ArrayList[DEFAULT_CAPACITY];
        this.size = 0;
    }

    @Override
    public boolean isIncludedIn(L3Collection<T> set2) {
        if (this.size > set2.size()) {
            return false;
        }
        for (T element : this) {
            if (!set2.contains(element)) {
                return false;
            }
        }
        return true;
    }
 
    @Override
    public void intersection(L3Collection<T> otherSet) {
        ArrayList<T> toRemove = new ArrayList<>();
        for (T element : this) {
            if (!otherSet.contains(element)) {
                toRemove.add(element);
            }
        }
        
        for (T element : toRemove) {
            this.remove(element);
        }
    }
 
    @Override
    public void union(L3Collection<T> otherSet) {
        for (T element : otherSet) {
            this.add(element);
        }
    }

    @Override
    public int hashCode() {
        int h = 0;
        for (T element : this) {
            if (element != null) {
                h += element.hashCode();
            }
        }
        return h;
    }
 
        @Override
    public String toString() {
        String res = "{ ";
        for (T element : this) {
            res += element + " ";
        }
        return res + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
		else if (!(o instanceof L3HashSet set)) return false;
		else if(this.size == set.size) {
            for (T element: this) {
                if (!set.contains(element)) return false;
            }
            return true;
        }
        return false;
    }
  
    @Override
    public Iterator<T> iterator() {
        return new L3HashSetIterator();
    }
}