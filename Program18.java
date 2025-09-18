import java.util.*;

class Program18{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<String> morningBatch = new ArrayList<>();
		System.out.println("Enter students for Morning Batch (Done for end)");
		while(true){
			System.out.print("Enter name : ");
			String name = sc.nextLine();
			if(name.equalsIgnoreCase("done")){
				break;
			}
			morningBatch.add(name);
		}
		
		List<String> eveningBatch = new ArrayList<>();
		System.out.println("Enter students for Evening Batch (Done for end)");
		while(true){
			System.out.print("Enter name : ");
			String name = sc.nextLine();
			if(name.equalsIgnoreCase("done")){
				break;
			}
			eveningBatch.add(name);
		}
		
		Set<String> combinedBatch = new LinkedHashSet<>();
		combinedBatch.addAll(morningBatch);
		combinedBatch.addAll(eveningBatch);
		
		System.out.println("Combined Batches : "+combinedBatch);
	}
}