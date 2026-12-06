package com.domain.scheduler;

import java.sql.Date;
import java.text.SimpleDateFormat;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
// @EnableAsync /
public class MySchedulerTask {

    // Fixed delay jalan ketika task sebelumnya selesai, baru task berikutnya dijalankan
    // @Scheduled(fixedDelay = 1000, initialDelay = 2000)
    // public void myFirstTask() {
    //     SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    //     System.out.println("Task executed at "+fmt.format(new Date(System.currentTimeMillis())));
    // }

    // Fixed rate jalan setiap interval waktu tertentu, tidak peduli task sebelumnya selesai atau belum
    // @Async 
    // @Scheduled(fixedRate = 1000)
    // public void myFirstTask() throws InterruptedException {
    //     SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    //     System.out.println("Task executed at "+fmt.format(new Date(System.currentTimeMillis())));
    //     Thread.sleep(10000); // Simulate a long-running task
    // }

    // Cron expression jalan sesuai dengan waktu yang ditentukan
     @Scheduled(cron = "0 * * ? * *") // Run every minute at the 0th second 
    public void myFirstTask() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("Task executed at "+fmt.format(new Date(System.currentTimeMillis())));
    }
}
