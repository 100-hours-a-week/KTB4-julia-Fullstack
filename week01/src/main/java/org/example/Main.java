package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    static void main() {
        //============오프닝=============
        Scanner sc = new Scanner(System.in);
        Cat cat = new Cat(); //고양이 객체 생성
        System.out.println("---------------------------------------------");
        System.out.println("/ᐠ - ˕ -マ Ⳋ");

        //============이름 입력받기===========
        System.out.println("♦︎ 어느 고양이에게 밥을 줄까요? (번호를 입력하세요.)");
        System.out.println("1.Lea  2.Grisu  3.Rocky  4.Giacomino, Guardiano Delle Galassie e Dell'iperspazio 5.Pimpi");
        while (true) {
            try {
                int name_num = sc.nextInt();
                sc.nextLine();
                if (0 < name_num && name_num < 6) {
                    //기본 정보 불러오기
                    cat.setName(name_num);
                    cat.setColor(name_num);
                    cat.setAge(name_num);
                    cat.setGender(name_num);
                    break;
                }
                //1 ~ 5 사이 정수가 아니면 다시 입력받기
                System.out.println("없는 번호입니다. 올바른 번호를 다시 입력해 주세요.");
            } catch (InputMismatchException e) {
                //올바른 타입이 아니면 다시 입력받기
                System.out.println("번호를 입력해 주세요.");
                sc.nextLine();
            }
        }
        System.out.println(cat.getName() + "는 " + cat.getAge() + "살 " + cat.getColor() + " " + cat.getGender() + "아입니다.");
        System.out.println();

        //==========음식 입력받기==========
        System.out.println("♦︎ 무엇을 줄까요? (번호를 입력하세요.)");
        System.out.println("1.연어  2.열빙어  3.닭가슴살  4.츄르  5.바나나");
        while (true) {
            try {
                int food_num = sc.nextInt();
                sc.nextLine();
                if (0 < food_num && food_num < 6) {
                    //입맛에 따른 문장 출력
                    cat.appetite(food_num);
                    break;
                }
                //1 ~ 5 사이 정수가 아니면 다시 입력받기
                System.out.println("없는 번호입니다. 올바른 번호를 다시 입력해 주세요.");
            } catch (InputMismatchException e) {
                //올바른 타입이 아니면 다시 입력받기
                System.out.println("번호를 입력해 주세요.");
                sc.nextLine();
            }
        }
        System.out.println();

        //============쓰다듬기============
        System.out.println("♦︎ 몇 번 쓰다듬을까요? (번호를 입력하세요.)");
        System.out.println("1.1번  2.3번  3.7번  4.10번  5.쓰다듬지 않는다.");
        while (true) {
            try {
                int petting_count = sc.nextInt();
                sc.nextLine();
                if (0 < petting_count && petting_count < 6) {
                    //횟수에 따른 문장 출력
                    cat.jump(petting_count);
                    break;
                }
                //1 ~ 5 사이 정수가 아니면 다시 입력받기
                System.out.println("없는 번호입니다. 올바른 번호를 다시 입력해 주세요.");
            } catch (InputMismatchException e) {
                //올바른 타입이 아니면 다시 입력받기
                System.out.println("번호를 입력해 주세요.");
                sc.nextLine();
            }
        }
        System.out.println();

        System.out.print(cat.getName());
        cat.walk();
    }
}
