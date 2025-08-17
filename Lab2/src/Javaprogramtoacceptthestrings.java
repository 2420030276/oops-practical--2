import java.util.Scanner;

public class Javaprogramtoacceptthestrings {
	
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	
	System.out.print("Enter first string: ");
	String str1 = scanner.nextLine();
	
	System.out.print("Enter second string: ");
	String str2 = scanner.nextLine();
	
	System.out.println("\n--- Comparing String ---");
	System.out.println("str1.equals(str2): " + str1.equals(str2));
	System.out.println("str1 == str2:" + (str1 == str2));
	}
}
