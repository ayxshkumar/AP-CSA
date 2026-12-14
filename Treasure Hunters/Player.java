/*
 * Name:          Ayush Kumar
 * Partner:       Matthew Yang
 * Course:        AP Computer Science A
 * Instructor:    Mr. Virak
 * Assignment:    Unit 2 Mid-Unit Project - Choose Your Own Adventure
 * Due Date:      12/07/2026
 * Description:   "The Pirate Token Hunt" - a text adventure based off the video game Fortnite. 
 *                The player drops onto a pirate island hunting for the rare Pirate Token.
 *                Choices about the treasure map, the route, and the vault (plus a
 *                random storm) lead to one of four endings.
 */
public class Player
{
    public String name;
    private int health;
    private int gold;
    // null until the player picks something up
    private String item;

    // constructor sets name, starts health at 100, gold at 10, item at null
    public Player(String name)
    {
        this.name = name;
        health = 100;
        gold = 10;
        item = null;
    }

    // accessors

    private String getName()
    {
        return name;
    }

    public int getHealth()
    {
        return health;
    }

    public int getGold()
    {
        return gold;
    }

    // may return null if the player is not carrying anything
    public String getItem()
    {
        return item;
    }

    // void methods 

    // lowers health by damage; health never drops below 0
    public void takeDamage(int damage)
    {
        if (damage > 0)
        {
            health = health - damage;
        }
        if (health < 0)
        {
            health = 0;
        }
    }

    // Stores the new item (the player can only carry one, so it replaces the old one).
    // A null or blank item is ignored.
    public void pickUp(String newItem)
    {
        if (newItem != null && newItem.trim().length() > 0)
        {
            item = newItem.trim().toLowerCase();
        }
    }

    // Subtracts cost from gold only if the player can afford it
    public void spend(int cost)
    {
        if (canAfford(cost))
        {
            gold = gold - cost;
        }
    }

    // Adds treasure the player finds; negative amounts are ignored
    public void addGold(int amount)
    {
        if (amount > 0)
        {
            gold = gold + amount;
        }
    }

    // non-void (boolean) methods

    public boolean isAlive()
    {
        return health > 0;
    }

    public boolean canAfford(int cost)
    {
        return gold >= cost;
    }

    // Short-circuit guard: if item is null, && stops before item.equalsIgnoreCase(...)
    // runs, which prevents a NullPointerException.
    public boolean hasItem(String itemName)
    {
        return item != null && item.equalsIgnoreCase(itemName);
    }

    // status line, e.g. "Ava | Health: 85 | Gold: 20 | Item: map"
    @Override
    public String toString()
    {
        String itemText = (item == null) ? "none" : item;
        return name + " | Health: " + health + " | Gold: " + gold + " | Item: " + itemText;
    }
}