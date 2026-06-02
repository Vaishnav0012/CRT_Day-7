import java.util.HashMap;
class merge{
    public static void main(String[] args){
        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Ozal age" , 1);
        map1.put("Vaishnav" , 2);
        
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("Ozal gender" , 1);
        map1.putAll(map2);
        System.out.println(map1);
    }
}