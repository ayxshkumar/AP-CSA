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
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("FORTNITE: The Pirate Token Hunt");
        System.out.print("Enter your name: ");
        String name = in.nextLine().trim();
        // ternery operator: use a default name if the player just presses Enter
        Player player = new Player(name.length() == 0 ? "Jonesy" : name);
        System.out.println(player);

        // decision 1: the treasure map (String input)
        System.out.println();
        System.out.println("You jump from the Battle Bus and glide onto Pirate Island.");
        System.out.println("An old treasure map is stuck in the sand where you land.");
        String takeMap = askText(in, "Take the map? (yes/no): ");

        if (takeMap.equals("yes"))
        {
            player.pickUp("map");
            System.out.println("You roll up the map. It shows hidden chests on the island.");
        }
        else if (takeMap.equals("no"))
        {
            System.out.println("You leave it. Who needs a map anyway?");
        }
        else
        {
            System.out.println("You hesitate and the wind blows the map away. No map.");
        }
        System.out.println(player);

        // decision 2: where to loot (numbered menu with switch)
        System.out.println();
        System.out.println("Rumor says the Pirate Token is hidden on this island. Where first?");
        System.out.println("  1. Explore the dark sea cave");
        System.out.println("  2. Board the pirate ship and search the captain's cabin");
        System.out.println("  3. Search the beach");
        int route = askNumber(in, "Choose 1, 2, or 3: ");

        switch (route)
        {
            case 1:
                System.out.println("You walk into the sea cave.");
                break;
            case 2:
                System.out.println("You climb aboard the pirate ship.");
                break;
            case 3:
                System.out.println("You start digging around the beach.");
                break;
            default:
                System.out.println("That's not a choice. You wander into the sea cave.");
                route = 1;
                break;
        }

        if (route == 1)
        {
            // Nested if: the map only matters because you are in the cave
            if (player.hasItem("map"))
            {
                System.out.println("The map marks a hidden chest. +15 Gold Bars!");
                player.addGold(15);
            }
            else
            {
                System.out.println("Without a map you fall through a hidden pit. -30 health.");
                player.takeDamage(30);
            }
        }
        else if (route == 2)
        {
            System.out.println("A golden key hangs on a hook by the captain's desk.");
            // Short-circuit guard: getItem() != null is checked first, so if the player
            // has no item, .equals() is never called on null (prevents a
            // NullPointerException).
            if (player.getItem() != null && player.getItem().equals("map"))
            {
                String swap = askText(in, "You can only carry one thing. "
                        + "Drop the map for the key? (yes/no): ");
                if (swap.equals("yes"))
                {
                    player.pickUp("key");
                    System.out.println("You drop the map and grab the key.");
                }
                else
                {
                    System.out.println("You keep the map and leave the key behind.");
                }
            }
            else
            {
                player.pickUp("key");
                System.out.println("You grab the key.");
            }
        }
        else
        {
            System.out.println("You find a pile of loot in the sand. +10 Gold Bars!");
            player.addGold(10);
        }

        // random event: the storm
        System.out.println();
        boolean stormCloses = Math.random() < 0.40;    // 40% chance
        if (stormCloses)
        {
            System.out.println("WARNING: The storm is closing in fast!");
            if (player.hasItem("map") || player.getHealth() >= 80)
            {
                String escape = player.hasItem("map")
                        ? "Your map shows a shortcut" : "You sprint at full health";
                System.out.println(escape + ", and you make it into the safe zone.");
            }
            else
            {
                System.out.println("You're too slow and get caught in the storm. -35 health.");
                player.takeDamage(35);
            }
        }
        else
        {
            System.out.println("The storm stays far away. The island is quiet.");
        }
        System.out.println(player);

        // decision 3: go for the vault or leave (String input)
        System.out.println();
        System.out.println("You spot Skull Rock. A steep cliff climbs to the pirate vault.");
        System.out.println("A Battle Bus extraction point is waiting on the beach.");
        String direction = askText(in, "Go to the vault or extract? (vault/extract): ");
        boolean goDeeper = direction.equals("vault");
        boolean vaultOpen = false;

        if (!goDeeper)
        {
            System.out.println("You run for the extraction point.");
        }
        else
        {
            // Cliff climb: being hurt or weighed down by Gold Bars makes it harder.
            // De Morgan equivalent: player.getHealth() > 50 && player.getGold() <= 20
            if (!(player.getHealth() <= 50 || player.getGold() > 20))
            {
                System.out.println("You climb the cliff easily.");
            }
            else
            {
                System.out.println("Hurt or weighed down, you slip on the climb. -10 health.");
                player.takeDamage(10);
            }

            // decision 4: the vault door (numbered menu, if/else chain)
            System.out.println();
            System.out.println("The vault door has a keyhole and a slot marked 20 Gold Bars.");
            System.out.println("  1. Use a key");
            System.out.println("  2. Pay 20 Gold Bars");
            System.out.println("  3. Smash the door with your pickaxe");
            int vaultChoice = askNumber(in, "Choose 1, 2, or 3: ");

            // remembers old choice; the key only works if you took it on the ship
            if (vaultChoice == 1 && player.hasItem("key"))
            {
                System.out.println("The key clicks. The vault door swings open!");
                vaultOpen = true;
            }
            else if (vaultChoice == 2 && player.canAfford(20))
            {
                player.spend(20);
                System.out.println("The Gold Bars drop in. The vault door swings open!");
                vaultOpen = true;
            }
            else if (vaultChoice == 3)
            {
                System.out.println("You swing your pickaxe. Rocks fall from the ceiling! "
                        + "-40 health.");
                player.takeDamage(40);
                if (player.isAlive())
                {
                    System.out.println("Dusty and hurt, you break through the door.");
                    vaultOpen = true;
                }
            }
            else
            {
                System.out.println("Nothing happens. You can't open it that way.");
                System.out.println("The storm is coming, so you run for the extraction point.");
            }
        }

        // endings
        System.out.println();
        int endingNumber;
        String endingTitle;
        if (!player.isAlive())
        {
            System.out.println("The falling rocks knock your health to zero...");
            endingNumber = 3;
            endingTitle = "ELIMINATED";
        }
        else if (vaultOpen && player.getHealth() >= 50)
        {
            System.out.println("A glowing chest sits in the vault. Inside: THE PIRATE TOKEN!");
            System.out.println("The Pirate Shop is unlocked. +100 Gold Bars!");
            player.addGold(100);
            endingNumber = 1;
            endingTitle = "PIRATE SHOP UNLOCKED";
        }
        else if (vaultOpen)
        {
            System.out.println("You grab the Pirate Token and limp out of the vault.");
            System.out.println("You barely made it, but it's yours. +100 Gold Bars!");
            player.addGold(100);
            endingNumber = 4;
            endingTitle = "TOKEN, BARELY";
        }
        else
        {
            System.out.println("You make it out safely, but the Pirate Token is still out there.");
            endingNumber = 2;
            endingTitle = "BACK TO THE LOBBY";
        }
        System.out.println();
        System.out.println("*** ENDING " + endingNumber + " of 4: " + endingTitle + " ***");

        // player rank ranges checked from highest to lowest so every branch is reachable
        String rank;
        if (player.getGold() >= 100)
        {
            rank = "Legendary Looter";
        }
        else if (player.getGold() >= 25)
        {
            rank = "Treasure Hunter";
        }
        else if (player.getGold() >= 15)
        {
            rank = "Beachcomber";
        }
        else
        {
            rank = "Default Skin";
        }

        // null check before calling a method on the item
        String carried;
        if (player.getItem() != null)
        {
            carried = player.getItem().toUpperCase();
        }
        else
        {
            carried = "NOTHING";
        }

        String barWord = (player.getGold() == 1) ? "bar" : "bars";
        System.out.printf("Final status -> %s | Health: %3d | Gold: %3d %s | Carrying: %s%n",
                player.getName(), player.getHealth(), player.getGold(), barWord, carried);
        System.out.printf("Rank: %s%n", rank);

        in.close();
    }

    // Prints a prompt and returns the player's answer trimmed and lowercased
    public static String askText(Scanner in, String prompt)
    {
        System.out.print(prompt);
        return in.nextLine().trim().toLowerCase();
    }

    // Prints a prompt and reads a whole number. Non-number input returns 0,
    // every menu treats as an invalid choice (so the game never crashes).
    public static int askNumber(Scanner in, String prompt)
    {
        System.out.print(prompt);
        int choice = 0;
        if (in.hasNextInt())
        {
            choice = in.nextInt();
        }
        // clear the rest of the line
        in.nextLine();
        return choice;
    }
}