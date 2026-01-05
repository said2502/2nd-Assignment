public class Manager extends Staff {

    private int teamSize;

    public Manager(String name, int age, double salary, int teamSize) {
        super(name, age, salary);
        setTeamSize(teamSize);
    }

    public void setTeamSize(int teamSize) {
        if (teamSize > 0) {
            this.teamSize = teamSize;
        } else {
            this.teamSize = 1;
        }
    }

    public int getTeamSize() {
        return teamSize;
    }

    @Override
    public void work() {
        System.out.println("Manager is managing " + teamSize + " employees");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Position: Manager, Team Size: " + teamSize);
    }
}