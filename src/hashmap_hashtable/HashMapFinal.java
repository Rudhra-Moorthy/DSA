package hashmap_hashtable;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Objects;

public class HashMapFinal<K, V> {

	private ArrayList<LinkedList<Entity>> list;

	// Intended to to track the number of key-value pairs stored.
	private int size = 0;

	// Controls when to rehash(resize) -> Amortised Constant time
	private float loadFactor = 0.5f;

	public HashMapFinal() {
		list = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			list.add(new LinkedList<>());
		}
	}

	public void put(K key, V value) {

		/*
		 * To avoid NullPointerException, check whether the key is null or not null, if
		 * it is null, key would be 0 or would be hashcode of the key
		 */
		int hash = Math.abs((key == null ? 0 : key.hashCode()) % list.size());
		LinkedList<Entity> entities = list.get(hash);

		/*
		 * -> Iterate the bucket to see if the key is already present: If the key
		 * exists, update the value and return (no size change)
		 */

		for (Entity entity : entities) {
			if (Objects.equals(entity.key, key)) {
				entity.value = value;
				return;
			}
		}

		// Check load factor and rehash if needed
		if ((float) ((size + 1f) / list.size()) > loadFactor) {
			rehash();
		}

		entities.add(new Entity(key, value));
		size++;

	}

	private void rehash() {

		System.out.println("We are no rehashing!");
		ArrayList<LinkedList<Entity>> old = list;
		list = new ArrayList<>();
		for (int i = 0; i < old.size() * 2; i++) {
			list.add(new LinkedList<>());
		}
		size = 0;

		for (LinkedList<Entity> entries : old) {
			for (Entity entry : entries) {
				this.put(entry.key, entry.value);
			}
		}

	}

	/*
	 * Calulate the bucket index, iterate its entries and return the value when the
	 * keys equals. If not found, return null.
	 */
	public V get(K key) {

		int hash = Math.abs((key == null ? 0 : key.hashCode()) % list.size());

		LinkedList<Entity> entities = list.get(hash);
		for (Entity entity : entities) {
			if (entity.key.equals(key)) {
				return entity.value;
			}
		}

		return null;
	}
	
	public void remove(K key) {
		int hash = Math.abs((key == null ? 0 : key.hashCode()) % list.size());
		
		LinkedList<Entity> entities = list.get(hash);
		
		Entity target = null;
		for(Entity entity: entities) {
			if(Objects.equals(entity.key, key)) {
				target = entity;
				break;
			}
		}
		
		entities.remove(target);
		size--;
	}
	
	public boolean containsKey(K key) {
		return this.get(key) != null;
	}
	
	@Override
	public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append("{");
		
		for(LinkedList<Entity> entities : list) {
			for(Entity entity: entities) {
				sb.append(entity.key);
				sb.append(" = ");
				sb.append(entity.value);
				sb.append(", ");
			}
		}
		
		sb.append("}");
		
		return sb.toString();
	}

	private class Entity {

		K key;
		V value;

		public Entity(K key, V value) {
			this.key = key;
			this.value = value;
		}

	}
	
	public static void main(String[] args) {
		HashMapFinal<String, Integer> map = new HashMapFinal<>();
		map.put("Apple", 10);
		map.put("banana", 12);
		map.put("Pomogrante", 14);
		map.put("Kiwi", 16);
		map.put("Orange", 18);
		
		//map.remove("Apple");
		
		System.out.println(map);
		System.out.println(map.containsKey("Strawberry"));
	}

}
