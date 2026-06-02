import java.util.HashMap;
class accessHashMap{
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Ozal" , 1);
        map.put("Vaishnav" , 2);

        System.out.println(map.get("Ozal"));
    }
}