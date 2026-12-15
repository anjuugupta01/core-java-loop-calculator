import java.util.Scanner;

import com.addition.Addition;
import com.division.Division;
import com.extraProgram.Cube;
import com.extraProgram.Square;
import com.multiplication.Multiplication;
import com.subtraction.Subtraction;


public class Calculate { //Menu-based calculator: keeps running until the user chooses Exit


	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		boolean flag = true;
		
	
		while (flag) {	// Main menu loop

			System.out.println("Enter 1 for addition");
			System.out.println("Enter 2 for subtraction");
			System.out.println("Enter 3 for multiplication");
			System.out.println("Enter 4 for division");
			System.out.println("Enter 5 for extra program");
			System.out.println("Enter 6 for Exit ");

			int option = sc.nextInt();

			switch (option) {
			
			case 1: {// Addition menu: add 2 or 3 numbers

				boolean flag1 = true;
				
				while (flag1) { // Keep showing the addition menu until the user goes back or exits

					System.out.println("you have selected addition");
					System.out.println("Enter 1 for adding 2 no");
					System.out.println("Enter 2 for adding 3 no");
					System.out.println("Enter 3  for Main menu ");
					System.out.println("Enter 4 for exit ");

					int op = sc.nextInt();

					switch (op) { // Run the addition option the user picked


					case 1: {
						System.out.println("Enter 1st number");
						int num1 = sc.nextInt();

						System.out.println("Enter 2nd number");
						int num2 = sc.nextInt();

						Addition a = new Addition();
						int add_op = a.add(num1, num2);
						System.out.println("result of adding 2 no is " + add_op);
						break;
					}
					case 2: {
						System.out.println("Enter 1st Number ");
						int a = sc.nextInt();
						System.out.println("Enter 2nd Number ");
						int b = sc.nextInt();
						System.out.println("Enter 3rd Number ");
						int c = sc.nextInt();

						int add3 = Addition.addThree(a, b, c);
						System.out.println("Result of Adding three no " + add3);

						break;
					}
					case 3: {
						flag1 = false;
						break;
					}
					case 4: {
						flag1 = false;
						flag = false;
						System.out.println("Exited");
						break;

					}
					default: {
						System.out.println("invalid number");
					}

					}

				}
				break;

			}
			case 2: {

				boolean flag2 = true;

				while (flag2) {// Keep showing the subtraction menu until the user goes back or exits

					System.out.println("you have selected subtraction");
					System.out.println("Enter 1 to Enter numbers");
					System.out.println("press 2  for main menu");
					System.out.println("Enter 3  for exit ");

					int ap = sc.nextInt();

					switch (ap) {// Subtract, return to the main menu, or exit


					case 1: {

						System.out.println("Enter 1st Number ");
						int a = sc.nextInt();
						System.out.println("Enter 2nd Number ");
						int b = sc.nextInt();

						int rs = Subtraction.sub(a, b);
						System.out.println("Results of Subration " + rs);

						break;
					}

					case 2: {
						flag2 = false;
						break;
					}
					case 3: {
						flag2 = false;
						flag = false;
						System.out.println("Exited");
						break;
					}
					default: {
						System.out.println("invalid ");

					}
					}

				}
				break;

			}

			case 3: {

				boolean flag3 = true;
				while (flag3) {// Keep showing the multiplication menu until the user goes back or exits
					System.out.println("you have selected Multiplication");
					System.out.println("Enter 1 for Multiply 2 no");
					System.out.println("Enter 2 for Multiply 3 no");
					System.out.println("Enter 3  for Main menu ");
					System.out.println("Enter 4 for Exit");

					int a = sc.nextInt();

					switch (a) {// Multiply 2 or 3 numbers, return to the main menu, or exit


					case 1: {
						System.out.println("Multipling 2 number");
						System.out.println("Enter 1 Digit ");
						int x = sc.nextInt();
						System.out.println("Enter 2nd Digit ");
						int y = sc.nextInt();

						int xy = Multiplication.multiply(x, y);
						System.out.println("Result of  multiplication is " + xy);
						break;
					}
					case 2: {
						System.out.println("Multipling 3 number");
						System.out.println("Enter 1st Digit ");
						int z = sc.nextInt();
						System.out.println("Enter 2nd Digit");
						int x = sc.nextInt();
						System.out.println("Enter 3rd Digit");
						int y = sc.nextInt();

						Multiplication ab = new Multiplication();
						int xy = ab.multipluThree(z, x, y);
						System.out.println("Result of Multiplication  of 3  numbers is " + xy);
						break;

					}
					case 3: {
						flag3 = false;
						break;
					}
					case 4: {
						flag3 = false;
						flag = false;
						System.out.println("Exited ");
						break;
					}
					default: {
						System.out.println("Invalid Input ");
					}
					}
				}
				break;
			}
			// division
			case 4: {
				boolean flag4 = true;

				while (flag4) {// Keep showing the division menu until the user goes back or exits


					System.out.println("you have selected Divion");
					System.out.println("Enter 1 for Enter Digits ");
					System.out.println("Enter 2 for main Menu");
					System.out.println("Enter 3 for Exit ");

					int apc = sc.nextInt();

					switch (apc) {// Divide, return to the main menu, or exit

					case 1: {

						System.out.println("Enter 1st number");
						int a = sc.nextInt();
						System.out.println("Enter 2nd  number");
						int b = sc.nextInt();

						System.out.println(
								b == 0 ? "Cannot divide by zero" : "Result of division is " + Division.divide(a, b));

						break;

					}
					case 2: {
						flag4 = false;

						break;

					}
					case 3: {
						flag4 = false;
						flag = false;
						System.out.println("Exited");
						break;

					}
					default: {
						System.out.println("Ivalid input");
					}
					}
				}
				break;
			}

			// extra program
			case 5: {
				boolean flag5 = true;
				while (flag5) {// Keep showing the square and cube menu until the user goes back or exits

					System.out.println("you have selected addition");
					System.out.println("Enter 1 for Square  no");
					System.out.println("Enter 2 for cube  no");
					System.out.println("enter 3 for Main menu");
					System.out.println("Enter 4  for exit ");

					int a = sc.nextInt();

					switch (a) {// Find a square or cube, return to the main menu, or exit


					case 1: {
						System.out.println(" You have selected for Square ");
						System.out.println("Enter the Digit ");
						int x = sc.nextInt();

						int ab = Square.squ(x);
						System.out.println("Square of number is  " + ab);

						break;

					}
					case 2: {
						System.out.println("ypu have selected for Cube");
						System.out.println("Enter the Digit ");
						int ab = sc.nextInt();

						int x = Cube.cube(ab);
						System.out.println("Cube of a number is " + x);
						break;
					}
					case 3: {
						flag5 = false;

						break;
					}
					case 4: {
						flag5 = false;
						flag = false;
						System.out.println("Exited ");

						break;

					}
					default: {
						System.out.println("invalid input ");

					}

					}
				}
				break;

			}
			case 6: {
				flag = false;
				System.out.println("Exited");
				break;
			}
			default: {
				System.out.println("invalid option");
			}

			}// Main Switch Ends here 

		}
	}
}
