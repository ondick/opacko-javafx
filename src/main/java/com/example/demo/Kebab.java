package com.example.demo;

public class Kebab {
    private String name;
    private String nick;
    private String phone;

    public Kebab(String name, String nick, String phone) {
        this.name = name;
        this.nick = nick;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getNick() {
        return nick;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return name+" ("+nick+") - "+phone;
    }
}
