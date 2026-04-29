package com.PddBackend;
import org.junit.Test;
import static org.junit.Assert.*;
public class PddTest {
    private PddService p = new PddService();

    @Test
    public void testPrice() {
        assertEquals(2499.0, p.getPrice("红米K80"), 0.01);
        assertEquals(-1.0, p.getPrice("电脑"), 0.01);
    }

    @Test
    public void testCart() {
        assertEquals("加入成功", p.addCart("无线耳机", 1));
        assertEquals("商品不存在", p.addCart("平板", 1));
    }

    @Test
    public void testOrder() {
        p.addCart("快充线", 3);
        assertTrue(p.order().contains("下单成功"));
    }
}