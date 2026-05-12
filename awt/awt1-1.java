import java.awt.*;
class awt1a extends Frame
{
private Label l1,l2,l3,l4,l5;
private TextField t1,t2;
private Choice c1;
private List lst1;
private Checkbox ck;
private CheckboxGroup cb1;
private  Checkbox r1,r2;
private Button b1,b2;

awt1a()
{
l1=new Label ("Roll Number");
t1=new TextField(10);

FlowLayout f= new FlowLayout();
setLayout(f);
add(l1);
add(t1);
setLocation(300,50);
setSize(500,700);
setVisible(true);

}


}

class awt1psp 
{
public static void main (String gg[])
{
awt1a a=new awt1a();
}
}