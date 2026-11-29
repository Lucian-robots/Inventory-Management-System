public class studyApp {
    public int daysLeft;
    public String desc;
    public double time;

    
    public studyApp(int tempDays, String tempDesc, double tempTime) {
        this.desc = tempDesc;
        this.daysLeft = tempDays;
        this.time = tempTime;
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
        return "You have " + daysLeft + " to do " + desc;
    }
}
