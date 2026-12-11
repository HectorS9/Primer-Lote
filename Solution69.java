class Solution69 {
    public int mySqrt(int x) {

    int raizx = 0;
    while ((long) raizx * raizx <=x){
        raizx++;
}
    return raizx-1;    
}
}