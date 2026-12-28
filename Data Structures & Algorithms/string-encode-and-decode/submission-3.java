class Solution {

    public String encode(List<String> strs) {
        String output = "";
        for(String s : strs) {
            output += ""+s.length()+"#"+s;
        }
        return output;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int start = 0;
        while(start < str.length()) {
            int n = 0;
            while(true) {
                char ch = str.charAt(start);
                if(ch == '#') {
                    break;
                }
                int length = ch - '0';
                //System.out.println("length" + length + " start =" + start);
                n = n * 10 + length;
                start++;  
            }
            //System.out.println("start ="+ start + "n =" + n);
            start = start+1;
            ans.add(str.substring(start, start+n));
            start += n;
        }
        return ans;
    }
}
