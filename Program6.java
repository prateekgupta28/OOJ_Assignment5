import java.util.*;

class Program6{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Set<Integer> students = new HashSet<>();
		System.out.println("Enter rollno or done : ");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			students.add(Integer.parseInt(data));
		}
	
		System.out.println("Unique Roll Numbers : "+students);
	}
}