package State_Design_Pattern;

public class WithoutDesignPattern {

    private String playerState = "STOPPED";

    public void pressPlay(){
        switch(playerState){
            case "STOPPED":
                System.out.println("player is now playing");
                playerState = "PLAYING";
                break;
            case "PLAYING":
                System.out.println("player has paused");
                playerState = "PAUSED";
                break;

            case "PAUSED":
                System.out.println("player has resumed");
                playerState = "PLAYING";
                break;
        }
    }

    public static void main(String[] args) {
        WithoutDesignPattern demo = new WithoutDesignPattern();
        demo.pressPlay();
        demo.pressPlay();
        demo.pressPlay();
    }
}

