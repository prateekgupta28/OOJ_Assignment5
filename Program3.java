import java.util.*;

class Program3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<String> list = new ArrayList<>();
		System.out.println("Enter task or done");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			list.add(data);
		}
		
		System.out.print("Complete task : ");
		String completeTask = sc.nextLine();
		list.remove(completeTask);
		
		System.out.println("Remaining tasks : "+list);
	}
}