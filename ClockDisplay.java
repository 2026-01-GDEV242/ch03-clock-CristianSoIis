
/**
 * The ClockDisplay class implements a digital clock display for a
 * American 12 hour clock. The clock shows hours and minutes. The 
 * range of the clock is 12:00 am (midnight) to 11:59 pm (one minute before 
 * midnight).
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero.
 * 
 * @author Cristian Solis
 * @version 2026.02.24
 */
public class ClockDisplay
{
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private String displayString; // simulates the actual display
    private boolean isAM = true;
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        updateDisplay();
        
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     */
    public ClockDisplay(int hour, int minute)
    {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        setTime(hour, minute);
    }

    /**
     * This method should get called once every minute - it makes
     * the clock display go one minute forward. Afterwards checks if hours and minutes is 0.
     * If it is we check if isAM is true or false, if true we change to pm time and if false, we change to am time.
     */
    public void timeTick()
    {   
        minutes.increment();
        if(minutes.getValue() == 0) {  // it just rolled over!
            hours.increment();
        }
        
        if(hours.getValue() == 0 && minutes.getValue() == 0)
        {
            if(isAM)
            {
                isAM = false;
            }
            else
            {
                isAM = true;
            }
        }
        updateDisplay();
    }

    /**
     * Set the time of the display to the specified hour and
     * minute. Uses a if method to make our isAM false if hour is greater then 12
     * along with using remainder 12 on hour to set our time right. Else we just set it normally.
     */
    public void setTime(int hour, int minute)
    {
        if(hour > 12)
        {
            isAM = false;
            hours.setValue(hour % 12);
            minutes.setValue(minute);
            updateDisplay();  
        }
        else
        {
            hours.setValue(hour);
            minutes.setValue(minute);
            updateDisplay(); 
        }
    }

    /**
     * Return the current time of this display in the format HH:MM.
     */
    public String getTime()
    {
        return displayString;
    }
    
    /**
     * Update the internal string that represents the display. We set a int hourTime with hours.
     * Afterwards first check if hourTime is 0 and if so set hourTime to 12. After that we check 
     * isAM true if am and false if pm and use hourTime to set the hour.
     */
    private void updateDisplay()
    {
        int hourTime = hours.getValue();
        
        if(hourTime == 0)
        {
            hourTime = 12;
        }
        
        if(isAM)
        {
          displayString = hourTime + ":" + 
          minutes.getDisplayValue() + " am";
        }
        else
        {
          displayString = hourTime + ":" + 
          minutes.getDisplayValue() + " pm";
        }
    }
}
