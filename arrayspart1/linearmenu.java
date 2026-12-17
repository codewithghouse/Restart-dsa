public class linearmenu{
    //function to implement the linear search on the string menu array
        public static int Menu_array(String menu[] , String key){
            for(int i =0;i<menu.length;i++){
                if(menu[i]==key){
                    return i;
                }
            }
        return -1;
        }
    public static void main(String args[]){
        String menu[]={"dosa","idly","samosa","wada"};
        String key="idly" ;
        //function call 
        System.out.print(Menu_array(menu , key));
    }
}