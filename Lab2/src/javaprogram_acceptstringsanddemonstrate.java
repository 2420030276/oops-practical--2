import java.util.Scanner;

public class javaprogram_acceptstringsanddemonstrate {

	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);	
System.out.printf("Enter a string: ");
String input = scanner.nextLine();

System.out.println("\n--- Demonstrating String Methods ---");

if(input.length()> 0) {
	System.out.println("charAt(0):" + input.charAt(0));
} else {
	System.out.println("charAt(0): String is empty.");
}
System.out.println("length():" + input.length());
System.out.println("toUpperCase():" + input.toUpperCase());
System.out.println("toLowercase():" + input.toLowerCase());
if(input.length()>=5) {
	System.out.println("substring(2,5):" + input.substring(2,5));
} else {
	System.out.println("substring(2,5): Not enough characters.");
}
System.out.println("replace(\"Java\",\"World\"):" + input.replace("Java","World"));
}
}