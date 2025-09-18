import java.util.*;

public class Program9 {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter cousreid or done");
            
        while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if (data.equalsIgnoreCase("done")){
                break;
            } 
				students.add(data);
        } 
		
		Set<String> uniqueStudents = new LinkedHashSet<>();
		for(String s : students){
			uniqueStudents.add(s);
		}

        System.out.println("Total unique attendees: "+uniqueStudents.size());

        sc.close();
    }
}
