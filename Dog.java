import java.time.LocalDate;

public class Dog extends Pet {
    private String vocalType;
    private String size;

    public Dog(String pn , String sp, int a, double f, String b, String g, 
               LocalDate ad, String vt, String s) {
        super(pn, sp, a, f, b, g, ad);
        this.vocalType = vt;
        this.size = s;

    }
    
    
    public void setVocalType(String vt) { this.vocalType = vt; }
    public void setSize(String s) { this.size = s; }
    
    public String getVocalType() { return this.vocalType; }
    public String getSize() { return this.size; }

    // Override method toString
    public String toString() {
        return super.toString() +
               "\nVocal Type         : " + this.getVocalType() +
               "\nSize               : " + this.getSize();
    }
}