package LogFormatterStrategy;

import UserAndHouseholdMange.Household;

public interface RunningLogFormatter {
    public String format(Household household);
    public RunningLogFormatter copy();
}
