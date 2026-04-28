package com.PddBackend;

public class Main {
    public static void main(String[] args) {
        // 1. 实例化PddService
        PddService service = new PddService();

        System.out.println("=== 拼多多后端启动 ===");

        // 2. 调用方法
        System.out.println("商品价格：" + service.getPrice("小米14"));
        // 方法名改成addCart，和PddService里的定义一致
        System.out.println("添加购物车结果：" + service.addCart("小米14", 2));
        System.out.println("总价：" + service.calcTotal());
        System.out.println(service.order());
    }
}
