package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
	/**
	* Main program:  The entry point of the program. The local time will be printed first,
	*      Then it will create two binary variables, add them and print the result.
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
		LocalTime currentTime = new LocalTime();
		System.out.println("The current local time is: " + currentTime);
//		Binary binary1=new Binary("00010001000");
//        System.out.println( "First binary number is "+binary1.getValue());
//		Binary binary2=new Binary("111000");
//        System.out.println( "Second binary number is "+binary2.getValue());
//		Binary sum= Binary.add(binary1,binary2);
//		System.out.println( "Their summation is "+sum.getValue());

		Scanner scan = new Scanner(System.in);
		int option = 0;
		Binary binary1 = new Binary("0");
		Binary binary2 = new Binary("0");
		do {
			switch (option){
				case 0:
					System.out.println("Please Enter a Binary Number:");
					String bin1 = scan.next();
					System.out.println("Please Enter another Binary Number:");
					String bin2 = scan.next();
					binary1 = new Binary(bin1);
					binary2 = new Binary(bin2);
					break;
				case 1:
					Binary sum= Binary.add(binary1, binary2);
					System.out.println("The ADDITION is " + sum.getValue());
					break;
				case 2:
					Binary or= Binary.or(binary1, binary2);
					System.out.println(("The OR operation results in " + or.getValue()));
					break;
				case 3:
					Binary and= Binary.and(binary1, binary2);
					System.out.println(("The AND operation results in " + and.getValue()));
					break;
				case 4:
					Binary multi= Binary.multiply(binary1, binary2);
					System.out.println(("The MULTIPLY operation results in " + multi.getValue()));
					break;
			}
			System.out.println("Please select 0 to choose new binary numbers, 1 to ADD them, 2 to OR them, 3 to AND them, 4 to MULTIPLY them, and 5 to exit:");
			option = scan.nextInt();
		} while(option != 5);
    }
}
