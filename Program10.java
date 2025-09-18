import java.util.*;

public class Program10 {
    public static void main(String[] args) {
        List<Integer> voters = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter voter id or done");
            
        while(true){
			String data = sc.nextLine();
			if (data.equalsIgnoreCase("done")){
                break;
			} 
			voters.add(Integer.parseInt(data));
        }
		
		Set<Integer> votes = new LinkedHashSet<>();
		for(int i : voters){
			votes.add(i);
		}

        System.out.println("Total votes: "+votes.size());

        sc.close();
    }
}
