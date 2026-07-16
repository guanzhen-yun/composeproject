package com.test.helloworldcompose;


import org.junit.Test;

public class ExampleUnitTest {
    private static int count = 1;
//    private static final Object lock = new Object();
    private static volatile boolean isFirst = true;

    private static int i = -1;
    private static boolean flag = false;
    private static Bean bean = new Bean();

    static Thread thread1 = new Thread(new Runnable() {
        @Override
        public void run() {
            while (count <= 5) {
//                if (isFirst) {
                bean.first();
//                }
            }
        }
    });

    static Thread thread2 = new Thread(new Runnable() {
        @Override
        public void run() {
            while (count <= 5) {
//                if (!isFirst) {
                bean.second();
//                }
            }
        }
    });

    static Thread thread3 = new Thread(new Runnable() {
        @Override
        public void run() {
            i++;
            count = 0;
            flag = true;
        }
    });

//    Thread thread4 = new Thread(new Runnable() {
//        @Override
//        public void run() {
//            i = 1;
//        }
//    });

    static Thread thread5 = new Thread(new Runnable() {
        @Override
        public void run() {
            if (flag) {
                System.out.println("Thread 5: " + (i + 5));
            }
        }
    });

    static class Bean {
        private synchronized void first() {
            if (count % 2 == 1) {
                System.out.println("Thread 1: " + count++);
                System.out.println("Thread 1: notify");
                isFirst = false;
                notify();
            } else {
                try {
                    System.out.println("Thread 1: wait");
                    wait(); } catch (InterruptedException e) {}
            }
        }

        private synchronized void second() {
            if (count % 2 == 0) {
                System.out.println("Thread 2: " + count++);
                System.out.println("Thread 2: notify");
                isFirst = true;
                notify();
            } else {
                try {
                    System.out.println("Thread 2: wait");
                    wait(); } catch (InterruptedException e) {}
            }
        }
    }





    @Test
    public void main() {
        System.out.println("---------------------------------------------");
//        thread1.start();
//        System.out.println("++++++++++");
//        thread2.start();

//        thread4.start();

    }

        private static final Object lock = new Object();
        private static int state = 0;

        public static void main(String[] args) {
            new Thread(() -> print("A", 0)).start();
            new Thread(() -> print("B", 1)).start();
            new Thread(() -> print("C", 2)).start();

//            thread1.start();
//            thread2.start();
        }

        private static void print(String str, int targetState) {
            System.out.println("print" + targetState);
            synchronized (lock) {
                for (int i = 0; i < 5; i++) { // 打印5轮
                    System.out.println(i + "," + targetState);
                    while (state % 3 != targetState) {
                        try {
                            System.out.println(targetState + "wait");
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println(str);
                    state++;
                    lock.notifyAll();
                }
            }
        }
}
