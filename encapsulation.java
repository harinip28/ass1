      package ass1;
public class encapsulation {
    // Private field for encapsulation
	private String status;
// Getter method
    public String getStatus() {
        return status;
    }
  // Setter method
    public void setStatus(String status) {
        this.status = status;
    }
// Optional: A method to display current status
    public void displayStatus() {
    	
        System.out.println("Device status: " + status);
         }
 // Main method to test the class
    public static void main(String[] args) {
        encapsulation myDevice = new encapsulation();
// Set the device status
        myDevice.setStatus("Online");
// Get and print the device status
        System.out.println("Harini P");
    	System.out.println("2117240070106");
        System.out.println("Current Status: " + myDevice.getStatus());

        // Display using method
        myDevice.displayStatus();
        }}
