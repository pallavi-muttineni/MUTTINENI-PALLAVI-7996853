class Exercise26{
    public static void main(String args[]){
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        t1.start();
        t2.start();
        System.out.println("Main thread finished");
    }
}
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.println(getName() + "is running - Count:" + i);
        }
    }
}