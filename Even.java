package day01;

import java.util.Scanner;
public class Even {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("First number:");
	int n=sc.nextInt();
	
	System.out.println("First number:");
	int m=sc.nextInt();
	
//	for (int i = n; i <= m; i++) {
//        if (i % 2 == 0) {
//            System.out.println(i);
//        }
//    }
//	for (int i = n; i <= m; i++) {
//        if (i % 2 == 1) {
//            System.out.println(i);
//        }
//    }
	
	
	for (int i=n; i <= m; i+=2) {
        
            System.out.println(i);
        
    }
	

}
}
