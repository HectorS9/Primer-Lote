class Solution67 {
    public String addBinary(String a, String b) {

    int i=a.length()-1;
    int j=b.length()-1;
    int acarreo=0;

    StringBuilder resultado = new StringBuilder();

    while (i>=0 || j>=0 || acarreo>0) {
    int bita=0;
    int bitb=0;
    if (i>=0) {
        if (a.charAt(i)=='1') {
        bita=1;
}
    i--;
}
    if (j>=0) {
        if (b.charAt(j)=='1') {
            bitb=1;
}
    j--;
}

    int suma=bita+bitb+acarreo;
    int bitres=suma%2;
    acarreo=suma/2;
        resultado.append(bitres);
}
    return resultado.reverse().toString();
}
}