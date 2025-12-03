package h3;

public class H3_main {
	public static void main(String[] args) {
	Mensch e = new Mensch();
	
	e.setName("Emma");
	e.setGebJahr(2006);	
	e.setAlter();
	
	System.out.println(e.getName());
	System.out.println(e.getGebJahr());
	System.out.println(e.getAlter());
	}

}

class Mensch {
	String name;
	int gebJahr, alter;
	
	void setName(String n) {
		name = n; 
	}
	
	void setGebJahr(int g) {
		gebJahr = g;
	}
	
	void setAlter() {
		alter = 2025 - gebJahr;
	}
	
	String getName() {
		return name;
	}
	
	int getGebJahr() {
		return gebJahr;
	}
	
	int getAlter() {
		return alter;
	}
}













