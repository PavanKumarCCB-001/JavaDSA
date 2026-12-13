class Solution {

    char shift(char ch,int d){
        return (char)(ch+d);
    }

    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            if(i % 2 != 0){
            char ch = s.charAt(i-1);    // a
            int num = s.charAt(i) - '0';
            char hr = shift(ch,num);
            res.append(hr);
            }
            else
            res.append(s.charAt(i));
            
        }        
        return res.toString();
    }
}