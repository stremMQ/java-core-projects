package by.anezyco;

import javax.sound.sampled.*;

public class testSound {
    public static void main(String[] args){
        AudioFormat format = new AudioFormat(44100, 16, 2, true, false);
        DataLine.Info info1 = new DataLine.Info(SourceDataLine.class, format);
        DataLine.Info info2 = new DataLine.Info(TargetDataLine.class, format);

        //список всех микшеров
        Mixer.Info[] mixers = AudioSystem.getMixerInfo();

        //просмотр микшеров которые имеют определенные порты
        int cnt = 0;
//        for (Mixer.Info mixer : mixers){
//            Mixer getMixer = AudioSystem.getMixer(mixer);
//            Line.Info[] linesSource = getMixer.getSourceLineInfo(info1);
//
//            if (linesSource.length > 0){
//                System.out.println(cnt + "подходящий микшер: " + mixer);
//                cnt ++;
//            }
//
//            System.out.println(" ");
//
//            Line.Info[] linesTarget = getMixer.getTargetLineInfo(info2);
//            if (linesTarget.length > 0){
//                System.out.println(cnt +"подходящий микшер: " + mixer);
//                cnt ++;
//            }
//        }

        System.out.println(" ");

        cnt = 0;
        for (Mixer.Info mixerN : mixers){
            Mixer m = AudioSystem.getMixer(mixerN);
            Line.Info[] l = m.getSourceLineInfo(info1);
            if (l.length > 0){
                System.out.println(cnt + "" + mixerN);
            }
            cnt ++;
        }
        try {
            // выбор микшера, в моем случае динамики джостика
            Mixer.Info mic = mixers[10];
            System.out.println(mic);

            //получение этого микшера
            Mixer microfon = AudioSystem.getMixer(mic);

            //получение лини выходных данных
            SourceDataLine line = (SourceDataLine) microfon.getLine(info1);

            line.open();
            System.out.println("Линия открыта " + mic);
            line.start();

            //получение порта ввода данных, в данном случае порт драйвера микрофона системы
            // то есть звук записывается с микрофона который указан в системе
            //в моем случае на данный момент это виртуальный микшер который записывает системный звук
            TargetDataLine port = AudioSystem.getTargetDataLine(format);

            port.open(format);
            port.start();


            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = port.read(buffer, 0, buffer.length)) > 0){
                line.write(buffer, 0, bytesRead);
            }

        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }
}
