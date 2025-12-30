package dao;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class SaturdaySundayDAO {
    public static int countWeekends(LocalDate fromDate, LocalDate toDate) {
        int weekendCount = 0;

        for (LocalDate date = fromDate; !date.isAfter(toDate); date = date.plusDays(1)) {
            DayOfWeek day = date.getDayOfWeek();
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                weekendCount++;
            }
        }

        return weekendCount;
    }

    public static void main(String[] args) {
        String dtFromStr = "2025-10-01";
        String dtToStr = "2025-10-31";

        LocalDate fromDate = LocalDate.parse(dtFromStr);
        LocalDate toDate = LocalDate.parse(dtToStr);

        int weekends = countWeekends(fromDate, toDate);
        System.out.println("Total Saturdays and Sundays: " + weekends);
    }
}