
import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String u, String n, String b, double c) {
        usn = u;
        name = n;
        branch = b;
        cgpa = c;
    }

    void display() {
        System.out.println(usn+" "+name+" "+branch+" "+cgpa);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String,Student> map = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i=0; i<n; i++) {
            System.out.print("Enter USN: ");
            String u = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Branch: ");
            String b = sc.nextLine();
            System.out.print("Enter CGPA: ");
            double c = sc.nextDouble();
            sc.nextLine();

            Student s = new Student(u,name,b,c);
            list.add(s);
            map.put(u,s);
        }

        System.out.println("\nAll Students:");
        Iterator<Student> it = list.iterator();
        while(it.hasNext())
            it.next().display();

        System.out.print("\nEnter USN to search: ");
        String key = sc.nextLine();
        if(map.containsKey(key))
            map.get(key).display();
        else
            System.out.println("Student not found");

        System.out.print("\nEnter USN to remove: ");
        String r = sc.nextLine();
        if(map.containsKey(r)) {
            list.remove(map.get(r));
            map.remove(r);
            System.out.println("Removed successfully");
        } else
            System.out.println("Student not found");

        System.out.println("\nRemaining Students:");
        Iterator<Student> itr = list.iterator();
        while(itr.hasNext())
            itr.next().display();

        sc.close();
        System.out.println("Name: Preethi M");
        System.out.println("USN: 1BM26CS568-T");
    }
}
