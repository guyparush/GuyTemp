
package com.katza.guyprojectapplication;

class Players {

    private String name;
    private int age;
    private String nationality;
    private String position;
    private String team;

    public Players(String omriGlazer, int i, String israel, String goalkeeper, String redStar) {
    }

    public void Player(String name, int age, String nationality, String position, String team) {
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.position = position;
        this.team = team;

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

}

