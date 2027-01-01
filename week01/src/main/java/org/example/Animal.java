package org.example;

public class Animal {
    private int age;
    private String gender;

    public int getAge() {
        return age;
    }

    //고양이별 나이 설정
    public void setAge(int name_num) {
        switch (name_num) {
            case 1:
                this.age = 4;
                break;
            case 2:
                this.age = 5;
                break;
            case 3:
                this.age = 9;
                break;
            case 4:
                this.age = 2;
                break;
            case 5:
                this.age = 8;
                break;
        }
    }

    public String getGender() {
        return gender;
    }

    //고양이별 성별 설정
    public void setGender(int name_num) {
        switch (name_num) {
            case 1:
                this.gender = "여";
                break;
            case 2:
                this.gender = "남";
                break;
            case 3:
                this.gender = "남";
                break;
            case 4:
                this.gender = "남";
                break;
            case 5:
                this.gender = "여";
                break;
        }
    }
}
