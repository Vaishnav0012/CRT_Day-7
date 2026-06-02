import java.util.HashMap;
import java.util.Map;
class iterate{
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Ozal" , 1);
        map.put("Vaishnav" , 2);
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}