public class Kamil{
    public static void main(String[] args){
    String a = args[0];
    String f="";
    for (int i=0;i < a.length();i++){
	char ab=a.charAt(i);
	if (f.indexOf(ab)==(-1)){
		   f+=ab;
                }
	}
                
       
    System.out.println(f);
    }
    
}