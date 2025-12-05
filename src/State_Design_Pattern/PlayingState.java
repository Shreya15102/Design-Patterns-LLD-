package State_Design_Pattern;

public class PlayingState implements PlayerState{

    @Override
    public void pressPlay(MusicPlayer player){
        System.out.println("Player is PAUSED");
        player.setState(new PausedState());
    }
}
