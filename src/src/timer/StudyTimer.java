package timer;

public class StudyTimer {
    private long startTime;
    private long totalTime;
    private boolean running;

    public void start(){
        if(!running){
            startTime =System.currentTimeMillis();
            running=true;
        }
    }
    public void pause(){
        if(running){
            totalTime+=System.currentTimeMillis()- startTime;
            running=false;
        }
    }

    public void reset(){
        startTime = 0;
        totalTime = 0;
        running = false;
    }

    public long getElapsedTime(){
        if(running){
            return totalTime+(System.currentTimeMillis() - startTime);
        }
        return totalTime;
    }

}
