import java.util.*;

class Employee implements Comparable<Employee>{
	double salary;
	String name;
	
	Employee(String name, double salary){
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public int compareTo(Employee e){
		return (int)salary - (int)e.salary;
	}
	
	@Override
	public String toString(){
		return name+":"+(int)salary;
	}
}

class Program27{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		TreeSet<Employee> employees = new TreeSet<>();
		System.out.println("Enter Commands or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			System.out.print("Enter salary : ");
			double salary = Double.parseDouble(sc.nextLine());
			employees.add(new Employee(data, salary));
		}
		
		System.out.print("Employee List :");
		for(Employee e : employees){
			System.out.print(e+" ");
		}
	}
}