import java.util.*;
class Program3 {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter info:");
		String info = sc.next();

		StringTokenizer st = new StringTokenizer(info, "!");

		System.out.println(st.nextToken());
		System.out.println(st.nextToken());
	}
}
