public class Car {
    private boolean isOn;
    private int speed;
    private int gear;
    private String direction;

    //construtor com atributos inicializados
    public Car(){
        this.isOn = false;
        this.speed = 0;
        this.gear = 0;
        this.direction = "Front";
    }

    //getters
    public boolean getIsOn(){
        return isOn;
    }

    public int getSpeed(){
        return speed;
    }

    public int getGear(){
        return gear;
    }

    public String getDirection(){
        return direction;
    }

    //setter com validação
    public void setGear(int gear){
        if(gear < 0 || gear > 6){
            throw new IllegalArgumentException("Marcha invalida");
        }
        this.gear = gear;
    }

    //função para acelerar
    public void speedUp(){
        if(this.isOn == false) throw new IllegalArgumentException("O carro está desligado"); //carro desligado não acelera
        else if(this.speed >= 120){
            System.out.println("O carro está na velocidade maxima"); return; //para codigo em 120
        }
        this.speed +=1;
        System.out.println(this.speed + "KM/H");
        gearUpdate(); //chama a função para alterar marcha
        
    }
    //função para desacelerar
    public void speedDown(){
        if(this.speed <= 0){
            System.out.println("O carro está na velocidade minima"); return;
        }
        this.speed -=1;
        System.out.println(this.speed + "KM/H");
        gearUpdate();
    }

    //função de trocar marcha
    private void gearUpdate(){
        int newGear = 0;
        if(this.speed == 0) newGear = 0;
        else if(this.speed <= 20) newGear = 1;
        else if(this.speed <= 40) newGear = 2;
        else if(this.speed <= 60) newGear = 3;
        else if(this.speed <= 80) newGear = 4;
        else if(this.speed <= 100) newGear = 5;
        else if(this.speed <= 120) newGear = 6;

        if(newGear != this.gear){ //verifica se a nova marcha é igual a this.gear
            this.gear = newGear;
            System.out.println("Marcha trocada: " + this.gear);
        }
    }

    //função para ligar o carro
    public void turnOn(){
        if(this.isOn == false){
            this.isOn = true;
            System.out.println("O carro está ligado");
        }
    }

    //função para desligar o carro
    public void turnOff(){
        if(this.speed > 0 || this.gear != 0){
            System.out.println("Desce a velocidade até 0 e coloca a marcha no ponto morto antes de desligar"); return;//para se as condições não foram atendidas
        }
        if(this.isOn == true){
            System.out.println("O carro está desligado");
            this.isOn = false;
        }
    }

    //função virar a esquerda
    public void turnLeft(){
        if(this.speed < 1){
            System.out.println("Está indo devagar demais para poder virar"); return;
        }
        else if (this.speed > 40){
            System.out.println("Vai mais devagar para poder virar o carro!"); return; //não executa caso a condição não for atendida, sem parar o codigo
        }
        System.out.println("Virando à esquerda");
        this.direction = "Esquerda";
        }
    //função virar a direita
    public void turnRight(){
        if(this.speed < 1){
            System.out.println("Está indo devagar demais para poder virar"); return;
        }
        else if (this.speed > 40){
            System.out.println("Vai mais devagar para poder virar o carro!"); return; //não executa caso a condição não for atendida, sem parar o codigo
        }
        System.out.println("Virando à direita");
        this.direction = "Direita";
    }
}
