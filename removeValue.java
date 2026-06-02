import java.util.HashMap;
class removeValue{
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Ozal" , 1);
        map.put("Vaishnav" , 2);
        map.remove("Vaishnav");
        System.out.println(map);
    }
}