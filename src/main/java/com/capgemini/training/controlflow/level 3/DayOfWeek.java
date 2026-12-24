public class DayOfWeek {
    public static void main(String[] args) {
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);
        int adjustment = (14 - month) / 12;
        int y0 = year - adjustment;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * adjustment - 2;
        int dayOfWeek = (day + x + 31 * m0 / 12) % 7;
        System.out.println(dayOfWeek);
    }
}
