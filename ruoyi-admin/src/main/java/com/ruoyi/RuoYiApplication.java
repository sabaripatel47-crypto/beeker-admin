package com.ruoyi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * 启动程序
 * 
 * @author ruoyi
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class RuoYiApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("__________               __                 \n" +
                "\\______   \\ ____   ____ |  | __ ___________ \n" +
                " |    |  _// __ \\_/ __ \\|  |/ // __ \\_  __ \\\n" +
                " |    |   \\  ___/\\  ___/|    <\\  ___/|  | \\/\n" +
                " |______  /\\___  >\\___  >__|_ \\\\___  >__|   \n" +
                "        \\/     \\/     \\/     \\/    \\/       ");
    }
}
