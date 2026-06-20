import java.time.LocalDate;

public class Fish extends Pet {
    private String tankSize;
    private String feedTime;

    public Fish(String pn , String sp, int a, double f, String b, String g, LocalDate ad,
                String ts, String ft) {
        super(pn, sp, a, f, b, g, ad);
        this.tankSize = ts;
        this.feedTime = ft;
    }

    public void setTankSize(String ts) { this.tankSize = ts; }
    public void setFeedTime(String ft) { this.feedTime = ft;}
    
    public String getTankSize() { return this.tankSize; }
    public String getFeedTime() { return this.feedTime; }
    
    // Override method toString
    public String toString() {
        return super.toString() +
               "\nTank Size          : " + this.getTankSize() +
               "\nFeed Time          : " + this.getFeedTime();
    }
}