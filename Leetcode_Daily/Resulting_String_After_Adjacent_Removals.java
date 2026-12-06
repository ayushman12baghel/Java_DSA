//Approach O(n) Stack like Approach 
class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        
        for(char c:s.toCharArray()){
            if(sb.length()>0){
                int distance=Math.abs(sb.charAt(sb.length()-1)-c);
                
                if(distance==1 || distance==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }

            sb.append(c);
        }

        return sb.toString();
    }
}
