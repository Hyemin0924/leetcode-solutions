class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        List<Integer> s = new ArrayList<>();
        for(int i = 0; i <num1.length();i++){
            for(int j = 0; j <num2.length();j++){
                if(i==0 || j ==( num2.length()-1)){
                    s.add((num1.charAt(i)-'0') * (num2.charAt(j)-'0'));
                }
                else{
                    s.set(i+j, s.get(i+j) + (num1.charAt(i)-'0') * (num2.charAt(j)-'0'));
                }
                
                    
            }
        }
        int t = 0;
        String r = "";
        for(int i = 0; i <s.size();i++){
            r = Integer.toString((s.get(s.size() - i - 1)+t)%10)+r;
            t = (s.get(s.size() - i - 1)+t)/10;
        }
        if(t!=0){
            r = Integer.toString(t)+r;
        }
        return r;
    }
}