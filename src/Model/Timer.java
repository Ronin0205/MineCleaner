package Model;

import java.time.Duration;
import java.time.Instant;

public class Timer{

    private Instant startTime;
    private Duration elapsedTime;
    private boolean running;

    public Timer(){
        this.elapsedTime = Duration.ZERO;
        this.running = false;
    }

    public void start(){
        if (!running){
            startTime = Instant.now();
            running = true;
        }
    }

    public void pause(){
        if(running){
            elapsedTime = elapsedTime.plus(Duration.between(startTime,Instant.now()));
            running = false;
        }
    }

    public void reset(){
        running = false;
        elapsedTime = Duration.ZERO;
    }

    public long getElapsedSeconds(){
        if (running){
            return elapsedTime.plus(Duration.between(startTime,Instant.now())).getSeconds();
        }
        else {
            return elapsedTime.getSeconds();
        }
    }

    public boolean isRunning(){
        return running;
    }

}
