import java.util.*;
public class Naives {
    static ArrayList<Integer> search(String pat, String txt){
        int m = pat.length();
        int n = txt.length();
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i <= n - m; i++) {
            for(int j = 0; j < m; j++){
                if(txt.charAt(i + j) != pat.charAt(j)){
                    break;
                }
                if(j == m){
                    ans.add(i);
                }       
            }
        }    
        return ans;
    }
    public static void main(String[] args) {
        String txt = "ABBBBBAB";
        String pat = "AB";
        ArrayList<Integer> ans = search(pat, txt);
        System.out.println(ans);
    }
}
