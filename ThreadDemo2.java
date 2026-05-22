class AlphabetThread implements Runnable{
    public void run(){
        for(char ch = 'A'; ch <= 'Z'; ch++){
            System.out.println(ch);
        }
    }
}
public class ThreadDemo2{
    public static void main(String[] args) {
        Thread at = new Thread(new AlphabetThread());
        at.start();
    }
}
