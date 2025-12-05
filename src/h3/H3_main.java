package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Mensch m1 = new Mensch();
		
		  System.out.println("Am Anfang");
	      System.out.println("Name: " + m1.getName());
	      System.out.println("Geburtsjahr: " + m1.getGebJahr());
	      System.out.println("Alter: " + m1.getAlter());

	       m1.setName("Elsa");
	       m1.setGebJahr(2010);
	       m1.setAlter();   // Alter neu berechnen!

	        // 4. Neue Werte ausgeben
	       System.out.println("Nach Änderung");
	       System.out.println("Name: " + m1.getName());
	       System.out.println("Geburtsjahr: " + m1.getGebJahr());
	       System.out.println("Alter: " + m1.getAlter());
	}

}
