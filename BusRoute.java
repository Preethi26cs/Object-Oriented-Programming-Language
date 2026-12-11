
import java.util.*;

class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n1.Add First 2.Add Last 3.Add Position");
            System.out.println("4.Remove Name 5.Remove Position");
            System.out.println("6.Search 7.Display 8.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch) {
                case 1:
                    System.out.print("Enter stop: ");
                    stops.addFirst(sc.nextLine());
                    System.out.println("Added successfully");
                    break;

                case 2:
                    System.out.print("Enter stop: ");
                    stops.addLast(sc.nextLine());
                    System.out.println("Added successfully");
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    int p = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter stop: ");
                    String s = sc.nextLine();
                    if(p >= 1 && p <= stops.size()+1) {
                        stops.add(p-1,s);
                        System.out.println("Added successfully");
                    } else System.out.println("Invalid position");
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    String name = sc.nextLine();
                    if(stops.remove(name))
                        System.out.println("Removed successfully");
                    else System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    if(pos >= 1 && pos <= stops.size()) {
                        stops.remove(pos-1);
                        System.out.println("Removed successfully");
                    } else System.out.println("Invalid position");
                    break;

                case 6:
                    System.out.print("Enter stop: ");
                    String search = sc.nextLine();
                    System.out.println(stops.contains(search) ?
                        "Stop found" : "Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while(ch != 8);

        sc.close();
        
        System.out.println("Name: Preethi M");
        System.out.println("USN: 1BM26CS568-T");
    }
}
