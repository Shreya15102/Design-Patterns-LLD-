package State_Design_Pattern;

public class MusicPlayer {

    private PlayerState state;

    public MusicPlayer() {
        this.state = new StoppedState();
    }

    public void setState(PlayerState state){
       this.state = state;
    }

    public void play(){
        this.state.pressPlay(this);
    }


}
