class Solution {
    public static int valor(char c) {
    switch (c) {
        case 'I': return 1;
        case 'V': return 5;
        case 'X': return 10;
        case 'L': return 50;
        case 'C': return 100;
        case 'D': return 500;
        case 'M': return 1000;
    }
    return 0;
    }
    public int romanToInt(String s) {

    int resultado = 0;
        for (int i=0;i<s.length(); i++) {
            char actual =s.charAt(i);
            if (i == s.length()-1) {
                resultado += valor(actual);
            }else {
                char siguiente=s.charAt(i+1);
                if (valor(actual)<valor(siguiente)) {
                    resultado-=valor(actual);
            }else {
            resultado += valor(actual);
            }
        }
    }
    return resultado;  
    }
}