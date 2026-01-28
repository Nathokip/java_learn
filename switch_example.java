public class switch_example {
    public static void main(String[] args){
        int Status_code = 21;

        switch(Status_code){
            case 2:
                System.out.println("Low status code");
                break;
            
            case 10:
                System.out.println("High status code");
                break;

            default:
                System.out.println("Invalid input");

        }
    }
}
