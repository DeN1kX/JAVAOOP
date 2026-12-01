package block_1_6;

public class Name {
    private final String name;
    private final String surname;
    private final String patronymic;

    Name(String name, String surname, String patronymic){
        if((name == null || name.isEmpty()) && (surname == null || surname.isEmpty()) && (patronymic == null || patronymic.isEmpty())){
            throw new IllegalArgumentException("Поле не должно быть пустым");
        }this.name = name;
        this.surname = surname;
        this.patronymic = patronymic;

    }

    @Override
    public String toString() {
        String result = "";
        if (surname != null) {
            result += surname + " ";
        }
        if (name != null) {
            result += name;
        }
        if (patronymic != null) {
            result += patronymic;
        }
        return result;
    }


    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getPatronymic() {
        return patronymic;
    }
}
