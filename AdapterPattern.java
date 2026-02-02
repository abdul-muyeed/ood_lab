public class AdapterPattern {
    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "beyond the horizon.mp3");
        audioPlayer.play("mp4", "alone.mp4");
        audioPlayer.play("vlc", "far far away.vlc");
        audioPlayer.play("avi", "mind me.avi");
    }
}

interface MediaPlayer {
    void play(String audioType, String fileName);
}
interface AdvanceMediaPlayer{
    void playVlc(String fileName);
    void playMp4(String fileName);
}

class VlcPlayer implements AdvanceMediaPlayer{
    public void playVlc(String fileName){
        System.out.println("playing vlc: "+fileName);
    }
    public void playMp4(String fileName){

    }
}
class Mp4Player implements AdvanceMediaPlayer{
    public void playMp4(String fileName){
        System.out.println("playing mp4: "+fileName);
    }
    public void playVlc(String fileName){

    }
}

class MediaAdapter implements MediaPlayer {
    AdvanceMediaPlayer advanceMediaPlayer;
    public MediaAdapter(String audioType){
        if(audioType.equalsIgnoreCase("vlc")){
            advanceMediaPlayer = new VlcPlayer();
        }else if(audioType.equalsIgnoreCase("mp4")){
            advanceMediaPlayer = new Mp4Player();
        }
    }
    public void play(String audioType, String fileName){
        if(audioType.equalsIgnoreCase("vlc")){
            advanceMediaPlayer.playVlc(fileName);
        }else if(audioType.equalsIgnoreCase("mp4")){
            advanceMediaPlayer.playMp4(fileName);
        }
    }
}

class AudioPlayer implements MediaPlayer {
    public void play(String audioType, String fileName){
        if(audioType.equalsIgnoreCase("mp3")){
            System.out.println("playing mp3: "+fileName);
        }else if(audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")){
            MediaAdapter mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        }else{
            System.out.println("invalid file type: " + fileName);
        }
    }
}