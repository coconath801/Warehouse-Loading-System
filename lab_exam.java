package vadil;

import java.util.ArrayDeque;
import java.util.Scanner;

class Item{
	private String code;
    private String name;
    private String quantity;
    
    public Item(String code, String name, String quantity) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }
    
    @Override
    public String toString() {
        return code + " | " + name + " | " + quantity;
    }
    
}

class Truck{
	private String plate;
    private String driver;
    
    public Truck(String plate, String driver) {
        this.plate = plate;
        this.driver = driver;
        
    }
    @Override
    public String toString() {
        return plate + " | " + driver ;
    }
    
}

class WarehouseLoadingSystem{
	ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
	ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
	
	void storeItem() {
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter code: ");
		String code = scan.next();
		
		System.out.println("Enter name: ");
		String name = scan.next();
		
		System.out.println("Enter quantity: ");
		String quantity = scan.next();
		
		Item item = new Item(code, name, quantity);
        warehouseStack.push(item);
        System.out.println("\nStored: " + item);
        scan.close();
	
		
	}
	
	void viewWarehouseStack() {
		
		 if (warehouseStack.isEmpty()) {
             System.out.println("\nNo stack in warehouse");
         } else {
             System.out.println("\nTOP →");
             for (Item stack : warehouseStack) {
                 System.out.println(stack);
             }
             System.out.println("← BOTTOM");
         }
         }
        
	
	void registerTruck() {
		// ask user for plate, driver
		// create Truck object
		// truckQueue.offer(truck)
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter plate: ");
        String plate = sc.nextLine();
        System.out.print("Enter driver name: ");
        String driver = sc.nextLine();
        Truck s = new Truck(plate, driver);
        truckQueue.offer(s);
        System.out.println("\nRegistered: " + s);
        sc.close();
		}
	
	void viewWaitingTrucks() {
		// print "FRONT →"
		// loop through truckQueue
		// print each truck
		// print "← REAR"
		
		 if (truckQueue.isEmpty()) {
             System.out.println("\nNo trucks waiting.");
         } else {
             System.out.println("\nFRONT →");
             for (Truck truck : truckQueue) {
                 System.out.println(truck);
             }
             System.out.println("← REAR");
         }
		}
	
	void loadNextTruck() {
		// pop item from warehouseStack
		// poll truck from truckQueue
		// if both not null → print "Loaded: [item] → [truck]"
		// else → print "No items or trucks available"
		
		 if (warehouseStack.isEmpty() || truckQueue.isEmpty()) {
             System.out.println("\nCannot load: Either no  stack or no truck.");
         } else {
             Item Item = warehouseStack.pop();
             Truck nextTruck = truckQueue.poll();
             System.out.println("\nLoaded: " + Item + " → " + nextTruck);
             System.out.println("Remaining containers: " + warehouseStack.size());
             System.out.println("Remaining ships waiting: " + truckQueue.size());
         }
		}
	void run() {
		Scanner scanner = new Scanner (System.in);
		System.out.println("+++ Warehouse Loading System +++");
		System.out.println("[1] Store Item (Push)");
		System.out.println("[2] View Warehouse Stack");
		System.out.println("[3] Register Truck");
		System.out.println("[4] View Waiting Trucks");
		System.out.println("[5] Load Next Truck");
		System.out.println("[0] Exit");
		int choice = scanner.nextInt();
		do {
		// display menu
		// read choice
		switch(choice) {
		case 1: storeItem(); break;
		case 2: viewWarehouseStack(); break;
		case 3: registerTruck(); break;
		case 4: viewWaitingTrucks(); break;
		case 5: loadNextTruck(); break;
		case 0: System.out.println("Exiting..."); break;
		
		}
		} while(choice != 0);
		}


}

public class lab_exam {
	public static void main (String[]args) {
		new WarehouseLoadingSystem().run();
		
	}

}
