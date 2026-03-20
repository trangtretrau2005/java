public class object extends gia_cam {
    public String full_name;
    public int age;
    public float height;
    public void nhap(int x){
        this.age = x;
    }
    public int getAge(){
        return this.age;
    }
    public void hobbies(){
        System.out.printf("i like to play football");
    }
}