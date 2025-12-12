public class Dealer extends Person {
    private String dealerId;
    private String companyName;

    public Dealer() {
        super();
        this.dealerId = "";
        this.companyName = "";
    }

    public Dealer(String name, String surname, Date birthdate,
                  String dealerId, String companyName) {
        super(name, surname, birthdate);
        this.dealerId = dealerId;
        this.companyName = companyName;
    }

    public String getDealerId() { return dealerId; }
    public void setDealerId(String dealerId) { this.dealerId = dealerId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    @Override
    public String toString() {
        return "Dealer{" +
                "dealerId='" + dealerId + '\'' +
                ", companyName='" + companyName + '\'' +
                ", base=" + super.toString() +
                '}';
    }
}
