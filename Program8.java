import java.util.*;

public class Program8 {
    public static void main(String[] args) {
        Set<String> courses = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter cousreid or done");
            
        while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if (data.equalsIgnoreCase("done")){
                break;
			}
			courses.add(data);
            
        } 

        System.out.println("Registered Courses: "+courses);

        sc.close();
    }
}
