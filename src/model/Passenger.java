package model;

public class Passenger {
    public int id, age;
    public String name, gender, email, phone, username, password;

    public Passenger() {}
    public Passenger(int id, String name, int age, String gender,
                     String email, String phone, String username, String password) {
        this.id = id; this.name = name; this.age = age;
        this.gender = gender; this.email = email; this.phone = phone;
        this.username = username; this.password = password;
    }
}

