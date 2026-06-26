public class Individual extends Customer {

    // Additional Info
    private String drivingLicenseNumber;
    private String nationality;
    private String maritalStatus;
    private String gender;
    private String age;
    private String email;
    private String occupation;
    private String nationalID;

    // Constructor
    Individual(String ID, String fullName, String address, String phoneNumber, double customerBalance,
            String drivingLicenseNumber, String nationality, String maritalStatus, String gender, String age,
            String email, String occupation, String nationalID) {
        super(ID, fullName, address, phoneNumber, customerBalance);
        this.drivingLicenseNumber = drivingLicenseNumber;
        this.nationality = nationality;
        this.maritalStatus = maritalStatus;
        this.gender = gender;
        this.age = age;
        this.email = email;
        this.occupation = occupation;
        this.nationalID = nationalID;
    }

    // Getters
    public String getDrivingLicenseNumber() {
        return drivingLicenseNumber;
    }

    public String getNationality() {
        return nationality;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public String getGender() {
        return gender;
    }

    public String getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getNationalID() {
        return nationalID;
    }

    // Setters
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public void setNationalID(String nationalID) {
        this.nationalID = nationalID;
    }

    @Override
    public void displayCustomerInfo() {
        System.out.println("Customer type:            <<<Individual>>>");
        System.out.println("ID:                         " + this.getID());
        System.out.println("Tier:                       " + this.getTier());
        System.out.println("Name:                       " + this.getFullName());
        System.out.println("Address:                    " + this.getAddress());
        System.out.println("Phone Number:               " + this.getPhoneNumber());
        System.out.println("Discount Rate:              " + this.getDiscountRate());
        System.out.println("Number of Contracts:        " + this.getNumberOfContracts());
        System.out.println("Customer Balance :          $" + this.getCustomerBalance());
        System.out.println("Driving License Number:     " + this.drivingLicenseNumber);
        System.out.println("Nationality:                " + this.nationality);
        System.out.println("Marital Status:             " + this.maritalStatus);
        System.out.println("Gender:                     " + this.gender);
        System.out.println("Age:                        " + this.age);
        System.out.println("Email:                      " + this.email);
        System.out.println("Occupation:                 " + this.occupation);
        System.out.println("National ID:                " + this.nationalID);
    }
}