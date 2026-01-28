public class arrays {
    public static void main (String[] args){
        int [] marks = new int [5];

        marks = new int[] {80,79,78,77,76};

        for (int i = 0 ;i < marks.length ;i++){
            System.out.println("marks:" +marks[i]);
        }

        int [] [] grades = {
            {78, 56, 79, 90, 95},
            {67, 45, 56, 46, 89},
        };

        for (int i= 0; i < grades[i].length ;i++){
            for (int j = 0; j < grades.length;j++){
                System.out.println("grade:" +grades[i][j]);
            }
        }


    }
}
