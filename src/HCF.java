public class HCF {
    public static void main(String[] args) {
		int x = 12, y = 18;
		while(x!=y) {
			if(x>y) {
				x-=y;
			}else y-=x;
		}
		System.out.println(x);
	}
}
