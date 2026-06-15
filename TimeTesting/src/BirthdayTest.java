import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.*;
import java.time.temporal.*;
import java.util.InputMismatchException;
import java.util.Scanner;
 
public class BirthdayTest {
    public static LocalDate date = LocalDate.now();
 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("The current date: " + date + "\nLets calculate your age in days!");
        while (true) {
	        try {
	            System.out.println("What year were you born?");
	            int year = readInt(scan);
	 
	            System.out.println("What month were you born? (1-12)");
	            int month = readInt(scan);
	            if (month < 1 || month > 12) {
	                throw new IllegalArgumentException("Month must be between 1 and 12.");
	            }
	 
	            System.out.println("What day were you born?");
	            int day = readInt(scan);
	            
	            Month monthEnum = Month.of(month);
	            int maxMonthDays = monthEnum.length(Year.isLeap(year));
	            
	            if (day < 1 || day > maxMonthDays) {
	                throw new IllegalArgumentException("Day must be between 1 and " + maxMonthDays + " for " + monthEnum + " in the year " + year + "!");
	            }
	 
	            LocalDate birthdayDate = LocalDate.of(year, month, day); // throws DateTimeException if invalid
	 
	            if (birthdayDate.isAfter(date)) {
	                throw new IllegalArgumentException("Birthday cannot be in the future.");
	            }
	 
	            long daysSinceBirth = ChronoUnit.DAYS.between(birthdayDate, date);
	            System.out.println("\nIt's been " + daysSinceBirth + " days since you were born!\n");
	            
	            int nextYear = date.getYear();
	            if (LocalDate.of(nextYear, month, 1).withDayOfMonth(
	                    Math.min(day, Month.of(month).length(Year.isLeap(nextYear)))).isBefore(date.plusDays(1))) {
	                nextYear++;
	            }
	            
	            int nextDay = Math.min(day, Month.of(month).length(Year.isLeap(nextYear)));
	            LocalDate nextBirthday = LocalDate.of(nextYear, month, nextDay);
	            
	            long daysUntilBirthday = ChronoUnit.DAYS.between(date, nextBirthday);
	            
	            DateTimeFormatter outputFormatted = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
	            System.out.println("Your next birthday is on " + nextBirthday.format(outputFormatted) + "-> " + daysUntilBirthday + " days away!\n");
	            break;
	 
	        } catch (InputMismatchException e) {
	            System.out.println("Error: Please enter a valid whole number for Year/Month/Day");
	        } catch (java.time.DateTimeException e) {
	            System.out.println("Error: Invalid date — " + e.getMessage());
	        } catch (IllegalArgumentException e) {
	            System.out.println("Error: " + e.getMessage());
	        } finally {
	            scan.close();
	        }
        }
    }
 
   
    private static int readInt(Scanner scan) {
        return scan.nextInt();
    }
}