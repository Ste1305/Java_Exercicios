public class App {
    public static void main(String[] args) throws Exception {
        Car carro1 = new Car();
        carro1.turnOn();
        for(int i = 0; i < 130; i++){
            carro1.speedUp();
        }
        for(int i = 0; i < 86; i++){
            carro1.speedDown();
        }
        carro1.turnLeft();
        carro1.turnRight();
        carro1.turnOff();
        for(int i = 0; i < 34; i++){
            carro1.speedDown();
        }
        carro1.turnOff();
    }
}
