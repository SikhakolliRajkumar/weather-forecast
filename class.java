import java.util.*;
class Node 
{
    int data;
    Node next;
    Node prev;
    Node(int num)
    {
        this.data=num;
        this.next=null;
        this.prev=null;
    }
}
class Main 
{
    Node head=null;
    Node tail=null;
    Node temp=null;
    public void dll(int num)
    {
        Node newnode=new Node(num);
        if(head==null)
        {
            head=newnode;
            tail=newnode;
        }`
        else 
        {
            tail.next=newnode;
            newnode.prev=tail;
            tail=newnode;
        }

    }
    public void deletion_at_pos(int m,int n){
        Node new =  Node();

    }
    public void display()
    {
        temp=head;
        while(temp.next!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.print(temp.data+"\n");
        temp=tail;
        while(temp.prev!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.prev;
        }
        System.out.print(temp.data);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Main list=new Main();
        while(true)
        {
            int num=sc.nextInt();
            if(num==-1)
            {
                break;
            }
            list.dll(num);
        }
        list.display(); 
    
        
    }
}
import java.uti.*;
class Main {
    public static void main(String args[]){
        
    }

}