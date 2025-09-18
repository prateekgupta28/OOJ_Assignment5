import java.util.*;
import java.util.Map.*;

class Program25{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		LinkedList<String> commands = new LinkedList<>();
		System.out.println("Enter Commands or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			commands.add(data);
		}
		int size = commands.size();
		
		while(size>3){
			commands.remove();
			size--;
		}
		
		System.out.print("Recent Commands : "+commands);
	}
}