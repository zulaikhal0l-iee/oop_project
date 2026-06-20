import java.time.LocalDate;
import java.util.*;

public class Adopter
{
    private String name;
    private String contact;
    private String address;
    private String ic;
    private String commitment;
    
    public Adopter(){}
    
    public Adopter(String nm, String ct, String add, String ic, String com){
        this.name = nm;
        this.contact = ct;
        this.address = add;
        this.ic = ic;
        this.commitment = com;
    }
    
    public String getName(){return this.name;}
    public String getContact(){return this.contact;}
    public String getAddress(){return this.address;}
    public String getIc(){return this.ic;}
    public String getCommitment(){return this.commitment;}
    
    public void setName(String nm){this.name = nm;}
    public void setContact(String ct){this.contact = ct;}
    public void setAddress(String add){this.address = add;}
    public void setIc(String ic){this.ic = ic;}
    public void setCommitment(String com){this.commitment = com;}
    
    public static Adopter collectAdopterInfo() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("\n──────────────────────────────────");
        System.out.println("                                 🧍‍♀ ADOPTER CONTACT DETAILS 🧍‍♂️                                       ");
        System.out.println("──────────────────────────────────");
        System.out.println("Hii Soon To Be Owner!");
        System.out.print("What should we call you? [short name!] : ");
        String nm = sc.nextLine();

        System.out.print("Great! We need your contact number! : ");
        String ct = sc.nextLine();

        System.out.print("Next, your address! : ");
        String add = sc.nextLine();
        
        System.out.print("We need your IC number to check your age : ");
        String ic = sc.nextLine();
        
        System.out.print("Lastly, are you ready for 5+ years of commitment? [ yes OR no ] : ");
        String com = sc.nextLine();
        
        System.out.println("──────────────────────────────────");

        return new Adopter(nm, ct, add, ic, com);
    }
    
    public int calcAge() {
        try {
            // Assume IC format is like "030102-10-1234" (YYMMDD)
            String ic2Digit = this.ic.substring(0, 2);
            int year = Integer.parseInt(ic2Digit);
            
            // Adjust year to full format
            if (year >= 0 && year <= LocalDate.now().getYear() % 100) {
                year += 2000;
            } else {
                year += 1900;
            }
        
            int currentYear = LocalDate.now().getYear();
            return currentYear - year;
        } catch (Exception e) {
            System.out.println("Invalid IC format.");
            return -1;
        }
    }
}