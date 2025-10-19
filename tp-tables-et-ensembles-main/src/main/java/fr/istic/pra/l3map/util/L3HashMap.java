package fr.istic.pra.l3map.util;

import java.util.Iterator;

import fr.istic.pra.lang.L3Map;
//import fr.istic.pra.map.util.L3HashSet;
import fr.istic.pra.l3map.util.L3HashSet;
import fr.istic.pra.map.util.L3MapEntry;

public class L3HashMap<K, V> extends L3HashSet<L3MapEntry<K, V>> implements L3Map<K, V> {

    public class L3HashMapKeyIterator implements Iterator<K> {
        private Iterator<L3MapEntry<K, V>> setIterator;

        public L3HashMapKeyIterator() {
            this.setIterator = L3HashMap.this.iterator();
        }
        

        @Override
        public boolean hasNext() {
            return setIterator.hasNext();
        }

        @Override
        public K next() {
            return setIterator.next().getKey();
        }

        @Override
        public void remove() {
            setIterator.remove();
        }
    }

    @Override
    public boolean containsKey(K key) {
        //verifier si la clé existe dans la map
        Iterator<L3MapEntry<K, V>> it = this.iterator();
        while (it.hasNext()) {
            L3MapEntry<K, V> entry = it.next();
            if(key == null && entry.getKey() == null) {
                return true;
            }
            if (entry.getKey().equals(key)) {
                return true;
            }
        }
        // TODO : compléter la méthode containsKey(key)     
        return false;
    }

    @Override
    //ajouter une nouvelle entrée (key, value) dans la map
    public void addValue(K key, V value) {
        // TODO : compléter la méthode addValue(key, value)
        L3MapEntry<K, V> newEntry = new L3MapEntry<>(key, value);
        this.add(newEntry);
    }

    @Override
    //modifier la valeur associée à une clé donnée
    public void modifyValue(K key, V newValue) {
        // TODO : compléter la méthode modifyValue(key, value)
        Iterator<L3MapEntry<K, V>> it = this.iterator();
        while (it.hasNext()) {
            L3MapEntry<K, V> entry = it.next();
            if(key == null && entry.getKey() == null) {
                entry.setValue(newValue);
                return;
    }
            if (entry.getKey().equals(key)) {
                entry.setValue(newValue);
                return;
            }
        }
        }

    @Override
    //supprimer l'entrée associée à une clé donnée
    public void removeValue(K key, V value) {
        // TODO : compléter la méthode removeValue(key, value)
        Iterator<L3MapEntry<K, V>> it = this.iterator();
        while (it.hasNext()) {
            L3MapEntry<K, V> entry = it.next();
            if(key == null && entry.getKey() == null) {
                it.remove();
                return; 
            
    }
            if (entry.getKey().equals(key)) {
                it.remove();
                return;
            }
        }
    }

    @Override
    //obtenir la valeur associée à une clé donnée
    public V getValue(K key) {
        // TODO : compléter la méthode getValue(key)
        Iterator<L3MapEntry<K, V>> it = this.iterator();
        while (it.hasNext()) {
            L3MapEntry<K, V> entry = it.next();
            if(key == null && entry.getKey() == null) {
                return entry.getValue();
            }
            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public L3HashMapKeyIterator keyIterator() {
        return new L3HashMapKeyIterator();
    }

    @Override
	public String toString() {
		StringBuilder res = new StringBuilder();
		L3HashMapKeyIterator it = this.keyIterator();
		while (it.hasNext()) {
			K key = it.next();
			res.append(key);
			res.append("->");
			res.append(this.getValue(key));
			res.append("\n");
		}
		return res.toString();
	}
}
