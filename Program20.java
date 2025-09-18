import java.util.*;
import java.util.Map.*;

class Program20{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<Integer> students = new ArrayList<>();
		System.out.println("Enter RollNo or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			int rollNo = Integer.parseInt(data);
			students.add(rollNo);
		}
		
		List<Integer> evenRollNo = new ArrayList<>();
		System.out.print("Grade Report : ");
		for(Integer i : students){
			if(i%2==0){
				evenRollNo.add(i);
			}
		}
		System.out.print("Even Roll Numbers : "+evenRollNo);
	}
}