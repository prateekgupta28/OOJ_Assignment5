import java.util.*;

class Program1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<String> students = new ArrayList<>();
		
		System.out.println("Enter students or Done");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			students.add(data);
		}
		System.out.print("Remove Student : ");
		students.remove(sc.nextLine());
		System.out.println("Students : "+students);
	}
}