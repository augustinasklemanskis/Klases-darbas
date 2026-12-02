public class Main {
    public static boolean isLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static int dayOfYear(int day, int month, int year) {
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeap(year)) {
            daysInMonth[1] = 29; // checking if the year is leap year
        }
        int totalDays = 0;
        for (int i = 0; i < month - 1; i++) {
            totalDays += daysInMonth[i];
        }
        return totalDays + day;
    }

    public static void main(String[] args) {
        System.out.println(dayOfYear(25, 12, 2028) - dayOfYear(1, 1, 2028) + " days");
    }
}