package linear;

public class company1 {
public static void main(String[] args) {
	int a=123,b=582,c=175,i=0,j=0,k=0,temp=0;
	while(a>0) {
		i=a%10;
		j=b%10;
		k=c%10;
	if(i>j && i>k) temp+=i*10;
	else if(j>k && j>i) temp+=j*10;
	else temp+=k*10;
	a/=10;
	b/=10;
	c/=10;
}
	System.out.print(temp);}
}

