import java.time.LocalDate;
import java.util.*;
import java.io.*;

public class AdoptionCentre {
    // Attributes
    private List<Pet> availPets = new ArrayList<>();
    private List<Adoption> adoptions = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        AdoptionCentre center = new AdoptionCentre();
        center.run();
    }
    
    public void run() {
        Scanner sc = new Scanner(System.in);

        // Calling method loadPetsFromFile() to load pets from pets.txt
        loadPetsFromFile();
        
        // STEP 1 : Greetings !
        System.out.println("\n⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃");
        System.out.println("              🐾     Welcome To The     🐾               ");
        System.out.println("              🐾   Pet Adoption Centre  🐾               ");
        System.out.println("⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃⁃");
        
        // STEP 2 : Collect adopter's details
        Adopter adopter = Adopter.collectAdopterInfo();
        
        // STEP 3 : Checking Eligibility
        if (!verifyAdopter(adopter)) {
            System.out.println("Nooo...Sorry, you are not eligible to adopt a pet.");
            return; // end the program then restart for the next adopter
        }
        
        // STEP 4 : Display pet availability
        List<Pet> petsToShow = filterPetsMenu();
        if (petsToShow.isEmpty()) return;

        Pet chosenPet = selectPetToAdopt(petsToShow);
        if (chosenPet == null) return;

        // STEP 5 : Proceed payment with available method
        String method = Payment.choosePaymentMethod();
        Payment payment = new Payment(chosenPet.getFee(), method);
        
        Adoption adoption = adoptPet(chosenPet, adopter, payment);
        updatePetFile(availPets);
        saveAndPrintAdoption(adoption);
    }
        
    public List<Pet> filterPetsMenu() {
        List<Pet> petsToShow = new ArrayList<>(availPets);
        System.out.print("\nDo you want to filter pets by species? [yes OR no]: ");
        String filter = sc.nextLine();

        if (filter.equalsIgnoreCase("yes")) {
            while (true) {
                System.out.println("\n──────────────────────────────────");
                System.out.println("                 🐾 AVAILABLE SPECIES 🐾                 ");
                System.out.println("──────────────────────────────────");
                System.out.println("                        [ Cat ]                          ");
                System.out.println("                        [ Dog ]                          ");
                System.out.println("                        [ Fish]                          ");
                System.out.println("                      [ Hamster ]                        ");
                System.out.println("──────────────────────────────────");
                System.out.println("\nSo, which one? :");
                String sp = sc.nextLine();
                petsToShow = filterSpecies(sp);

                if (!petsToShow.isEmpty()) break;

                System.out.println("\nSorry! No pets found... Try again?");
                System.out.print("\nType 'no' to exit or press Enter to retry: ");
                
                if (sc.nextLine().equalsIgnoreCase("no")) {return new ArrayList<>();}
            }
        }

        System.out.println("\n──────────────────────────────────");
        System.out.println("                  🐾 AVAILABLE PETS 🐾                  ");
        System.out.println("──────────────────────────────────");
        for (int i = 0; i < petsToShow.size(); i++) {
            System.out.println("\n──────────────🐾 " + "[" + (i + 1) + "]" +" 🐾───────────────");
            System.out.println(petsToShow.get(i));
            System.out.println("──────────────────────────────────");
        }
        
        return petsToShow;
    }

    public Pet selectPetToAdopt(List<Pet> petsToShow) {
        while (true) {
            System.out.print("\nEnter the number of the pet you want to adopt: ");
            if (sc.hasNextInt()) {
                int choice = sc.nextInt();
                sc.nextLine();
                if (choice >= 1 && choice <= petsToShow.size()) {
                    return petsToShow.get(choice - 1);
                }
                System.out.println("Oopp! Please choose a valid number.");
            } else {
                System.out.println("Oops! Invalid input.");
                sc.nextLine();
            }
        }
    }
        
    // ----------------- ADOPTION PROCESS -----------------
    public Adoption adoptPet(Pet pet, Adopter adopter, Payment payment) {
        Adoption adoption = new Adoption(adopter, pet, LocalDate.now(), payment);
        adoptions.add(adoption);
        availPets.remove(pet);
        return adoption;
    }
    
    public boolean verifyAdopter(Adopter adopter) {
        System.out.print("\nOh wait! We're checking " + adopter.getName() + "'s qualifications!\n\n");
        for (int i = 0; i < 6; i++) {
            try {
                Thread.sleep(1000); 
                System.out.print(" 🐾 ");
            } catch (InterruptedException e) {
                System.out.println("Nooo! Loading interrupted!");
            }
        }
        
        System.out.println(); // Newline after loading animation
    
        // Validation    
        if (adopter.calcAge() < 18) {
            System.out.println("\nOh no! Sorry " + adopter.getName() + ", you must be at least 18 years old to adopt a pet!");
            return false;
        }
    
        if (!adopter.getCommitment().equalsIgnoreCase("yes")) {
            System.out.println("\nOops! Adoption requires long-term commitment...");
            return false;
        }
    
        System.out.println("\nAwesome! You are qualified to adopt!");
        return true;
    }
    
    // Return adoption history
    public List<Adoption> getAdoptions() {
        return adoptions;
    }
    
    // Filter by species
    public List<Pet> filterSpecies(String sp) {
        List<Pet> filtered = new ArrayList<>();
        for (int i = 0; i < availPets.size(); i++) {
            if (availPets.get(i).getSpecies().equalsIgnoreCase(sp)) {
                filtered.add(availPets.get(i));
            }
        }
        return filtered;
    }   
    
    // Remove pet manually
    public void removePet(Pet pet) {
        availPets.remove(pet);
    }
    
    // Add pets manually
    public void addPet(Pet pet) {
        availPets.add(pet);
    }
    
    // Generate and save receipt
    public void saveAndPrintAdoption(Adoption adoption) {
        try {
            PrintWriter out = new PrintWriter(new FileWriter("adoptions.txt", true));
            out.println("════════════════════════════════════════════════════");
            out.println("                🐾 SUCCESSFULLY ADOPTED 🐾                ");
            out.println("════════════════════════════════════════════════════");
            out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
            out.println("                  ADOPTER'S INFORMATION                   ");
            out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
            out.println("Adopter Name       : " + adoption.getAdopter().getName());
            out.println("Contact            : " + adoption.getAdopter().getContact());
            out.println("Address            : " + adoption.getAdopter().getAddress());
            out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
            out.println("                   PET DETAILS & PAYMENT                  ");
            out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
            out.println("Pet Name           : " + adoption.getPet().getPetName());
            out.println("Species            : " + adoption.getPet().getSpecies());
            out.println("Breed              : " + adoption.getPet().getBreed());
            out.println("Fee Paid           : RM" + adoption.getPayment().getAmount());
            out.println("Payment Method     : " + adoption.getPayment().getPaymentMethod());
            out.println("Adoption Date      : " + adoption.getAdoptDate());
            out.println("════════════════════════════════════════════════════\n");
            out.close();
        } catch (IOException e) {
            System.out.println(" Oopsie! Error saving adoption: " + e.getMessage());
        }

        System.out.println("\n════════════════════════════════════════════════════");
        System.out.println("                🧾 YOUR ADOPTION RECEIPT 🧾               ");
        System.out.println("════════════════════════════════════════════════════");
        System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
        System.out.println("                     YOUR INFORMATION                     ");
        System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
        System.out.println("Adopter Name        : " + adoption.getAdopter().getName());
        System.out.println("Contact             : " + adoption.getAdopter().getContact());
        System.out.println("Address             : " + adoption.getAdopter().getAddress());
        System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
        System.out.println("                   PET DETAILS & PAYMENT                  ");
        System.out.println("••••••••••••••••••••••••••••••••••••••••••••••••••••••••••");
        System.out.println("Pet Name            : " + adoption.getPet().getPetName());
        System.out.println("Species             : " + adoption.getPet().getSpecies());
        System.out.println("Breed               : " + adoption.getPet().getBreed());
        System.out.println("Fee Paid            : RM" + adoption.getPayment().getAmount());
        System.out.println("Payment Method      : " + adoption.getPayment().getPaymentMethod());
        System.out.println("Adoption Date       : " + adoption.getAdoptDate());
        System.out.println("════════════════════════════════════════════════════");
        System.out.println("                  THANK YOU FOR ADOPTING!                 ");
        System.out.println("════════════════════════════════════════════════════\n");
    }
    
    // File operations
    public void loadPetsFromFile() {
        try {
            File file = new File("pets.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String[] data = fileScanner.nextLine().split(",");
                String type = data[0].toLowerCase();
                Pet pet = null;

                switch (type) {
                    case "dog":
                        pet = new Dog(data[1], data[2], Integer.parseInt(data[3]), Double.parseDouble(data[4]),
                                data[5], data[6], LocalDate.parse(data[7]), data[8], data[9]);
                        break;
                    case "cat":
                        pet = new Cat(data[1], data[2], Integer.parseInt(data[3]), Double.parseDouble(data[4]),
                                data[5], data[6], LocalDate.parse(data[7]), data[8], Boolean.parseBoolean(data[9]));
                        break;
                    case "fish":
                        pet = new Fish(data[1], data[2], Integer.parseInt(data[3]), Double.parseDouble(data[4]),
                                data[5], data[6], LocalDate.parse(data[7]), data[8], data[9]);
                        break;
                    case "hamster":
                        pet = new Hamster(data[1], data[2], Integer.parseInt(data[3]), Double.parseDouble(data[4]),
                                data[5], data[6], LocalDate.parse(data[7]), data[8], data[9]);
                        break;
                }

                if (pet != null) {
                    addPet(pet);
                }
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Oh no! pets.txt not found.");
        }
    }
    
    public void updatePetFile(List<Pet> pets) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("pets.txt"))) {
            for (Pet pet : pets) {
                StringBuilder line = new StringBuilder();
                if (pet instanceof Dog) {
                    Dog d = (Dog) pet;
                    line.append("Dog,").append(d.getPetName()).append(",").append(d.getSpecies()).append(",")
                        .append(d.getAge()).append(",").append(d.getFee()).append(",").append(d.getBreed()).append(",")
                        .append(d.getGender()).append(",").append(d.getArrivalDate()).append(",")
                        .append(d.getVocalType()).append(",").append(d.getSize());
                } else if (pet instanceof Cat) {
                    Cat c = (Cat) pet;
                    line.append("Cat,").append(c.getPetName()).append(",").append(c.getSpecies()).append(",")
                        .append(c.getAge()).append(",").append(c.getFee()).append(",").append(c.getBreed()).append(",")
                        .append(c.getGender()).append(",").append(c.getArrivalDate()).append(",")
                        .append(c.getVaccineStatus()).append(",").append(c.getLitterTrained());
                } else if (pet instanceof Fish) {
                    Fish f = (Fish) pet;
                    line.append("Fish,").append(f.getPetName()).append(",").append(f.getSpecies()).append(",")
                        .append(f.getAge()).append(",").append(f.getFee()).append(",").append(f.getBreed()).append(",")
                        .append(f.getGender()).append(",").append(f.getArrivalDate()).append(",")
                        .append(f.getTankSize()).append(",").append(f.getFeedTime());
                } else if (pet instanceof Hamster) {
                    Hamster h = (Hamster) pet;
                    line.append("Hamster,").append(h.getPetName()).append(",").append(h.getSpecies()).append(",")
                        .append(h.getAge()).append(",").append(h.getFee()).append(",").append(h.getBreed()).append(",")
                        .append(h.getGender()).append(",").append(h.getArrivalDate()).append(",")
                        .append(h.getFavSnack()).append(",").append(h.getCageSize());
                }
                writer.println(line.toString());
            }
        } catch (IOException e) {
            System.out.println("Ack Error!!! updating pets.txt.");
        }
    }
}



    

            
