public class expenses {
    public int expense;
    public String description;
    public expenses(int tempCost, String tempDesc) {
        this.expense = tempCost;
        this.description = tempDesc;
    }
    public int getExpense() {
        return expense;
    }
    public String getDesc() {
        return description;
    }
    public void changeExpense(int tempExpense) {
        this.expense = tempExpense;
    }
    public void changeDesc(String desc) {
        this.description = desc;
    }
    @Override
    public String toString() {
        return description + " $" + expense;
    }
}
