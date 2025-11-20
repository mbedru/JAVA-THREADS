public class _2ReverseStringManually {
    public String reverseString(String origString) {
        String revString = "";
        for(int i=origString.length()-1; i>=0; i--) {
            revString += origString.charAt(i);
        }
        return revString;
    }

    public static void main(String args[]) {
        _2ReverseStringManually RSM = new _2ReverseStringManually();
        System.out.println(RSM.reverseString("Hello"));
    }
}
