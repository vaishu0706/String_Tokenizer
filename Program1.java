import java.io.*;
class Program1 {
	public static void main(String[]args)throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Name:");
		String name = br.readLine();

		System.out.println("Enter SocietyNAme:");
		String sname = br.readLine();

		System.out.println("Enter Wing");
		char wing = (char)br.read();	

		System.out.println("Enter Flat No:");
		int no = Integer.parseInt(br.readLine());

		System.out.println(sname);
		System.out.println(name);
		System.out.println(no);
	}
}
