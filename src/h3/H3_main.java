package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int i = 99;
int j = 101;
int k = -10;
if ( i>j && i<=200 && j<=100) {
	k = 1;
} else if ( i > j && i> 200 && j<=100) {
	k=2;
	} 
      else if (i > j && i > 200 && j > 100) {
          k = 3;
	} else if ( i<=j && i<=200 && j<=100) {
		k=4; 
	} 
System.out.println("k = " + k);

}}
