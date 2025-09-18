import java.util.*;
import java.util.Map.*;

class Program22{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Queue<String> customers = new LinkedList<>();
		System.out.println("Enter Customers or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			customers.add(data);
		}
		System.out.print("Serve Customer : ");
		int serve = sc.nextInt();
		
		System.out.print("Serve : ");
		for(int i=0;i<serve;i++){
			System.out.print(customers.element()+", ");
			customers.remove();
		}
		
		System.out.print("Queue : "+customers);
	}
}