public class Company extends Customer {

    // Additional Info
    private String industry;
    private String registrationNumber;
    private String website;
    private int numberOfBranches;

    // Constructor
    Company(String ID, String fullName, String address, String phoneNumber, double customerBalance, String industry,
            String registrationNumber, String website, int numberOfBranches) {
        super(ID, fullName, address, phoneNumber, customerBalance);
        this.industry = industry;
        this.registrationNumber = registrationNumber;
        this.website = website;
        this.numberOfBranches = numberOfBranches;
    }

    // Getters
    public String getIndustry() {
        return industry;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getWebsite() {
        return website;
    }

    public int getNumberOfBranches() {
        return numberOfBranches;
    }

    // Setters
    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public void setNumberOfBranches(int numberOfBranches) {
        this.numberOfBranches = numberOfBranches;
    }

    @Override
    public void displayCustomerInfo() {
        System.out.println("Customer type:            <<<Company>>>");
        System.out.println("ID:                         " + this.getID());
        System.out.println("Tier:                       " + this.getTier());
        System.out.println("Name:                       " + this.getFullName());
        System.out.println("Address:                    " + this.getAddress());
        System.out.println("Phone Number:               " + this.getPhoneNumber());
        System.out.println("Discount Rate:              " + this.getDiscountRate());
        System.out.println("Number of Contracts:        " + this.getNumberOfContracts());
        System.out.println("Customer Balance :          $" + this.getCustomerBalance());
        System.out.println("Industry:                   " + this.industry);
        System.out.println("Registration Number:        " + this.registrationNumber);
        System.out.println("Website:                    " + this.website);
        System.out.println("Number of Branches:         " + this.numberOfBranches);
    }
}