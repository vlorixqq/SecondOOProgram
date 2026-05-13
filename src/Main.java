public class Main {
    public static void main(String[] args) {

        //об'єкт класу Box
        Box myBox = new Box();

        //метод для заповнення даних
        myBox.createBox(10, 25.5, 'r');

        //відповідь в консоль
        System.out.println("коробку зробив");
        System.out.println("ємність: " + myBox.capacity);
    }
}