package staticvar;


class abc{
int a;
static int b;
abc()
{
     a=0;
}
void show()
{
     a++;
     b++;
     		System.out.println("A "+ a+ "  B "+b);
 
     
}
}
 
public class staticex
{
	public static void main(String[] args) {
	    abc obj1= new abc();  //   a=1   b=2 
	    obj1.show();

	      abc obj2= new abc();  //   a=1   
	    obj2.show();
//
	       abc obj3= new abc();  //   a=1   
	    obj3.show();

		//System.out.println("Hello World");
	}
}

