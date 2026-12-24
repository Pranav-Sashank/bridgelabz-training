public class AverageMarks {
    public static void main(String[] args) {
        int maths = 94, physics = 95, chemistry = 96;
        int subjectCount = 3;
        double average = (double) (maths + physics + chemistry) / subjectCount;
        System.out.printf("Sam's average mark in PCM is %s%n",
                average);
    }
}
