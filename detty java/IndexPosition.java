import java.util.Arrays;
public class IndexPosition{
	public static void main(String[] args){
String texts="basit";	

//System.out.println(evenPosition(texts));
System.out.println(Arrays.toString(evenPosition(texts)));
}




public static char[] evenPosition(String texts){

char [] word = texts.toCharArray();
String result="";
for(int index=0; index<word.length; index++ ){

	if(index%2==0){
	
	result+=word[index];
	}
	
}
char [] sope = result.toCharArray();

return sope;
}
	
	

	}
