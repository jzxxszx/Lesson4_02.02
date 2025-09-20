import java.util.ArrayList;
import java.util.HashMap;

public class Task2 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Integer>> stateHolidays = new HashMap<>();
        ArrayList<Integer> dateHolidays = new ArrayList<>();
        dateHolidays.add(1);
        dateHolidays.add(7);
        stateHolidays.put("Январь", dateHolidays);
        dateHolidays = new ArrayList<>();
        dateHolidays.add(23);
        stateHolidays.put("Февраль", dateHolidays);
        dateHolidays = new ArrayList<>();
        dateHolidays.add(8);
        stateHolidays.put("Март", dateHolidays);
        dateHolidays = new ArrayList<>();
        dateHolidays.add(1);
        dateHolidays.add(9);
        stateHolidays.put("Май", dateHolidays);
        dateHolidays = new ArrayList<>();
        dateHolidays.add(12);
        stateHolidays.put("Июнь", dateHolidays);
        dateHolidays = new ArrayList<>();
        dateHolidays.add(4);
        stateHolidays.put("Ноябрь", dateHolidays);

        System.out.println(stateHolidays);
    }
}