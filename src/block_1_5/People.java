package block_1_5;

public class People {
    Name name;
    People father;

    People(Name name, People father){
        this.name = name;
        this.father = father;
    }
    People(String name){
        this(new Name(name), null);
    }
    People(Name name){
        this.name = name;
    }
    People(People father, String name){
        this(new Name(name), father);
    }
    People(People father, Name name){
        this.father = father;
        this.name = name;
    }

    public String toString() {
        return getSurname() + " " + getName() + " " + getPatronymic();
    }

    public String getName(){
        return name.name;
    }
    public String getSurname(){
        if(name != null && name.surname != null){
            return name.surname;
        }else if(father != null){
            return father.getSurname();
        }else{
            return null;
        }
    }
    public String getPatronymic(){
        return name.patronymic;
    }

}
