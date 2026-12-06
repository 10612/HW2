package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] inventory;
	private int itemCount;

	public NaiveInventory() {
		this.inventory = new Collectible[INITIAL_CAPACITY];
		this.itemCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (itemCount == inventory.length) {
			Collectible[] newInventory = new Collectible[inventory.length * 2];
			for (int i = 0; i < itemCount; i++) {
				newInventory[i] = inventory[i];
			}
			inventory = newInventory;
		}

		inventory[itemCount] = collectible;
		itemCount++;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		for (int i = 0; i < itemCount; i++) {
			weight += inventory[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return itemCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return inventory;
	}
}
