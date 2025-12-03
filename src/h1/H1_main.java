package h1;

public class H1_main {
	public static void main(String[] args) {
	
	Zahl z = new Zahl(), y = new Zahl();	
	z.num = -5;
	y.num = 500;
	
	z.setPositive();
	y.setPositive();	
	
	z.setSmall();
	y.setSmall();
	
	z.setEven();
	y.setEven();
	
	System.out.println(z.positive);
	System.out.println(y.positive);
	System.out.println(z.small);
	System.out.println(y.small);
	System.out.println(z.even);
	System.out.println(y.even);
	}

}

class Zahl {
	boolean even, small, positive;
	int num;
	
	void setEven() {
		even = (((num / 2) * 2) == num);
	}
	
	void setSmall() {
		small = (num < 100);
	}
	
	void setPositive() {
		positive = (num > 0);
		
	}
}
















