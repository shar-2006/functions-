class data{
int a,b;
void getdata(int A,int B){
a=A;
b=B;}
int add(){
return a+b;}
int mult(){
return a*b;}
int sub(){
return a-b;}
int div(){
return a/b;}}
class functions{
public static void main(String args[]){
data ob1=new data();
ob1.getdata(20,10);
System.out.println("Addition is:"+ob1.add());
System.out.println("Multiplication is:"+ob1.mult());
System.out.println("Subtraction is:"+ob1.sub());
System.out.println("Division is:"+ob1.div());
}}
