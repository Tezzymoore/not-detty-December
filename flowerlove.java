
public class FlowerLove {

    public static boolean checkLove(int flower1, int flower2) {

        if (flower1 % 2 == 0 && flower2 % 2 != 0) {
            return true;
        }

        else if (flower1 % 2 != 0 && flower2 % 2 == 0) {
            return true;
        }

        else {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println(checkLove(4, 7));
        System.out.println(checkLove(6, 8));
    }
}
