import java.util.Scanner;
class MovieTicket{
    String movieName;
    int tickets;
    float ticketPrice;
    String type;
    double totalBill;
    double finalBill;
    double discount;

    MovieTicket(String name,int tickets,float price,String type)
    {
        this.movieName=name;
        this.tickets=tickets;
        this.ticketPrice=price;
        this.type=type;
    }
    void calculateBill()
    {
        if(tickets<=5)
        {
            finalBill=tickets*ticketPrice;
        }
        else if(tickets>5 && tickets<=10)
        {
            totalBill=tickets*ticketPrice;
            discount=0.10*totalBill;
            finalBill=totalBill-discount;
        }
        else
        {
            totalBill=tickets*ticketPrice;
            discount=0.20*totalBill;
            finalBill=totalBill-discount;
        }
    }
    void displayDetails()
    {
        System.out.println("....Movie Details....");
        System.out.println("Movie Name:"+movieName);
        System.out.println("No. of tickets:"+tickets);
        System.out.println("Ticket Price:"+ticketPrice);
        System.out.println("Type(Gold/Silver/Platinum):"+type);
        System.out.println("Discount:"+discount);
        System.out.println("Total Bill:"+finalBill);

    }
    
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the movie name:");
        String name=sc.nextLine();
        System.out.println("Enter the no of tickets:");
        int num=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the ticket price:");
        float price=sc.nextFloat();
        sc.nextLine();
        System.out.println("Enter the type of ticket(Gold/Silver/Platinum):");
        String type=sc.nextLine();
        MovieTicket m=new MovieTicket(name,num,price,type);
        m.calculateBill();
        m.displayDetails();
        sc.close();



    }
}
