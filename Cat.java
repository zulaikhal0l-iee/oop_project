import java.time.LocalDate;

public class Cat extends Pet {
    private String vaccineStatus;
    private boolean litterTrained;

    public Cat(String pn , String sp, int a, double f, String b, String g, LocalDate ad,
               String vs, boolean lt) {
        super(pn, sp, a, f, b, g, ad);
        this.vaccineStatus = vs;
        this.litterTrained = lt;
    }

    public void setVaccineStatus(String vs) { this.vaccineStatus = vs; }
    public void setLitterTrained(boolean lt) { this.litterTrained = lt; }
    
    public String getVaccineStatus() { return this.vaccineStatus; }
    public boolean getLitterTrained() { return this.litterTrained; }
    
    // Override method toString
    public String toString() {
        return super.toString() +
               "\nVaccine Status     : " + this.getVaccineStatus() +
               "\nLitter Trained     : " + (this.getLitterTrained() ? "Yes!" : "Nope!");
    }
}
