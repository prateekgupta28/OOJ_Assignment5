import java.util.*;

class Student{
	private String name,grade;
	
	public Student(String name, String grade){
		this.name = name;
		this.grade = grade;
	}
	
	@Override
	public String toString(){
		return name+":"+grade;
	}
}

class Program29{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		ArrayList<Student> students = new ArrayList<>();
		System.out.println("Enter students or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter Grade : ");
			String grade = sc.nextLine();
			students.add(new Student(data,grade));
		}
			
			for(Student s : students){
				System.out.print(s+" ");
			}
	}
}