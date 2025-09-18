import java.util.*;
import java.util.Map.*;

class Program23{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Deque<String> pages = new ArrayDeque<>();
		System.out.println("Enter Pages or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			pages.add(data);
		}
		System.out.print("Action back : ");
		int serve = sc.nextInt();
		
		for(int i=0;i<serve;i++){
			pages.pollLast();
		}
		
		System.out.print("Current history : "+pages);
	}
}