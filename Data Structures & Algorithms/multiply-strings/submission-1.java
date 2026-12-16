class Solution {
    public String multiply(String num1, String num2) {
        long n1 = 0;
        int count = 0;
        for(int i = num1.length()-1;i>=0;i--){
            n1+=stringConversion(num1.charAt(i))*Math.pow(10,count++);
        }
        long n2 = 0;
        count = 0;
        for(int i = num2.length()-1;i>=0;i--){
            n2+=stringConversion(num2.charAt(i))*Math.pow(10,count++);
        }
        return Long.toString(n1*n2);
    }
    public int stringConversion(char temp){
        if(temp==('0')) return 0;
        if(temp==('1')) return 1;
        if(temp==('2')) return 2;
        if(temp==('3')) return 3;
        if(temp==('4')) return 4;
        if(temp==('5')) return 5;
        if(temp==('6')) return 6;
        if(temp==('7')) return 7;
        if(temp==('8')) return 8;
        if(temp==('9')) return 9;
        return 0;

    }
}
