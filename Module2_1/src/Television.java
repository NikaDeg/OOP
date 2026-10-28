public class Television {
    private int chanel;
    private boolean state;

    public Television() {
        chanel = 0;
        state = false;
    }
    public int getChannel(){
        return chanel;
    }
    public void setChannel(int i){
        if (chanel >= 10){
            chanel = 1;
        } else {
            chanel = i;
        }
    }

    public boolean isOn() {
        return state;
    }

    public void pressOnOff(){
        state = !state;
    }
}
