import java.util.*;

class Program4{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<String> list = new ArrayList<>();
		System.out.println("Enter items or done");
		while(true){
			System.out.print("Enter item : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			list.add(data);
		}
		System.out.print("Purchase : ");
		list.remove(sc.nextLine());
		
		System.out.println("Items to buy : "+list);
	}
}