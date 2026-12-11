class Solution {
    public String longestCommonPrefix(String[] strs) {
    
    if (strs.length==0) {
        return "";
    }
    String referencia=strs[0];
    for (int i=0;i<referencia.length();i++) {
    for (int j=1;j<strs.length;j++) {
    if (i >= strs[j].length() || referencia.charAt(i)!= strs[j].charAt(i)) {
        return referencia.substring(0, i);
        }
        }
    }
    return referencia;
}
}