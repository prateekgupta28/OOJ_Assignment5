import java.util.*;
import java.util.Map.*;


class Program13{
	public static void main(String args[]){
		Map<String, Integer> students = new LinkedHashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student details (or type 'done' to finish): ");
		while(true){
			System.out.print("Enter data : ");
			String name = sc.nextLine();
			
			if(name.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter Marks : ");
			int marks = Integer.parseInt(sc.nextLine());
			
			students.put(name,marks);
		}
		
		System.out.println("Registration order : "+students);
	}
}