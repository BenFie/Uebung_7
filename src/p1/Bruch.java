package p1;

public class Bruch {

	public int zaehler = 5;
	public int nenner = 2;
	
	public Bruch(int z, int n) {
		
		zaehler = z;
		nenner = n;
		
	}


public String toString() {
	
	return zaehler + ":" + nenner;
}
}