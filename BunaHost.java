//package classesObjects.messagePassing;
public class BunaHost {
	String name;
    int cupsAvailable;
   
    BunaHost(String n, int cups) {
        name = n;
        cupsAvailable = cups;
    }
    // Message: guest requests a cup of Buna
    boolean serveCoffee(String guestName, String round) {
        if (cupsAvailable > 0) {
            cupsAvailable--;
            System.out.println(name + " serves " + round + " to " + 
            		guestName + ". Cups remaining: " + cupsAvailable);
            return true;
        }
        System.out.println(name + " has no more coffee to serve!");
        return false;
    }
    String getName() { return name; }

    
    
    /*Add a method called receiveCompliment
     * This method should take the guest's name and the compliment message
     * as parameters.
     * Inside the method, the host prints the compliment received and
     * responds politely.*/
    void receiveCompliment(String guestName,String message){
        System.out.println( guestName +" compliment to "+ name +":"+ message );
        System.out.println(name + " respond to "+ guestName+ ":"+" Thank you very much");

    }
}
