package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Bruch a = new Bruch(5,2);
		Bruch b = new Bruch(3,4);
		
		multFrac(a,b);
	}
		
		public static void multFrac(int z1, int n1, int z2, int n2) {
		
		int zaehler = z1 * z2;
		int nenner = n1 * n2;
		
		System.out.println(zaehler + ":" + nenner);
		
		}
		
		public static void multFrac(Bruch a, Bruch b) {
			
		int zaehler = a.zaehler * b.zaehler;
		int nenner = a.nenner * b.nenner;
		
		System.out.println(zaehler + ":" + nenner);
		
		}
	}

