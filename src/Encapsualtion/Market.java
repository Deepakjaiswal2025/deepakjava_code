package Encapsualtion;

public class Market {
	public static void main(String[] args) {
		Bag b = new Bag("pink",-5000);
		System.out.println(b.getColor());
		System.out.println(b.getPrice());
		b.setColor("white");
		b.setPrice(100);
		System.out.println(b.getColor());
		System.out.println(b.getPrice());
	}

}
