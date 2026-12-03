enum Day
{
    MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class EnumValues
{
    public static void main(String[] args)
    {
        System.out.println("Days of the Week:");

        for(Day day : Day.values())
        {
            System.out.println(day);
        }
    }
}
