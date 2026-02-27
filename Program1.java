// Dalila Spencer
// 2026-02-25

package dms_week6;

import java.util.Scanner;

public class Program1 {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		String first_name, middle_name, last_name, full_name;

		System.out.println("Enter your first name: ");
		first_name = userinput.nextLine();
		System.out.println("Enter your middle name or initial: ");
		middle_name = userinput.nextLine();
		System.out.println("Enter your last name: ");
		last_name = userinput.nextLine();
		
		full_name = first_name + " " + middle_name + " " + last_name;
		
		System.out.println("Your full name is: " + full_name);
		
		
	}

}
