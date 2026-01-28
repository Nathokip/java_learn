import java.util.Scanner;
public class user_input {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.println("What is your name?: ");
        String name = input.nextLine();

        System.out.println("Enter age: ");
        int age = input.nextInt();

        System.out.println("Enter grade: ");
        char grade = input.next().charAt(0);

        System.out.println("Enter Average grade: ");
        double avg_grade = input.nextDouble();


        System.out.println("Hello " + name +" you are "+age+" years old,you scored an " +grade+ ", with and average mark  of: "+avg_grade+" ");



    }
}
