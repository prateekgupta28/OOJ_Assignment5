import java.util.*;

class Program28{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Map<String, List<String>> departmentList = new LinkedHashMap<>();
		
		List<String> itEmployee = new ArrayList<>();
		System.out.println("Enter IT employee or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			itEmployee.add(data);
		}
		
		List<String> hrEmployee = new ArrayList<>();
		System.out.println("Enter HR employee or (Done for end)");
		while(true){
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			hrEmployee.add(data);
		}
		
		departmentList.put("IT", itEmployee);
		departmentList.put("HR", hrEmployee);
		
		
		System.out.print("Department Structure :");
			System.out.print(departmentList);
		
	}
}