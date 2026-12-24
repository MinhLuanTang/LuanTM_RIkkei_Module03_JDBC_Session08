import java.util.ArrayList;

class Animals {
    private String name;
    private int age;

    public Animals(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            System.out.println("Loi: Ten dong vat khong duoc de trong!");
            this.name = "Chua dat ten";
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Loi: Tuoi dong vat khong duoc am!");
            this.age = 0;
        }
    }

    public String makeSound() {
        return "Some generic sound";
    }

    public void displayInfo() {
        System.out.println("Ten: " + name + " | Tuoi: " + age);
    }
}

class Dog extends Animals {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age); // Goi constructor cua lop cha Animals
        setBreed(breed);
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        if (breed != null && !breed.trim().isEmpty()) {
            this.breed = breed.trim();
        } else {
            this.breed = "Khong ro giong";
        }
    }

    @Override
    public String makeSound() {
        return "Woof Woof";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Giong cho: " + breed);
    }
}

class Cat extends Animals {
    private String furColor;

    public Cat(String name, int age, String furColor) {
        super(name, age); // Goi constructor cua lop cha Animals
        setFurColor(furColor);
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        if (furColor != null && !furColor.trim().isEmpty()) {
            this.furColor = furColor.trim();
        } else {
            this.furColor = "Khong ro mau long";
        }
    }

    @Override
    public String makeSound() {
        return "Meow Meow";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mau long: " + furColor);
    }
}

public class CoBan1 {
    public static void main(String[] args) {
        ArrayList<Animals> danhSach = new ArrayList<>();

        danhSach.add(new Dog("Buddy", 3, "Golden Retriever"));
        danhSach.add(new Cat("Mimi", 2, "Trang muop"));
        danhSach.add(new Dog("Max", 5, "Husky"));

        danhSach.add(new Cat("", -1, "Den"));

        System.out.println("\n=== DANH SACH DONG VAT ===");
        for (int i = 0; i < danhSach.size(); i++) {
            Animals conVat = danhSach.get(i);
            conVat.displayInfo();
            System.out.println("Tieng keu: " + conVat.makeSound());
            System.out.println("---------------------------");
        }
    }
}