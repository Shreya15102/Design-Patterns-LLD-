package State_Design_Pattern;

public class StoppedState implements PlayerState{

    @Override
    public void pressPlay(MusicPlayer player){
        System.out.println("Player is now PLAYING");
        player.setState(new PlayingState());
    }

}
