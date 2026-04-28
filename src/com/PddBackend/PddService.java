package com.PddBackend;
import java.util.HashMap;
import java.util.Map;
public class PddService {
    private static final Map<String, Double> goods = new HashMap<>();

    static {
        goods.put("苹果15", 5999.0);
        goods.put("小米14", 3999.0);
        goods.put("AirPods", 999.0);
        goods.put("充电宝", 89.0);
        goods.put("红米K80", 2499.0);
        goods.put("无线耳机", 199.0);
        goods.put("快充线", 29.9);
    }

    private final Map<String, Integer> cart = new HashMap<>();

    public double getPrice(String name) {
        return goods.getOrDefault(name, -1.0);
    }

    public String addCart(String name, int num) {
        if (!goods.containsKey(name)) {
            return "商品不存在";
        }
        if (num <= 0) {
            return "数量错误";
        }
        cart.put(name, cart.getOrDefault(name, 0) + num);
        return "加入成功";
    }

    public double calcTotal() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            total += goods.get(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    public String order() {
        if (cart.isEmpty()) {
            return "购物车为空，下单失败";
        }
        double total = calcTotal();
        cart.clear();
        return "下单成功，应付金额：" + total + "元";
    }
}
