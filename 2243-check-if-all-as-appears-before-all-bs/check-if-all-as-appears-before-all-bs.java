class Solution {
    public boolean checkString(String s) {
        int i=0,j=i+1;
while(j<s.length()){
    if(s.charAt(i)!=s.charAt(j)&&s.charAt(i)>s.charAt(j)){
        return false;
    }
    i++;
    j++;
}
return true;
    }
}