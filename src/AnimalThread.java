public class AnimalThread implements Runnable {
    //Ссылка на объект потока
    Thread thread;

    public AnimalThread (int W) {
// Создание объекта потока
        switch(W){
            case 1:
                Thread thread1 = new Thread(this, " Заяц ");
                thread1.setPriority(Thread. NORM_PRIORITY);
                thread1.start();
            break;
            case 2:
                Thread thread2 = new Thread(this, " Черепаха ");

                thread2.setPriority(Thread. NORM_PRIORITY);
// Запуск потока
                thread2.start();
            break;
//thread.setPriority(Thread. MAX_PRIORITY);
// thread.setPriority(Thread. MIN_PRIORITY);
// thread.setPriority(Thread. NORM_PRIORITY);
        }}

    public Thread getThread() {
        return thread;
    }

    @Override
    public void run () {
        try {
            System.out.println("Дочерний поток запущен");
            int q = 0;
            Thread.sleep(1000);

            while (q < 50) {
                switch (q) {
                    case 100000:
                        Thread.sleep(10000);
                        System.out.println("Поток приостановлен");

                    /*case 9000:
                        AnimalThread animalThread = new AnimalThread(1);

                        animalThread.run();
                        Thread.sleep(20000);*/
                }
                q++;
                System.out.println(Thread.currentThread().getName() + q);
            }

        }catch (InterruptedException e) {

        }
    }}
