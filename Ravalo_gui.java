package project;
import javax.swing.JOptionPane;

public class Ravalo_gui {

	public static void main(String[] args) {
		
		 int hotel[][] = new int[7][5]; 
	        int choice;

	        while (true) {

	            String menu = "HOTEL RESERVATION SYSTEM\n"
	                        + "1. View Rooms\n"
	                        + "2. Check In\n"
	                        + "3. Check Out\n"
	                        + "4. Exit\n\n"
	                        + "Enter your choice:";

	            choice = Integer.parseInt(JOptionPane.showInputDialog(menu));

	            switch (choice) {

	                case 1: 
	                    String display = "";
	                    for (int i = 6; i >= 0; i--) {
	                        display += "Floor " + (i + 1) + ": ";
	                        for (int j = 0; j < 5; j++) {
	                            display += "[" + hotel[i][j] + "]";
	                        }
	                        display += "\n";
	                    }
	                    JOptionPane.showMessageDialog(null, display);
	                    break;

	                case 2: 
	                    int floorIn = Integer.parseInt(JOptionPane.showInputDialog("Enter floor (1-7):"));
	                    int roomIn = Integer.parseInt(JOptionPane.showInputDialog("Enter room (1-5):"));

	                    if (floorIn < 1 || floorIn > 7 || roomIn < 1 || roomIn > 5) {
	                        JOptionPane.showMessageDialog(null, "Invalid input!");
	                        break;
	                    }

	                    int confirmIn = JOptionPane.showConfirmDialog(null,
	                            "Confirm Check-In?\nFloor " + floorIn + ", Room " + roomIn);

	                    if (confirmIn == JOptionPane.YES_OPTION) {
	                        if (hotel[floorIn - 1][roomIn - 1] == 0) {
	                            hotel[floorIn - 1][roomIn - 1] = 1;
	                            JOptionPane.showMessageDialog(null, "Check-in successful!");
	                        } else {
	                            JOptionPane.showMessageDialog(null, "Room already occupied!");
	                        }
	                    }
	                    break;

	                case 3: 
	                    int floorOut = Integer.parseInt(JOptionPane.showInputDialog("Enter floor (1-7):"));
	                    int roomOut = Integer.parseInt(JOptionPane.showInputDialog("Enter room (1-5):"));

	                    if (floorOut < 1 || floorOut > 7 || roomOut < 1 || roomOut > 5) {
	                        JOptionPane.showMessageDialog(null, "Invalid input!");
	                        break;
	                    }

	                    int confirmOut = JOptionPane.showConfirmDialog(null,
	                            "Confirm Check-Out?\nFloor " + floorOut + ", Room " + roomOut);

	                    if (confirmOut == JOptionPane.YES_OPTION) {
	                        if (hotel[floorOut - 1][roomOut - 1] == 1) {
	                            hotel[floorOut - 1][roomOut - 1] = 0;
	                            JOptionPane.showMessageDialog(null, "Check-out successful!");
	                        } else {
	                            JOptionPane.showMessageDialog(null, "Room already empty!");
	                        }
	                    }
	                    break;

	                case 4: 
	                    JOptionPane.showMessageDialog(null, "Thank you! Exiting program.");
	                    System.exit(0);
	                    break;

	                default:
	                    JOptionPane.showMessageDialog(null, "Invalid choice!");
	            }
	        }
	    }
	}
