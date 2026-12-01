package block_1_6;



public class People {
    private Name name;
    private final People father;

    People(People father, Name name){
        this.father = father;
        this.name = name;
    }

    public String toString() {
        return getSurname() + " " + name.getName() + " " + getPatronymic();
    }

    public String getSurname(){
        if(name != null && name.getSurname() != null){
            return name.getSurname();
        }else if(father != null){
            return father.getSurname();
        }else{
            return null;
        }
    }
    public String getPatronymic(){
        if(name != null){
            return name.getPatronymic();
        }return null;
    }

    public People getFather() {
        return father;
    }
    public Name getName(){
        return name;
    }
}
