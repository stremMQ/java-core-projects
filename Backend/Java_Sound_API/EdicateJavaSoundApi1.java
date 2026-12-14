package by.anezyco;
import javax.sound.sampled.*;

public class App {
    public static void main(String[] args) {

        System.out.println("Список всех микшеров:");

        Mixer.Info[] AllMixers = AudioSystem.getMixerInfo();
        for(Mixer.Info Mixer : AllMixers){
            System.out.println(Mixer);
        }

        System.out.println(" ");

        System.out.println("Выбраный микшер из спика в данном случае 0:");

        Mixer mixer = AudioSystem.getMixer(AllMixers[0]);
        System.out.println(mixer);

        System.out.println(" ");

        AudioFormat format = new AudioFormat(44100,16,2,true,false);
        System.out.println("Список всех линий/портов входа выбраного микшера:");
//        new DataLine.Info(TargetDataLine.class, format)
        Line.Info[] targetLines = mixer.getTargetLineInfo();

        for(Line.Info targetline : targetLines){
            System.out.println(targetline);
        }

        System.out.println(" ");

        System.out.println("Список всех линий/портов выхода выбраного микшера:");
        Line.Info[] sourseLines = mixer.getSourceLineInfo();
        for(Line.Info sourceline : sourseLines){
            System.out.println(sourceline);
        }

//        SourceDataLine line;
//        try {
//            line = (SourceDataLine) mixer.getLine(sourseLines[0]);
//            line.open(format);
//            line.start();
//        } catch(LineUnavailableException error){
//            return;
//        }


        
    }
}
