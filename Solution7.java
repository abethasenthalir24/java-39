class Solution7 {

    public boolean isPowerOfTwo(int n) {
        if (n < 1)
            return false;
        if (n == 1)
            return true;
        while (n % 2 == 0)
            n = n / 2;
        return n == 1;
    }

    public static void main(String[] args) {
        Solution7 s7 = new Solution7();

        
        int n = 16;

        System.out.println("Is power of two: " + s7.isPowerOfTwo(n));
    }
}
