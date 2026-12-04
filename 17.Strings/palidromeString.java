public class palidromeString {

    public static boolean checkPalidrome(String str) {

        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) == str.charAt(str.length() - 1 - i)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        String str = "harhs";
        boolean p = checkPalidrome(str);
        System.out.println(p);
    }
}
