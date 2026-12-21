//done by Ahmed
public abstract class Person {
    protected String name;
    final protected String id;
    protected String phoneNum;
    protected String email;
    protected Role role;

    public Person(String id, String name, String phoneNum, String email, Role role) {
        this.id = id;
        this.phoneNum = phoneNum;
        this.email = email;
        this.role = role;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
     public void setName(String name) {
      this.name = name;
     }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    //public abstract void setRole(Role role);


}


//done