package day01;


import java.util.Scanner;
public class Stringbuilder {
public static void main(String[] args) {
	System.out.println(palindrome("mom"));
	System.out.println(palindrom("Done"));
	System.out.println("Enter the word;");
	Scanner sc=new Scanner(System.in);
	System.out.println(palin(sc.next()));
	
}
static boolean palindrome(String str) {
	StringBuilder a =new StringBuilder(str);
	a.reverse();
	if(a.toString().equals(str)) {
		return true;
	}
	return false;
}
//String
static String palindrom(String str) {
	StringBuilder a =new StringBuilder(str);
	a.reverse();
	if(a.toString().equals(str)) {
		return ("is a palidrome");
	}
	return ("Is not a palindrome");
}
static String palin(String str) {
	StringBuilder a =new StringBuilder(str);
	a.reverse();
	if(a.toString().equals(str)) {
		return str+"is a palidrome";
	}
	return str+"Is not a palindrome";
}

}
