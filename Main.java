//package classesObjects.messagePassing;
public class Main {
	public static void main(String[] args) {
		// Create objects
        BunaHost host = new BunaHost("Almaz", 3);
        BunaGuest guest1 = new BunaGuest("Dawit");
        BunaGuest guest2 = new BunaGuest("Selam");

        System.out.println("=== Buna Ceremony Begins ===\n");

        // MESSAGE PASSING: guest1 → host
       // guest1.askToStartCeremony(host);
        System.out.println();

        // MESSAGE PASSING: guests → host (request coffee)
        guest1.requestCoffee(host, "Abol (1st round)");
        guest2.requestCoffee(host, "Abol (1st round)");
        guest1.requestCoffee(host, "Tona (2nd round)");
        guest2.requestCoffee(host, "Tona (2nd round)");
        System.out.println();

        // MESSAGE PASSING: guest → host (compliment)
        guest1.giveCompliment(host);
        //   guest2.giveCompliment(host);
        System.out.println();

        // Display each guest's status
        guest1.displayStatus();
        guest2.displayStatus();
	}
}


