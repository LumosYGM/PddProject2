package com.PddBackend;

public class Main {
    public static void main(String[] args) {
        // 1. 实例化PddService
        PddService service = new PddService();

        System.out.println("=== 拼多多后端启动 ===");
        System.out.println();

        // 2. 测试价格查询
        System.out.println("1. 价格查询测试：");
        System.out.println("小米14价格：¥" + service.getPrice("小米14"));
        System.out.println("不存在的商品价格：" + service.getPrice("电脑"));
        System.out.println();

        // 3. 测试添加到购物车
        System.out.println("2. 添加购物车测试：");
        System.out.println("添加小米14： " + service.addCart("小米14", 2));
        System.out.println("添加AirPods： " + service.addCart("AirPods", 1));
        System.out.println("添加快充线： " + service.addCart("快充线", 3));
        System.out.println("添加不存在的商品： " + service.addCart("平板", 1));
        System.out.println("添加无效数量： " + service.addCart("充电宝", 0));
        System.out.println();

        // 4. 查看购物车
        System.out.println("3. 购物车状态：");
        System.out.println("商品种类：" + service.getCartItemCount());
        System.out.println("商品总数：" + service.getTotalQuantity());
        System.out.println("总价：¥" + service.calcTotal());
        System.out.println();

        // 5. 下单
        System.out.println("4. 下单测试：");
        System.out.println(service.order());
        System.out.println();

        // 6. 第二次添加和下单车测试
        System.out.println("5. 第二次购物测试：");
        service.addCart("苹果15", 1);
        service.addCart("红米K80", 2);
        service.addCart("无线耳机", 1);
        System.out.println("商品种类：" + service.getCartItemCount());
        System.out.println("商品总数：" + service.getTotalQuantity());
        System.out.println("总价：¥" + service.calcTotal());
        System.out.println();
        System.out.println(service.order());
        System.out.println();

        // 7. 测试空购物车下单
        System.out.println("6. 空购物车测试：");
        System.out.println(service.order());
        System.out.println();

        System.out.println("=== 测试完成 ===");
    }
}
