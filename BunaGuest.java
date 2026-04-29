//package classesObjects.messagePassing;

public class BunaGuest {
	 String name;
     int cupsReceived;

    BunaGuest(String n) {
        name = n;
        cupsReceived = 0;
    }

    // Guest SENDS message to host → requests coffee
    void requestCoffee(BunaHost host, String round) {
        System.out.println(name + " requests " + round + 
        		" from " + host.getName() + "...");

        // MESSAGE PASSING: guest calls method on host
        boolean served = host.serveCoffee(name, round);
        if (served) {
            cupsReceived++;
        }
    }   
    void displayStatus() {
        System.out.println(name + " has received " + 
        		cupsReceived + " cup(s) of Buna.");
    }
    /*Add a method called giveCompliment
     * This method should take a BunaHost object as a parameter
     * Inside the method the guest sends a compliment to the host by calling
     * the host's receiveCompliment method
     * */
    void giveCompliment(BunaHost host) {
        
        host.receiveCompliment(name,"The buna is amazing");
    }    
}
dfsfdgfgdf
