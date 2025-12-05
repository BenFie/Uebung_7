package h3;

public class Mensch {

	public String name = "John";
	public int gebJahr = 1998;
	public int alter = 20;
	
	
	


public void setName(String a) {
	
	name = a;
}

public void setGebJahr(int a) {
	
	gebJahr = a;
}

public void setAlter() {

		alter = 2025 - gebJahr;
}

public String getName() {
	return name;
}

public int getGebJahr() {
	return gebJahr;
}

public int getAlter() {
	return alter;
}
}