package org.example.ThreadLesson;

public class ThreadMain {
    public void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();

        MyThread myThread2 = new MyThread();
        myThread2.start();
    }
}
