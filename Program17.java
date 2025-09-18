import java.util.*;
import java.util.Map.*;

class Program17{
	public static void main(String args[]){
		List<String> grades = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Grades (or type 'done' to finish): ");
		while(true){	
			System.out.print("Enter grade : ");
			String grade = sc.nextLine();
			if(grade.equalsIgnoreCase("done")){
				break;
			}
			
			
			grades.add(grade);
		}
		
		Set<String> gradeCount = new HashSet<>(grades);
		System.out.print("Grade Distribution : ");
		for(String c : gradeCount){
			System.out.print(c+"="+Collections.frequency(grades,c)+", ");
		} 
		
	}
}