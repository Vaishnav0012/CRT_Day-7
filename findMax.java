import java.util.HashMap;
import java.util.Map;
class findMax{
    public static void main(String[] args){
        HashMap<Character, Integer> map = new HashMap<>();
        map . put('a' , 1);
        map . put('b' , 4);
        map.put('c', 3);

        int max = 0;
        char maxChar = ' ';
        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() > max){
                maxChar= entry.getKey();
                max = entry.getValue();
            }
        }
        System.out.println(maxChar + " : " + map.get(maxChar));

        
    }
}