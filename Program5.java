import java.util.*;

class Program5{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		List<String> list = new LinkedList<>();
		System.out.println("Enter course or done : ");
		while(true){	
			System.out.print("Enter data : ");
			String data = sc.nextLine();
			if(data.equalsIgnoreCase("done")){
				break;
			}
			if(list.size()<5){
				list.add(data);
			} else {
				list.remove(0);
				list.add(sc.nextLine());
			}
		}
		System.out.println("Recent searches : "+list);
	}
}