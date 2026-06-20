import java.util.*;
import java.time.LocalDate;

public class Adoption
{
    //attribute
    private Adopter adopter;
    private Pet pet;
    private LocalDate adoptDate;
    private Payment payment;
    
    //normal constructor
    public Adoption (Adopter adopter, Pet pet, LocalDate adoptDate, Payment payment) {
        this.adopter = adopter;
        this.pet = pet;
        this.adoptDate = adoptDate;
        this.payment = payment;
    }
    
    //accessor
    public Adopter getAdopter() { return this.adopter;}
    public Pet getPet() { return this.pet; }
    public LocalDate getAdoptDate() { return this.adoptDate; }
    public Payment getPayment() { return this.payment; }
    
    //mutator
    public void setAdopter(Adopter adopter){ this.adopter = adopter; }
    public void setPet(Pet pet) { this.pet = pet; }
    public void setAdoptDate(LocalDate ad) {this.adoptDate = adoptDate;}
    public void setPayment(Payment pet) {this.payment = payment;}
}