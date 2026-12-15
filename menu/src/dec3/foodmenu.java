package dec3;
import java.util.Scanner;

public class foodmenu {
	void disp() { 
		System.out.println("Food Menu");

        System.out.println("1-Fried"+"Rice - 80rs");
        System.out.println("2-Zeera"+"Rice - 40rs");
        System.out.println("3-Bagara"+" Rice - 50rs");

        System.out.println("4-Roti - 10rs");
        System.out.println("5-Naan - 40rs");
        System.out.println("6-Tandoori"+"Roti - 50rs");

        System.out.println("7-Mutton"+"Lajawab - 50rs");
        System.out.println("8-Chicken"+"Kohlapuri - 40rs");
        System.out.println("9-Kaalimirri "+"Golden"+"Chicken - 50rs");

        System.out.println("DESSERT");

        System.out.println("10-Chocolate/Strawberry/Vanilla"+"Ice-cream - 30rs");
        System.out.println("11-Falooda - 50rs (half)");
        System.out.println("12-Falooda - 90rs (full)");
        System.out.println("13-Rabdi - 50rs");}
	public static void main(String[] args) {
	
		      foodmenu d=new foodmenu();
		      d.disp();
	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter number of food item you are going to choose");
	          int n=sc.nextInt();
        	
        	  int total=0;
        	for(int i=1;i<=n;i++)
        		
        		/*
        		 * For example, if n = 3:
- i = 1 → 1 is less than 3 → true
- i = 2 → 2 is less than 3 → true
- i = 3 → 3 is equal to 3 → true
- i = 4 → 4 is greater than 3 → false, loop stops*/
        	{ 
        		 System.out.println("Enter you food choice");
             	int choicefood=sc.nextInt();
        	
        	
            	switch(choicefood)
            	{
            	case 1:
                    System.out.println("You selected Fried Rice");
                    total=total+80;
                    break;

                case 2:
                    System.out.println("You selected Zeera Rice");
                    total=total+40;
                    break;

                case 3:
                    System.out.println("You selected Bagara Rice");
                    total=total+50;
                    break;

                case 4:
                    System.out.println("You selected Roti");
                    total=total+10;
                    break;

                case 5:
                    System.out.println("You selected Naan");
                    total=total+40;
                    break;

                case 6:
                    System.out.println("You selected Tandoori Roti");
                    total=total+40;
                    break;

                case 7:
                    System.out.println("You selected Mutton Lajawab");
                    total=total+50;
                    break;

                case 8:
                    System.out.println("You selected Chicken Kohlapuri");
                    total=total+40;
                    break;

                case 9:
                    System.out.println("You selected Kaalimirri Golden Chicken");
                    total=total+50;
                    break;

                case 10:
                    System.out.println("You selected Ice-cream");
                    total=total+30;
                    break;

                case 11:
                    System.out.println("You selected Falooda half");
                    total=total+50;
                    break;

                case 12:
                    System.out.println("You selected Falooda full");
                    total=total+90;
                    break;

                case 13:
                    System.out.println("You selected Rabdi");
                    total=total+50;
                    break;

                default:
                    System.out.println("Invalid food choice");
                    break;
            	
            		
            		
            	
            	}
    	
        	}
        	System.out.println("your total bill is="+total);
        	System.out.println("After Applying discout of upto 50 %off:");
        	float discount;
        	discount=(total*30)/100;
        	System.out.println(discount);
        	System.out.println("Now total bill after discount is");
        	int distotal;
        	distotal=total-(int)discount;
        	System.out.println(distotal);
        	System.out.println("Do you want to continue or exit?");
        	System.out.println("1-exit");
       
        	int exit=sc.nextInt();
        	int cont=sc.nextInt();
        	if(exit==1)
        	{
        		System.out.println("Thankyou for visiting");
        	}
        	
        
        	
        	
    
        	
	
	

	}

}
