enum Day
{
    MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class EnumValueOf
{
    public static void main(String[] args)
    {
        Day day1 = Day.valueOf("MONDAY");
        Day day2 = Day.valueOf("FRIDAY");

        System.out.println("Day 1: " + day1);
        System.out.println("Day 2: " + day2);
    }
}
