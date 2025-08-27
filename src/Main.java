import java.util.*;
class Student{
    int id;
    String name;
    Map<String,Integer> marks;

    public Student(int id, String name, Map<String, Integer> marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}
public class Main {
    static List<Student> l = new ArrayList<>();

    public static void viewStudent(){
        for(Student s : l){
            System.out.println(s.toString());
        }
    }

    public static void addStudent(Scanner sc){
        Map<String,Integer> marks = new HashMap<>();
        System.out.println("ENTER STUDENT ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("ENTER NAME:");
        String name = sc.nextLine();
        System.out.println("ENTER MARKS");
        System.out.println("ENTER CS MARK:");
        marks.put("CS",sc.nextInt());
        System.out.println("ENTER MATHS MARK:");
        marks.put("Maths",sc.nextInt());
        System.out.println("ENTER ENGLISH MARK:");
        marks.put("ENGLISH",sc.nextInt());
        l.add(new Student(id,name,marks));

        System.out.println("STUDENT DETAILS ADDED SUCCESSFULLY.");
    }

    public static void deleteStudent(Scanner sc){
        System.out.println("ENTER ID TO DELETE:");
        int id = sc.nextInt();

        Iterator<Student> itr = l.iterator();
        while (itr.hasNext()){
            Student s = itr.next();
            if(s.id == id){
                itr.remove();
                System.out.println("DELETED SUCCESSFULLY.");
                return;
            }
        }

    }

    public static void searchStudent(Scanner sc){
        System.out.println("ENTER ID TO SEARCH:");
        int id = sc.nextInt();
        Iterator<Student> itr = l.iterator();
        while (itr.hasNext()){
            Student s = itr.next();
            if(s.id == id){
                System.out.println("STUDENT FOUND");
                System.out.println(s.toString());
                return;
            }
        }
    }

    public static void calculateAverage(Scanner sc){
        System.out.println("ENTER STUDENT ID TO CALCULATE AVERAGE");
        int id = sc.nextInt();
        Iterator<Student> itr = l.iterator();
        int totalMarks = 0;
        while(itr.hasNext()){
            Student s = itr.next();
            if(s.id == id){
                for(String subject : s.marks.keySet()){
                    totalMarks+=s.marks.get(subject);
                }
                System.out.println("AVERAGE MARKS OF THE STUDENT ID "+id+":");
                System.out.println(totalMarks/3);
                return;
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("=========== STUDENT MANAGEMENT SYSTEM ===========");
            System.out.println("1. VIEW ALL STUDENTS");
            System.out.println("2. ADD STUDENT");
            System.out.println("3. DELETE STUDENT");
            System.out.println("4. SEARCH STUDENT");
            System.out.println("5. CALCULATE AVERAGE");
            System.out.println("6. EXIT");

            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    viewStudent();
                    break;
                case 2:
                    addStudent(sc);
                    break;
                case 3:
                    deleteStudent(sc);
                    break;
                case 4:
                    searchStudent(sc);
                    break;
                case 5:
                    calculateAverage(sc);
                    break;
                case 6:
                    System.out.println("EXIT SUCCESSFUL");
                    return;
                default:
                    System.out.println("INVALID CHOICE");
                    break;
            }
        }
    }
}