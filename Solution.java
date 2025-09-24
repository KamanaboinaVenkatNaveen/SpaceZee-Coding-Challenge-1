import java.util.Set;
import java.util.HashSet;
import java.util.List;
class Solution {
public boolean wordBreak(String s,List<String>wordDict) {
Set<String>wordSet=new HashSet<>(wordDict);
boolean dp = new boolean[s.length()+I];
dp[0]=true;
for(int i=I;i<=s.length();i++) {
for(int j=0;j<I;j++){
if(dp[j]&&wordSet.contains(s.substring(j,i)) {
dp[i]=true;
break;
}
}
}
return dp[s.length()];
}
}