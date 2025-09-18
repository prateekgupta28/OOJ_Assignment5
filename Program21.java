import java.util.*;
import java.util.Map.*;

class Program21{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Stack<String> actions = new Stack<>();
		System.out.println("Enter Action or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			actions.push(data);
		}
		
		actions.pop();
		System.out.print("Current Actions : "+actions);
	}
}