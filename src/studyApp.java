public class studyApp {
    public int daysLeft;
    public String desc;
    public double time;
    public double timePerDay;
    public String day;

    
    public studyApp(int tempDays, String tempDesc, double tempTime) {
        this.desc = tempDesc;
        this.daysLeft = tempDays;
        this.time = tempTime;
    }
    public studyApp(String tempDay, double amountTime) {
        this.day = tempDay;
        this.timePerDay = amountTime;

    }
    public int getDays() {
        return daysLeft;
    }
    public String getDesc() {
        return desc;
    }
    public double getTime() {
        return time;
    }
    
    
    @Override
    public String toString() {
        if (timePerDay > 0) {
            return "You have to do " + timePerDay + " hours on " + day + " working on " + desc;
        }
        else {
            return "You have " + daysLeft + " and it will take " + time + " hours to do";
        }
    }
}
