class MediaFile{
    String filename;
    double filesize;

    MediaFile(String name,double size){
        filename = name;
        filesize = size;

    }
}

class AudioFile extends MediaFile{
    String Format;

    AudioFile(String name,double size,String f){
        super(name,size);
        Format = f;
    }
    void display(){
        System.out.println("Audio File: " + filename);
        System.out.println("File Size: " + filesize);
        System.out.println("Format: " + Format);
    }
}
class VideoFile extends MediaFile{
    String Resoluction;

    VideoFile(String name,double size,String r){
        super(name,size);
        Resoluction = r;
    }
    void display(){
        System.out.println("Video File: " + filename);
        System.out.println("File Size: " + filesize);
        System.out.println("Format: " + Resoluction);
    }
}


public class temp
 {
    public static void main(String[] args) {
        
        AudioFile a = new AudioFile("Mysong.mp3", 5.9, "mp3") ; 
        VideoFile v = new VideoFile("Your video", 0.6, "750p");

        a.display();
        v.display();
    }
}
