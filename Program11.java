import java.util.*;

public class Program11 {
    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter student details or done");
            
        while(true){
			System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter marks : ");
            int marks = Integer.parseInt(sc.nextLine());
          
            students.put(name, marks);
        }
		
        System.out.println("Grade Report: "+students);

        sc.close();
    }
}
