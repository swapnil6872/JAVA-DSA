public class removeDuplicates {

    public static void removeDuplicatess(String str , int idx , StringBuilder newStr , boolean map[]  ){
        // bAse 
        if ( idx ==str.length() ){
            System.out.println(newStr);
            return ;
        }
        // kaam 
        char currCharr = str.charAt(idx);
        if ( map[currCharr-'a'] == true){
            // duplicate 
            removeDuplicatess(str , idx+1 ,newStr,map);
        }else{
            map[currCharr -'a']=true;
            removeDuplicatess(str , idx+1 ,newStr.append(currCharr),map);
        }

    }
    
    public static void main ( String args[]){
        String str = "appnnacollage";
        removeDuplicatess(str, 0,new StringBuilder(""), new boolean[26]);
    }
  

}
