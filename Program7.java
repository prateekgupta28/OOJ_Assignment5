import java.util.*;

public class Program7 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter student or done");
        while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
            if (data.equalsIgnoreCase("done")) {
                break;
            }
			students.add(data);
        } 
		Collections.sort(students);

        System.out.println("Students: "+students);

        sc.close();
    }
}
