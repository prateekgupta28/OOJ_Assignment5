import java.util.*;

class Program15{
	public static void main(String args[]){
		Map<String, Integer> books = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Book details (or type 'done' to finish): ");
		while(true){
			System.out.print("Enter Name : ");
			String name = sc.nextLine();
			
			if(name.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter number : ");
			int num = Integer.parseInt(sc.nextLine());
			
			books.put(name,num);
		}
		System.out.println("Inventory : "+books);
		System.out.print("Brrow : ");
		String borrow = sc.nextLine();
		int n = books.get(borrow);
		books.put(borrow, n-1);
		System.out.println("Updated Grade : "+books);
	}
}