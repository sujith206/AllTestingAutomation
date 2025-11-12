package org.example.serilization;

public class Profile {
    private String dob;
    private String gender;
    private Address address;
    private Preferences preferences;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }



}
