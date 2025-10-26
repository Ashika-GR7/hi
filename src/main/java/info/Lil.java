package info;

public class Lil {
    public boolean checkprime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Lil obj = new Lil();
        System.out.println("17 is prime? " + obj.checkprime(17));
    }
}
