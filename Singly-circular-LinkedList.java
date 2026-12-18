class Node{
    int data;
    Node link;
    Node(int val){
        this.data=val;
        this.link=null;
    }
}
class SCLL{
    Node head=null;
    void addend(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.link=n1;
        }    
        else{
            Node tc=head;
            while(tc.link!=head){
                tc=tc.link;
            }
            tc.link=n1;
            n1.link=head;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("No nodes");
        }
        else{
            Node tc=head;
            while(tc.link!=head){
                System.out.print(tc.data+"->");
                tc=tc.link;
            }
            System.out.println(tc.data+"->connected to head");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.link=n1;
        }
        else{
            Node tc=head;
            while(tc.link!=head){
                tc=tc.link;
            }
            tc.link=n1;
            n1.link=head;
            head=n1;
        }
    }
    void deleteend(){
        if(head==null){
            System.out.println("no nodes ");
        }
        else if(head.link==head){
            head=null;
        }
            else{
                Node tc=head;
                while(tc.link.link!=head){
                    tc=tc.link;
                }
                tc.link.link=null;
                tc.link=head;
            }
        }
    void deletebegin(){
        if(head==null){
            System.out.println("No nodes");
        }
        else if(head.link==head){
            head=null;
        }
        else{
             Node tc=head;
             while(tc.link!=head){
                 tc=tc.link;
             }
             head=head.link;
            tc.link=head;
        }
    }
}
class Main{
    public static void main(String[] args){
        SCLL s=new SCLL();
        s.addend(10);
        s.addend(20);
        s.addend(30);
        s.printdata();
        s.addbegin(40);
        s.addbegin(50);
        s.printdata();
        s.deleteend();
        s.printdata();
        s.deletebegin();
        s.printdata();
    }
}
