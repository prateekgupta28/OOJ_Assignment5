import java.util.*;
import java.util.Map.*;

class Program16{
	public static void main(String args[]){
		Map<String, Integer> students = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Students details (or type 'done' to finish): ");
		while(true){
			System.out.print("Enter Name : ");
			String name = sc.nextLine();
			
			if(name.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter marks : ");
			int marks = Integer.parseInt(sc.nextLine());
			
			students.put(name,marks);
		}
		
		Iterator<Entry<String, Integer>> it = students.entrySet().iterator();
		while(it.hasNext()){
			Entry<String, Integer> e = it.next();
			if(e.getValue()<60){
				it.remove();
			}
		}
		
		System.out.println("Updated Grade : "+students);
	}
}