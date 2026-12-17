package app;

import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws Exception {
        Calculator calc = new Calculator();
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", exchange -> {
            String text = "Calculator app is running\n"
                    + "10 + 5 = " + calc.add(10, 5) + "\n"
                    + "10 - 5 = " + calc.subtract(10, 5) + "\n"
                    + "10 * 5 = " + calc.multiply(10, 5) + "\n"
                    + "10 / 5 = " + calc.divide(10, 5) + "\n";
            byte[] body = text.getBytes();
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(body);
            }
        });
        server.start();
        System.out.println("Server started on port 8080");
    }
}
