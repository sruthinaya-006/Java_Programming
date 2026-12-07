class Solution {
    public String isAutomorphic(int n) {
        int og=n;
        int count=0;
        while(n>0){
        count++;
        n=n/10;
        }
        int sr=og*og;
        int div=(int)Math.pow(10,count);
        sr=sr%div;
        if(sr==og)
        return "Automorphic";
        else
        return "Not Automorphic";
        
    }
}
