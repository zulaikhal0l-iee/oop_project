import java.util.*;
import java.time.LocalDate;

public class Pet
{
    //atributes
    private String petName;
    private String species;
    private int age;
    private double fee;
    private String breed;
    private String gender;
    private LocalDate arrivalDate;

    //normal attribute
    public Pet (String pn , String sp, int a, double f, String b, String g, LocalDate ad) {
        this.petName = pn;
        this.species = sp;
        this.age = a;
        this.fee = f;
        this.breed = b;
        this.gender = g;
        this.arrivalDate = ad;
    }
    
    //accessor
    public String getPetName() { return this.petName; }
    public String getSpecies() { return this.species; }
    public int getAge() { return this.age; }
    public double getFee() { return this.fee; }
    public String getBreed() {return this.breed; }
    public String getGender() {return this.gender; }
    public LocalDate getArrivalDate() { return arrivalDate; }
    
    //mutator
    public void setPetName (String n) { this.petName = n; }
    public void setSpecies (String s) { this.species = s; }
    public void setAge (int a) {this.age = a; }
    public void setFee (double f) {this.fee = f; }
    public void setBreed (String b) { this.breed = b;}
    public void setGender (String g) { this.gender = g;}
    public void setArrivalDate(LocalDate ad) { this.arrivalDate = ad; }
    
    public String toString() {
        return  "Pet Name           : " + this.getPetName() +
                "\nSpecies            : " + this.getSpecies() +
                "\nBreed              : " + this.getBreed() +
                "\nAge                : " + this.getAge() + " months !" +
                "\nFee                : RM" + this.getFee() +
                "\nGender             : " + this.getGender() +
                "\nArrival Date       : " + this.getArrivalDate();
    }
}