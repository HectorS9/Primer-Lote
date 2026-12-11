class Solution9{
    public static boolean isPalindrome(int numero){
    
    if (numero < 0) {
        return false;
    }

    int original =numero;
    int invertido =0;

    while (numero != 0) {
        int digito = numero % 10;
        invertido = invertido * 10 + digito;
        numero /= 10;
    }
    return original == invertido;
}
}