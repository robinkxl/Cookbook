package cookbook.model;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;

public class Date {

  private int dayOfMonth;
  private int month;
  private int year;

  public Date(int dayOfMonth, int month, int year) {
    this.dayOfMonth = dayOfMonth;
    this.month = month;
    this.year = year;
  }

  public int getDayOfMonth() {
    return dayOfMonth;
  }

  public int getMonth() {
    return month;
  }

  public int getYear() {
    return year;
  }

  public int getWeekNumber() {
    return LocalDate.of(year, month, dayOfMonth).get(WeekFields.of(Locale.GERMANY).weekOfYear());
  }

  public String getDayOfWeek() {
    LocalDatedate 
  }

  public String toString() {
    return String.format("%d-%d-%d", year, month, dayOfMonth);
  }
}
