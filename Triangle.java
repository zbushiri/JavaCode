package Prcatice;
import java.util.Scanner;
public class Triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner key = new Scanner(System.in);
		
		
		System.out.print("Enter a number: ");
		int width = key.nextInt();
		
		for (int i=0; i < width; i++) {

			
			for (int j = width; j > i; j--)
			{
				System.out.print("*");
			}
		System.out.println();
		}
	}

}
