
// A school wants to calculate the total marks obtained by each class.

public class CalculateTotal3D {
    public static void main(String[] args) {
        int[][][] marks = {
            {
                {70, 80},
                {60, 90}
            },
            {
                {85, 95},
                {75, 88}
            }
        };

        for(int i=0; i<marks.length; i++) {
            int sum = 0;
            System.out.println("\nClass " + (i+1) + ": ");

            for(int j=0; j<marks[i].length; j++){
                System.out.println("Number of Subjects: " + marks[i][j].length);
                System.out.print("Student " + (j+1) + ": ");

                for(int k=0; k<marks[i][j].length; k++) {
                    sum += marks[i][j][k];

                }
                System.out.println(sum);
            }
        }
    }
}
