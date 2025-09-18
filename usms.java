// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Student implements Comparable<Student>{
    String name,dept;
    int rollno;
    double marks;
    
    Student( int rollno, String name,String dept,double marks){
        this.name = name;
        this.marks = marks;
        this.rollno = rollno;
        this.dept = dept;
    }
    public String getName(){
        return name;
    }
    
    public double getMarks(){
        return marks;
    }
    
    public int getRollNo(){
        return rollno;
    }
    
    @Override
    public String toString(){
        return "[ RollNo : "+rollno+", Name : "+name+", Dept : "+dept+", Marks : "+marks+" ] ";
    }
    
    @Override
    public int compareTo(Student o){
        return Double.compare(o.marks,this.marks);
    }
}

class NameComparator implements Comparator<Student>{
    public int compare(Student s1, Student s2){
        return s1.getName().compareTo(s2.getName());
    }
}

class usms {

    public static void main(String[] args) {
       
      List<Student> students = new ArrayList<>();
     
      students.add(new Student(101, "Amit", "CS", 8.5));
      students.add(new Student(102, "Priya", "Math", 9.2));
      students.add(new Student(103, "Rohan", "CS", 7.8));
      students.add(new Student(104, "Sneha", "Physics", 4.5));
      
      System.out.print("Registration : ");
      Iterator<Student> it = students.iterator();
      while(it.hasNext()){
         System.out.print(it.next().getName());
         if(it.hasNext()){
             System.out.print(", ");
         }
      }
      
      System.out.print("\nMerit  : ");
      List<Student> meritList = new ArrayList<>(students);
      Collections.sort(meritList);
      Iterator<Student> it1 = meritList.iterator();
      while(it1.hasNext()){
          Student s = it1.next();
         System.out.print(s.getName()+"("+s.getMarks()+")");
         if(it1.hasNext()){
             System.out.print(", ");
         }
      }
      
      System.out.print("\nName  : ");
      List<Student> nameList = new ArrayList<>(students);
      Collections.sort(nameList, new NameComparator());
      int count=0;
      for(Student s : nameList){
          System.out.print(s.getName());
          if(count++<nameList.size()-1){
              System.out.print(", ");
          }
      }
      
      System.out.print("\nUniquName  : ");
      Set<String> uniqueName = new HashSet<>();
      for(Student s : nameList){
          uniqueName.add(s.getName());
      }
      System.out.print(uniqueName);
      
      System.out.print("\nRollNo  : ");
      Set<Integer> rollNo = new TreeSet<>();
      for(Student s : students){
          rollNo.add(s.getRollNo());
      }
      System.out.print(rollNo);
      
      System.out.print("\nGPA  : ");
      List<Student> gpaList = new LinkedList<>(students);
      for(Student s : students){
          if(s.getMarks()<5.0){
              gpaList.remove(s);
              continue;
          }
          System.out.print(s.getName()+"("+s.getMarks()+")");
      }
      
      System.out.print("\nStudentStack  : ");
      Stack<Student> studentStack = new Stack<>();
      studentStack.addAll(students);
      System.out.print(studentStack.peek());
      
      
      
    }
}