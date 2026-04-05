package library;

public class Member {
    private int memberId;
    private String name;
    private String email;
    private String phone;

    // Constructor
    public Member(int memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public int getMemberId()  { return memberId; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getPhone()  { return phone; }
}