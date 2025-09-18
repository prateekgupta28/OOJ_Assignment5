import java.util.*;
import java.util.Map.*;

class Program19{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Map<String, Integer> students = new LinkedHashMap<>();
		System.out.println("Enter students for (Done for end)");
		while(true){
			System.out.print("Enter name : ");
			String name = sc.nextLine();
			if(name.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter marks : ");
			int marks = Integer.parseInt(sc.nextLine());
			students.put(name, marks);
		}
		System.out.print("Grade Report : ");
		Iterator<Entry<String, Integer>> it = students.entrySet().iterator();
		while(it.hasNext()){
			System.out.print(it.next()+", ");
		}
	}
}