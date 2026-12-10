class Solution {
    public int uniqueMorseRepresentations(String[] words) {

        if(words.length == 1){
            return 1;
        }

        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

        ArrayList<String> list = new ArrayList<>();

        Set<String> set = new HashSet<>();

        for(String str : words){

            String strf = "";
            for(char c : str.toCharArray()){

                strf += morse[c - 'a'];

            }
            list.add(strf);
        }
        int count = 0;
        for(String s : list){

            if(set.add(s) == true){
                count++;
            }

        }
        return count;
        
    }
}