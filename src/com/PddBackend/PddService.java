package com.PddBackend;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class PddService {
    private static final Map<String, BigDecimal> goods = new HashMap<>();

    static {
        goods.put("苹果15", new BigDecimal("5999.00"));
        goods.put("小米14", new BigDecimal("3999.00"));
        goods.put("AirPods", new BigDecimal("999.00"));
        goods.put("充电宝", new BigDecimal("89.00"));
        goods.put("红米K80", new BigDecimal("2499.00"));
        goods.put("无线耳机", new BigDecimal("199.00"));
        goods.put("快充线", new BigDecimal("29.90"));
    }

    private final Map<String, Integer> cart = new HashMap<>();

    // 获取商品价格（返回double保持兼容性）
    public double getPrice(String name) {
        BigDecimal price = goods.get(name);
        return price != null ? price.doubleValue() : -1.0;
    }

    // 添加到购物车
    public String addCart(String name, int num) {
        // 检查商品是否存在
        if (!goods.containsKey(name)) {
            return "商品不存在";
        }
        // 检查数量是否合法
        if (num <= 0) {
            return "数量错误";
        }
        // 添加到购物车（累加数量）
        cart.put(name, cart.getOrDefault(name, 0) + num);
        return "加入成功";
    }

    // 计算总价
    public double calcTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            BigDecimal price = goods.get(entry.getKey());
            BigDecimal quantity = BigDecimal.valueOf(entry.getValue());
            total = total.add(price.multiply(quantity));
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    // 下单
    public String order() {
        if (cart.isEmpty()) {
            return "购物车为空，下单失败";
        }
        double total = calcTotal();
        // 显示订单明细
        StringBuilder orderDetail = new StringBuilder();
        orderDetail.append("下单成功，订单详情：\n");
        orderDetail.append("-------------------\n");

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            BigDecimal price = goods.get(entry.getKey());
            BigDecimal subtotal = price.multiply(BigDecimal.valueOf(entry.getValue()));
            orderDetail.append(String.format("%-12s ×%d  ¥%.2f\n",
                    entry.getKey(), entry.getValue(), subtotal));
        }

        orderDetail.append("-------------------\n");
        orderDetail.append(String.format("应付金额：¥%.2f元", total));

        cart.clear(); // 清空购物车
        return orderDetail.toString();
    }

    // 查看购物车
    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("购物车为空");
            return;
        }
        System.out.println("购物车内容：");
        System.out.println("-------------------");
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            System.out.printf("%-12s ×%d\n", entry.getKey(), entry.getValue());
        }
        System.out.println("-------------------");
    }

    // 获取购物车商品种类数
    public int getCartItemCount() {
        return cart.size();
    }

    // 获取购物车总商品数量
    public int getTotalQuantity() {
        int total = 0;
        for (int quantity : cart.values()) {
            total += quantity;
        }
        return total;
    }
}