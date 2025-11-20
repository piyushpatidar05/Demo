import java.util.Scanner;
class bus{
     public static void main(String[] args) {
        int LD;
        int p;
        float pp;
        
float time=8.40f;
        Scanner sc =new Scanner(System.in);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("                                                                     "+"Sant Singaji Institute Of Science & Management" + " ");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("                                    "+"Bus Management Apllication");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("1.KHATEGAON|| 2.HARDA  || 3.SANDALPUR || 4.NEMAWAR || 5.HANDIYA || 6.KANNOD || 7.KANTAFOD");
        System.out.println("PLEASE SELECT ONE option ");
        LD=sc.nextInt();
        switch (LD){
            case 1:
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("All KHATEGAON route data");
            System.out.println("Two Bus go to Khategaon"+"     "+"|Bus No 10|------|Bus No 11|"); 
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Which bus information do you want "+"        "+"Bus no 10==1    Bus no 11==2");
            System.out.println("Bus No 10 for girls           ||          Bus No 11 for boys ");
            p=sc.nextInt();
            switch(p){
                case 1:
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            if(p==1)
            {
            System.out.println("Bus no 10 all info");
            }
            else
            {
                System.out.println("you select wromg option");
            }
            System.out.println("Bus driver -- rajesh yadav ");
            System.out.println("phone number -- 9090909090 ");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println(" Bus Timeing"+"    ||     "+"8.30 am   t0   9.00am ");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("8.30 am ---- collage ");
            System.out.println("8.40 am ---- sandalpur ");
            System.out.println("8.45 am ---- dana baba ");
            System.out.println("8.50 am ---- manoj apollo ");
            System.out.println("8.55 am ---- sai garden ");
            System.out.println("9.00 am ---- bustand ");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Search bus timeing"+"     ||     "+"plesea type your current time to find bus current location");
            pp=sc.nextFloat();
            if(pp>8.30&&pp<8.40)
            {     
                float ppp=time-pp;
                System.out.println("near sandalpur");
                 System.out.printf("Reach sandalpur in : %.1f%n", ppp);
  
            }
            else
            {
                System.out.println("nikal gayi bus ma chuda le ab");
            }
            break;
            
        }
        }
    }
}