public class TowerOfHanoi {

    public static void moveDiscs(int n, char from, char to, char aux) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }
        moveDiscs(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        moveDiscs(n - 1, aux, to, from);
    }

    public static void main(String[] args) {
        int numDisks = 3;
        System.out.println("Solution for " + numDisks + " disks:");
        moveDiscs(numDisks, 'A', 'C', 'B');
    }
}

