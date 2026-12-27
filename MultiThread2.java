
class MultiThread2 extends Thread {

    public void run() {

        System.out.println("Thread name: " + Thread.currentThread().getName());

    }

    public static void main(String args[]) {

        MultiThread2 t1 = new MultiThread2();
        MultiThread2 t2 = new MultiThread2();

        t1.start();
        t2.start();

    }
}
