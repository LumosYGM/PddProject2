package com.PddBackend;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new java.net.InetSocketAddress(8080), 0);

        // 访问首页，返回 Pdd.html
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                File html = new File("web/Pdd.html");
                byte[] data = Files.readAllBytes(Paths.get(html.getAbsolutePath()));

                exchange.getResponseHeaders().add("Content-Type", "text/html;charset=utf-8");
                exchange.sendResponseHeaders(200, data.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(data);
                }
            }
        });

        // 前端调用的接口
        server.createContext("/api/runPdd", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                // 这里是你的购物车逻辑
                PddService service = new PddService();
                service.addCart("苹果15", 1);
                service.addCart("红米K80", 2);
                service.addCart("无线耳机", 1);

                String info = "商品种类：" + service.getCartItemCount() + "\n";
                info += "商品总数：" + service.getTotalQuantity() + "\n";
                info += "总价：¥" + service.calcTotal() + "\n";
                info += "下单结果：" + service.order();

                byte[] res = info.getBytes();
                exchange.getResponseHeaders().add("Content-Type", "text/plain;charset=utf-8");
                exchange.sendResponseHeaders(200, res.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(res);
                }
            }
        });

        server.start();
        System.out.println("✅ 服务器启动成功：http://localhost:8080");
    }
}