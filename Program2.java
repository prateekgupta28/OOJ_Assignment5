import java.util.*;

class Program2{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Queue<String> students = new LinkedList<>();
		System.out.println("Enter students or Done");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			students.add(data);
		}
		
		System.out.print("Deque : ");
		int deque = sc.nextInt();
		for(int i=0;i<deque;i++){
			students.remove();
		}
		
		
		System.out.println("Queue : "+students);
	}
}