package day01;



public class Reverse {
public static void main(String[] args) {
	
	String a="Nikhil";
	String reverse="";
	
	for(int i= a.length()-1;i>=0;i--) {
		reverse += a.charAt(i);
	}
	System.out.println("reverse:");
	 System.out.println(reverse);
	 
	
}


static String rev(String str) {
 StringBuilder a=new StringBuilder(str);	
 a.reverse();
return str;
}
}