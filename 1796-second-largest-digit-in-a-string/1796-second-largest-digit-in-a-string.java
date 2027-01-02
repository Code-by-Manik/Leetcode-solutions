class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(char i : s.toCharArray()){
            if(Character.isDigit(i) && !list.contains(i-'0')){
                list.add(i-'0');
            }
        }

        Collections.sort(list);

        if(list.size()<=1) return -1;

        return list.get(list.size()-2);


    }
}