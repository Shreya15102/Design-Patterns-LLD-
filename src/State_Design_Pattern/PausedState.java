package State_Design_Pattern;

public class PausedState implements PlayerState{
    @Override
    public void pressPlay(MusicPlayer player){
        System.out.println("Resuming PLAYING");
        player.setState(new PlayingState());
    }

}
