package day01;


public class Stringpara {
public static void main(String[] args) {
	String a="This is a java class";
	System.out.println(wordcount(a));
	System.out.println(wordcount2(a));
}
static int wordcount(String a) {
	int count=1;
	for(int i=0;i<a.length();i++) {
		if(a.charAt(i)==' ') {
			count++;
		}
	}
	return count;
}
//wordcount2
static int wordcount2(String a) {
	return a.split(" ").length; //string->array->integer
}
}
