public class Gameend {

    private String winMessage;
    private String loseMessage;

    public Gameend(String winMessage, String loseMessage) {
        this.winMessage = winMessage;
        this.loseMessage = loseMessage;
    }

    public void displayResult(boolean victory) {
        if (victory) {
            System.out.println(winMessage);
        } else {
            System.out.println(loseMessage);
        }
    }
}