
import java.util.Scanner;
class EmailDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());
        System.out.println("Username: " + email.substring(0, email.indexOf("@")));
        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println("Domain: " + domain);
        System.out.println("Valid institution: " + domain.equals("bmsce.ac.in"));

        System.out.println("Lowercase: " + email.toLowerCase());
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();
        System.out.println(email.startsWith(prefix));

        System.out.println("Ends with valid domain: " + email.endsWith("bmsce.ac.in"));
        System.out.println("Updated email: " + email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.print("Enter sequence to search: ");
        String search = sc.nextLine();
        System.out.println("Contains: " + email.contains(search));

        System.out.println("Trimmed email: " + email.trim());

        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();
        System.out.println("Emails are identical: " + email.trim().equalsIgnoreCase(email2.trim()));

        sc.close();
    }
}
