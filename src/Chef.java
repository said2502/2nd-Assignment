public class Chef extends Staff {

    private String specialty;

    public Chef(String name, int age, double salary, String specialty) {
        super(name, age, salary);
        setSpecialty(specialty);
    }

    public void setSpecialty(String specialty) {
        if (specialty != null && !specialty.trim().isEmpty()) {
            this.specialty = specialty;
        } else {
            this.specialty = "General";
        }
    }

    public String getSpecialty() {
        return specialty;
    }

    @Override
    public void work() {
        System.out.println("Chef is cooking " + specialty + " food");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Position: Chef, Specialty: " + specialty);
    }
}