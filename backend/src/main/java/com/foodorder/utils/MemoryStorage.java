package com.foodorder.utils;

import com.foodorder.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class MemoryStorage {

    private final ConcurrentHashMap<Long, User> userMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Merchant> merchantMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Dish> dishMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, CartItem> cartItemMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Order> orderMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, OrderItem> orderItemMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Delivery> deliveryMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Address> addressMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Complaint> complaintMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Deliveryman> deliverymanMap = new ConcurrentHashMap<>();

    private final AtomicLong userIdGenerator = new AtomicLong(1);
    private final AtomicLong merchantIdGenerator = new AtomicLong(1);
    private final AtomicLong dishIdGenerator = new AtomicLong(1);
    private final AtomicLong cartItemIdGenerator = new AtomicLong(1);
    private final AtomicLong orderIdGenerator = new AtomicLong(1);
    private final AtomicLong orderItemIdGenerator = new AtomicLong(1);
    private final AtomicLong deliveryIdGenerator = new AtomicLong(1);
    private final AtomicLong addressIdGenerator = new AtomicLong(1);
    private final AtomicLong complaintIdGenerator = new AtomicLong(1);
    private final AtomicLong deliverymanIdGenerator = new AtomicLong(1);

    @Autowired
    private PasswordEncoder passwordEncoder;

    public MemoryStorage() {
    }

    @PostConstruct
    public void init() {
        initData();
    }

    private void initData() {
        String encodedPassword = passwordEncoder.encode("123456");
        
        User admin = new User();
        admin.setId(userIdGenerator.getAndIncrement());
        admin.setPhone("13800138000");
        admin.setPassword(encodedPassword);
        admin.setNickname("平台管理员");
        admin.setRole("ADMIN");
        admin.setStatus(1);
        userMap.put(admin.getId(), admin);

        User merchant1 = new User();
        merchant1.setId(userIdGenerator.getAndIncrement());
        merchant1.setPhone("13800138001");
        merchant1.setPassword(encodedPassword);
        merchant1.setNickname("美食餐厅老板");
        merchant1.setRole("MERCHANT");
        merchant1.setStatus(1);
        userMap.put(merchant1.getId(), merchant1);

        User merchant2 = new User();
        merchant2.setId(userIdGenerator.getAndIncrement());
        merchant2.setPhone("13800138002");
        merchant2.setPassword(encodedPassword);
        merchant2.setNickname("快餐小店老板");
        merchant2.setRole("MERCHANT");
        merchant2.setStatus(1);
        userMap.put(merchant2.getId(), merchant2);

        User user1 = new User();
        user1.setId(userIdGenerator.getAndIncrement());
        user1.setPhone("13800138005");
        user1.setPassword(encodedPassword);
        user1.setNickname("普通用户");
        user1.setRole("USER");
        user1.setStatus(1);
        userMap.put(user1.getId(), user1);

        Merchant m1 = new Merchant();
        m1.setId(merchantIdGenerator.getAndIncrement());
        m1.setName("美食餐厅");
        m1.setBusinessLicense("LS2024001");
        m1.setContactName("张三");
        m1.setContactPhone("13800138001");
        m1.setAddress("北京市朝阳区");
        m1.setDescription("提供各类美食");
        m1.setDeliveryFee(new BigDecimal("5.00"));
        m1.setStatus(1);
        m1.setUserId(merchant1.getId());
        merchantMap.put(m1.getId(), m1);

        Merchant m2 = new Merchant();
        m2.setId(merchantIdGenerator.getAndIncrement());
        m2.setName("快餐小店");
        m2.setBusinessLicense("LS2024002");
        m2.setContactName("李四");
        m2.setContactPhone("13800138002");
        m2.setAddress("北京市海淀区");
        m2.setDescription("快捷美味");
        m2.setDeliveryFee(new BigDecimal("3.00"));
        m2.setStatus(1);
        m2.setUserId(merchant2.getId());
        merchantMap.put(m2.getId(), m2);

        Dish d1 = new Dish();
        d1.setId(dishIdGenerator.getAndIncrement());
        d1.setMerchantId(1L);
        d1.setName("红烧肉");
        d1.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=delicious%20braised%20pork%20belly%20chinese%20cuisine&image_size=square");
        d1.setPrice(new BigDecimal("38.00"));
        d1.setCategory("热菜");
        d1.setMonthlySales(120);
        d1.setStock(50);
        d1.setDescription("肥而不腻");
        d1.setStatus(1);
        dishMap.put(d1.getId(), d1);

        Dish d2 = new Dish();
        d2.setId(dishIdGenerator.getAndIncrement());
        d2.setMerchantId(1L);
        d2.setName("宫保鸡丁");
        d2.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=kung%20pao%20chicken%20chinese%20dish&image_size=square");
        d2.setPrice(new BigDecimal("28.00"));
        d2.setCategory("热菜");
        d2.setMonthlySales(80);
        d2.setStock(40);
        d2.setDescription("香辣可口");
        d2.setStatus(1);
        dishMap.put(d2.getId(), d2);

        Dish d3 = new Dish();
        d3.setId(dishIdGenerator.getAndIncrement());
        d3.setMerchantId(1L);
        d3.setName("清蒸鲈鱼");
        d3.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20sea%20bass%20chinese%20cuisine&image_size=square");
        d3.setPrice(new BigDecimal("48.00"));
        d3.setCategory("海鲜");
        d3.setMonthlySales(60);
        d3.setStock(30);
        d3.setDescription("鲜嫩爽滑");
        d3.setStatus(1);
        dishMap.put(d3.getId(), d3);

        Dish d4 = new Dish();
        d4.setId(dishIdGenerator.getAndIncrement());
        d4.setMerchantId(1L);
        d4.setName("凉拌黄瓜");
        d4.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cold%20cucumber%20salad%20chinese%20appetizer&image_size=square");
        d4.setPrice(new BigDecimal("12.00"));
        d4.setCategory("凉菜");
        d4.setMonthlySales(90);
        d4.setStock(60);
        d4.setDescription("清爽开胃");
        d4.setStatus(1);
        dishMap.put(d4.getId(), d4);

        Dish d5 = new Dish();
        d5.setId(dishIdGenerator.getAndIncrement());
        d5.setMerchantId(2L);
        d5.setName("牛肉面");
        d5.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=beef%20noodle%20soup%20chinese%20style&image_size=square");
        d5.setPrice(new BigDecimal("22.00"));
        d5.setCategory("主食");
        d5.setMonthlySales(150);
        d5.setStock(80);
        d5.setDescription("牛肉软烂");
        d5.setStatus(1);
        dishMap.put(d5.getId(), d5);

        Dish d6 = new Dish();
        d6.setId(dishIdGenerator.getAndIncrement());
        d6.setMerchantId(2L);
        d6.setName("炸鸡套餐");
        d6.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=fried%20chicken%20meal%20combo&image_size=square");
        d6.setPrice(new BigDecimal("25.00"));
        d6.setCategory("套餐");
        d6.setMonthlySales(100);
        d6.setStock(50);
        d6.setDescription("外酥里嫩");
        d6.setStatus(1);
        dishMap.put(d6.getId(), d6);

        Dish d7 = new Dish();
        d7.setId(dishIdGenerator.getAndIncrement());
        d7.setMerchantId(2L);
        d7.setName("酸辣粉");
        d7.setImage("https://neeko-copilot.bytedance.net/api/text_to_image?prompt=hot%20and%20sour%20noodles%20chinese&image_size=square");
        d7.setPrice(new BigDecimal("18.00"));
        d7.setCategory("主食");
        d7.setMonthlySales(70);
        d7.setStock(40);
        d7.setDescription("酸辣过瘾");
        d7.setStatus(1);
        dishMap.put(d7.getId(), d7);

        Deliveryman dm1 = new Deliveryman();
        dm1.setId(deliverymanIdGenerator.getAndIncrement());
        dm1.setName("王五");
        dm1.setPhone("13800138003");
        dm1.setIdCard("110101199001011234");
        dm1.setStatus(1);
        deliverymanMap.put(dm1.getId(), dm1);

        Deliveryman dm2 = new Deliveryman();
        dm2.setId(deliverymanIdGenerator.getAndIncrement());
        dm2.setName("赵六");
        dm2.setPhone("13800138004");
        dm2.setIdCard("110101199102025678");
        dm2.setStatus(1);
        deliverymanMap.put(dm2.getId(), dm2);
    }

    public Long generateUserId() { return userIdGenerator.getAndIncrement(); }
    public Long generateMerchantId() { return merchantIdGenerator.getAndIncrement(); }
    public Long generateDishId() { return dishIdGenerator.getAndIncrement(); }
    public Long generateCartItemId() { return cartItemIdGenerator.getAndIncrement(); }
    public Long generateOrderId() { return orderIdGenerator.getAndIncrement(); }
    public Long generateOrderItemId() { return orderItemIdGenerator.getAndIncrement(); }
    public Long generateDeliveryId() { return deliveryIdGenerator.getAndIncrement(); }
    public Long generateAddressId() { return addressIdGenerator.getAndIncrement(); }
    public Long generateComplaintId() { return complaintIdGenerator.getAndIncrement(); }
    public Long generateDeliverymanId() { return deliverymanIdGenerator.getAndIncrement(); }

    public ConcurrentHashMap<Long, User> getUserMap() { return userMap; }
    public ConcurrentHashMap<Long, Merchant> getMerchantMap() { return merchantMap; }
    public ConcurrentHashMap<Long, Dish> getDishMap() { return dishMap; }
    public ConcurrentHashMap<Long, CartItem> getCartItemMap() { return cartItemMap; }
    public ConcurrentHashMap<Long, Order> getOrderMap() { return orderMap; }
    public ConcurrentHashMap<Long, OrderItem> getOrderItemMap() { return orderItemMap; }
    public ConcurrentHashMap<Long, Delivery> getDeliveryMap() { return deliveryMap; }
    public ConcurrentHashMap<Long, Address> getAddressMap() { return addressMap; }
    public ConcurrentHashMap<Long, Complaint> getComplaintMap() { return complaintMap; }
    public ConcurrentHashMap<Long, Deliveryman> getDeliverymanMap() { return deliverymanMap; }
}