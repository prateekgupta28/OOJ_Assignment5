import java.util.*;

class Program12{
	public static void main(String args[]){
		Map<String, Integer> students = new TreeMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student details (or type 'done' to finish): ");
		while(true){
			System.out.print("Enter Name : ");
			String name = sc.nextLine();
			
			if(name.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter Marks : ");
			int marks = Integer.parseInt(sc.nextLine());
			
			students.put(name,marks);
		}
		System.out.println(students);
	}
}