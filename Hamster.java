import java.time.LocalDate;

public class Hamster extends Pet {
    private String favSnack;
    private String cageSize;

    public Hamster(String pn , String sp, int a, double f, String b, String g, LocalDate ad,
                   String fs, String cs) {
        super(pn, sp, a, f, b, g, ad);
        this.favSnack = fs;
        this.cageSize = cs;
    }

    public void setFavSnack(String fs) { this.favSnack = fs; }
    public void setCageSize(String cs) { this.cageSize = cs; }
    
    public String getFavSnack() { return this.favSnack; }
    public String getCageSize() { return this.cageSize; }
    
    // Override method toString
    public String toString() {
        return super.toString() +
               "\nFavourite Snack    : " + this.getFavSnack() +
               "\nCage Size          : " + this.getCageSize();
    }
}