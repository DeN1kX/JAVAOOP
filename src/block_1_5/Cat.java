package block_1_5;

public class Cat {
    String name;


    Cat(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }

    void Meow1(){
        System.out.println(name + " МЯУ");
    }
    void Meow(int n){
        System.out.print(name);
        for(int i = 0; i < n; i++ ){
            System.out.print(" Мяу");
        }
        System.out.println("!");
    }

}
