class Solution {
    public String intToRoman(int num) {
        String result="";
        if(num>=1000){
            for(int i = 0;i<num/1000;i++){
                result = result +"M";
            }
            num = num %1000;
        }
        if(num >= 900){
            result = result +"CM";
            num = num - 900;
        }
        if(num>=500){
            for(int i = 0;i<num/500;i++){
                result = result +"D";
            }
            num = num %500;
        }
        if(num >= 400){
            result = result +"CD";
            num = num - 400;
        }
        if(num>=100){
            for(int i = 0;i<num/100;i++){
                result = result +"C";
            }
            num = num %100;
        }
        if(num >= 90){
            result = result +"XC";
            num = num - 90;
        }
        
        if(num>=50){
            for(int i = 0;i<num/50;i++){
                result = result +"L";
            }
            num = num %50;
        }
        if(num >= 40){
            result = result +"XL";
            num = num - 40;
        }
        
        if(num>=10){
            for(int i = 0;i<num/10;i++){
                result = result +"X";
            }
            num = num %10;
        }
        
        if(num >= 9){
            result = result +"IX";
            num = num - 9;
        }

        if(num>=5){
            for(int i = 0;i<num/5;i++){
                result = result +"V";
            }
            num = num %5;
        }
        if(num >= 4){
            result = result +"IV";
            num = num - 4;
        }
        
        if(num>=1){
            for(int i = 0;i<num;i++){
                result = result +"I";
            }
        }
        return result;
    }
}