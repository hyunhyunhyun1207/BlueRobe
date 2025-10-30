import BlueRobe.Scrolls;
import BlueRobe.Stats;

import java.util.Scanner;

public class BlueRobeMain {
    final static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Stats stats = new Stats();
        Scrolls scrolls = new Scrolls();
        System.out.println(stats);
        while (true) {
            menu();
        }
    }

    private static void menu() {
        Stats stats = new Stats();
        while (true) {
            System.out.println("[1] 강화하기 [2] 내 장비 조회 [3] 종료");
            System.out.print(">> ");
            if (sc.hasNextInt()) {
                switch (sc.nextInt()) {
                    case 1:
                        upgradeRobe(stats);
                        break;
                    case 2:
                        System.out.println(stats);
                        break;
                    case 3:
                        System.exit(1);
                    default:
                        System.out.println("잘못 입력하셨습니다.");
              }
            } else {
                System.out.println("잘못 입력하셨습니다.");
                sc.nextLine();
            }
        }
    }
    private static void upgradeRobe(Stats stats) {
        while (true) {
            if (stats.getRemainUp() == 0) return;
            System.out.println("[1] 60% [2] 30% [3] 10% [4] 뒤로가기");
            System.out.print(">> ");
            if (sc.hasNextInt()) {
                int scroll = sc.nextInt();
                if (scroll > 0 && scroll < 5) {
                    if (scroll ==4) return;
                    boolean result = scrollResult(scroll);
                    System.out.println("[1] STR [2] DEX [3] INT [4] LUK");
                    System.out.print(">> ");
                    upgradeItem(sc.nextInt() , scroll,  result, stats);
                } else {
                    System.out.println("잘못 입력하셨습니다.");
                    continue;
                }
            }
        }
    }
        private static void upgradeItem(int sel, int stat, boolean result, Stats stats) {
            int plus = 0;
        if (stat == 1) plus = 2;
            else if (stat == 2) plus = 3;
            else plus = 5;
            if (sel == 1) {
                stats.setStr(result ? stats.getStr()+ plus : stats.getStr());
                stats.setPresentUp(result ? stats.getPresentUp() + 1 : stats.getPresentUp());
                stats.setRemainUp(stats.getRemainUp() - 1);
                System.out.println(result ? "★★★★" : "☆☆☆☆");
            } else if (sel == 2) {
                stats.setDex(result ? stats.getDex()+2 : stats.getDex());
                stats.setPresentUp(result ? stats.getPresentUp() + plus : stats.getPresentUp());
                stats.setRemainUp(stats.getRemainUp() - 1);
                System.out.println(result ? "★★★★" : "☆☆☆☆");
            }
        }

        private static boolean scrollResult (int scroll){
            Scrolls scrolls = new Scrolls();
            boolean result;
            if (scroll == 1) result = scrolls.isSixtyScroll();
            else if (scroll == 2) result = scrolls.isThirtyScroll();
            else result = scrolls.isTenScroll();
            return result;
        }
    }


