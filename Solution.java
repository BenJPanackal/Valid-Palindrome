class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.trim();
        String sValid = "";
        String str = "";
        char[] alphaNumerics= "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
        for(int i = s.length(); i > 0; i--){
            for(int j = 0; j < alphaNumerics.length; j++){
                if(s.charAt(i-1) == (alphaNumerics[j])){
                    str = str.concat(String.valueOf((s.charAt(i - 1))));
                }       
            }
        }
        for(int i = 0; i < s.length(); i++){
            for(int j = 0; j < alphaNumerics.length; j++){
                if(s.charAt(i) == (alphaNumerics[j])){
                    sValid = sValid.concat(String.valueOf(s.charAt(i)));
                }       
            }
        }
        s = sValid;
        System.out.println(sValid);
        System.out.println(str);
        System.out.println(s);
        if(str.equals(s)){
            return true;
        } else{
            return false;
        }
    }

}
