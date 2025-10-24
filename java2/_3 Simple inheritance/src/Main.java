class student{
    int roll,marks;
    String name;
    void input()
    {
        System.out.println("Enter roll name & marks :");
    }
}
class ankit extends student
{
    void disp(){
        roll=1; name="Ankit"; marks=89;
        System.out.println(roll+" "+name+" "+marks);
    }

    public static void main(String[] args) {
        ankit info=new ankit();
        info.input();
        info.disp();
    }

}

