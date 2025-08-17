import java.util.Date;
public class java_program_display_dateandtime {

	public static void main(String[] args) {
		Date currentDate = new Date();
Date epochDate = new Date(0);
System.out.println("Current Date and Time: " + currentDate);
System.out.println("Milliseconds since Jan 1,1970: " + currentDate.getTime());
System.out.println("Is currentDate after epochDate? " + currentDate.after(epochDate));
System.out.println("Comparison result (compareTo):" +currentDate.compareTo(epochDate));
	}
}