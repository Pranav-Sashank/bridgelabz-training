public class PenDistribution {
    public static void main(String[] args) {
        int pens = 14, students = 3;
        int pensPerStudent = pens / students;
        int remaining = pens % students;
        System.out.printf("The pens per student are %s and the remaining pens are %s%n",
                pensPerStudent, remaining);
    }
}
