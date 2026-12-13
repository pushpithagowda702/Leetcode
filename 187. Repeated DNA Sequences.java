class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        if(n <= 10) return new ArrayList<>();
        Set<String> set = new HashSet<>();
        Set<String> solset = new HashSet<>();
        int i = 0;
        for(int j=10; j<=n; j++) {
            String str = s.substring(i,j);
            if(!set.add(str)) {
                solset.add(str);
            }
            i++;
        }
        return solset.stream().toList();
    }
}