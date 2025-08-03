package co.imm;

public class Company {
private static String concat;

public static void main(String[] args) {
	String s= "Welcome";
	String s1 ="Welcome";
	System.out.println("Literal String");
	System.out.println(s);
	System.out.println(s1);
	System.out.println(System.identityHashCode(s));
	System.out.println(System.identityHashCode(s1));
	concat = s.concat(s1);
	System.out.println(concat);
	
	System.out.println("\nNon-literal String");
	StringBuffer s2=new StringBuffer("Welcome");
	StringBuffer s3=new StringBuffer("Welcome");
	System.out.println(s2);
	System.out.println(s3);
	System.out.println(System.identityHashCode(s2));
	System.out.println(System.identityHashCode(s3));
	s3=s2.append(s3);
	System.out.println(s3);
	

}
}
