import java.util.*;
import java.util.Map.*;

class Program24{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Queue<String> jobs = new LinkedList<>();
		System.out.println("Enter Jobs or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			jobs.add(data);
		}
		System.out.print("Process : ");
		int process = sc.nextInt();
		
		System.out.print("Printing : ");
		for(int i=0;i<process;i++){
			System.out.print(jobs.element()+", ");
			jobs.remove();
		}
		
		System.out.print("Queue : "+jobs);
	}
}