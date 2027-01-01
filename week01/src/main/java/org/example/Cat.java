package org.example;

public class Cat extends Quadruped {
    private String color;
    private String name;

    private String cat1 = "Lea";
    private String cat2 = "Grisu";
    private String cat3 = "Rocky";
    private String cat4 = "Giacomino, Guardiano Delle Galassie e Dell'iperspazio";
    private String cat5 = "Pimpi";

    public String getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public void setName(int name_num) {
        switch (name_num) {
            case 1:
                this.name = cat1;
                break;
            case 2:
                this.name = cat2;
                break;
            case 3:
                this.name = cat3;
                break;
            case 4:
                this.name = cat4;
                break;
            case 5:
                this.name = cat5;
                break;
        }
    }

    public void setColor(int name_num) {
        switch (name_num) {
            case 1:
                this.color = "고등어";
                break;
            case 2:
                this.color = "검은";
                break;
            case 3:
                this.color = "턱시도";
                break;
            case 4:
                this.color = "치즈";
                break;
            case 5:
                this.color = "카오스";
                break;
        }
    }

    //쓰다듬기 횟수에 따른 점프
    void jump(int petting_count) {
        if (petting_count == 5) {
            System.out.println(name + "이(가) 실망했습니다.");
        } else if (petting_count == 4) {
            System.out.println(name + "이(가) 아주 만족하여 1m만큼 뛰어오릅니다.");
        } else {
            System.out.println(name + "이(가) 만족하여 20cm만큼 뛰어오릅니다.");
        }
    }

    //고양이별 선호 음식
    void appetite(int food_num) {
        if (name.equals(cat1)) {
            if (food_num == 1) {
                System.out.println("약 3분간 방 안을 뛰어다녔습니다.");
            } else {
                System.out.println("맛있는 식사였던 것 같습니다.");
            }
        }

        if (name.equals(cat2)) {
            if (food_num == 2) {
                System.out.println("더 없냐고 물어보는 것 같습니다.");
            } else {
                System.out.println("맛있는 식사였던 것 같습니다.");
            }
        }

        if (name.equals(cat3)) {
            if (food_num == 3) {
                System.out.println("먹은 뒤로 계속 당신을 따라다닙니다.");
            } else {
                System.out.println("맛있는 식사였던 것 같습니다.");
            }
        }

        if (name.equals(cat4)) {
            if (food_num == 5) {
                System.out.println("\"Bello! Banana! Tank yu!!\"");
            } else {
                System.out.println("맛있는 식사였던 것 같습니다.");
            }
        }

        if (name.equals(cat5)) {
            if (food_num == 4) {
                System.out.println("앞으로 이것만 달라고 합니다.");
            } else {
                System.out.println("맛있는 식사였던 것 같습니다.");
            }
        }
    }
}
