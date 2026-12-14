package org.firstinspires.ftc.teamcode.subsystems;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.InputStream;
import java.io.OutputStream;


public class limelightProxy {
    private static boolean started = false;
    private static final String LL_IP = "172.29.0.1";

    public static synchronized void start() {
        if (started) return;
        started = true;

        forward(5800);
        forward(5801);
        forward(5802);
        forward(5805);
    }

    private static void forward(int port) {
        Thread server = new Thread(() -> {
            try (ServerSocket listener = new ServerSocket(port)) {

                while (true) {
                    Socket client = listener.accept();

                    new Thread(() -> {
                        try (Socket browser = client;
                             Socket camera = new Socket(LL_IP, port)) {

                            Thread upload = new Thread(() ->
                                    transfer(browser, camera));

                            upload.start();
                            transfer(camera, browser);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        server.setDaemon(true);
        server.start();
    }

    private static void transfer(Socket from, Socket to) {
        try {
            InputStream in = from.getInputStream();
            OutputStream out = to.getOutputStream();

            byte[] buffer = new byte[8192];
            int length;

            while ((length = in.read(buffer)) != -1) {
                out.write(buffer, 0, length);
                out.flush();
            }
        } catch (Exception ignored) {
        } finally {
            try { from.close(); } catch (Exception ignored) {}
            try { to.close(); } catch (Exception ignored) {}
        }
    }
}