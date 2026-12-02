class Solution {
    public String customSortString(String order, String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<order.length();i++){
            map.put(order.charAt(i),i);
        }
        Character[] arr=new Character[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i);
        }
        Arrays.sort(arr,(a,b)-> map.getOrDefault(a,26)-map.getOrDefault(b,26));
        StringBuilder ans=new StringBuilder();
        for(char ch : arr){
            ans.append(ch);
        }
        return ans.toString();
    }
}