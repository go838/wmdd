CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `phone` VARCHAR(20) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `nickname` VARCHAR(50) DEFAULT NULL,
    `avatar` VARCHAR(255) DEFAULT NULL,
    `role` VARCHAR(20) DEFAULT 'USER',
    `status` INT DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `merchant` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(100) NOT NULL,
    `business_license` VARCHAR(255) NOT NULL,
    `contact_name` VARCHAR(50) NOT NULL,
    `contact_phone` VARCHAR(20) NOT NULL,
    `address` VARCHAR(255) DEFAULT NULL,
    `description` TEXT DEFAULT NULL,
    `logo` VARCHAR(255) DEFAULT NULL,
    `delivery_fee` DECIMAL(10,2) DEFAULT 0,
    `status` INT DEFAULT 0,
    `reject_reason` VARCHAR(255) DEFAULT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `dish` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `merchant_id` BIGINT NOT NULL,
    `name` VARCHAR(100) NOT NULL,
    `image` VARCHAR(255) DEFAULT NULL,
    `price` DECIMAL(10,2) NOT NULL,
    `category` VARCHAR(50) DEFAULT NULL,
    `monthly_sales` INT DEFAULT 0,
    `stock` INT DEFAULT 0,
    `description` TEXT DEFAULT NULL,
    `status` INT DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`merchant_id`) REFERENCES `merchant`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `cart_item` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `merchant_id` BIGINT NOT NULL,
    `dish_id` BIGINT NOT NULL,
    `quantity` INT DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`merchant_id`) REFERENCES `merchant`(`id`),
    FOREIGN KEY (`dish_id`) REFERENCES `dish`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `order` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `order_no` VARCHAR(50) NOT NULL UNIQUE,
    `user_id` BIGINT NOT NULL,
    `merchant_id` BIGINT NOT NULL,
    `address_id` BIGINT NOT NULL,
    `total_amount` DECIMAL(10,2) NOT NULL,
    `delivery_fee` DECIMAL(10,2) DEFAULT 0,
    `status` VARCHAR(20) DEFAULT 'PENDING_PAY',
    `pay_type` VARCHAR(20) DEFAULT NULL,
    `pay_time` DATETIME DEFAULT NULL,
    `refund_reason` VARCHAR(255) DEFAULT NULL,
    `refund_time` DATETIME DEFAULT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`merchant_id`) REFERENCES `merchant`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `order_item` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `order_id` BIGINT NOT NULL,
    `dish_id` BIGINT NOT NULL,
    `dish_name` VARCHAR(100) NOT NULL,
    `dish_image` VARCHAR(255) DEFAULT NULL,
    `price` DECIMAL(10,2) NOT NULL,
    `quantity` INT NOT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`order_id`) REFERENCES `order`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `delivery` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `order_id` BIGINT NOT NULL UNIQUE,
    `deliveryman_id` BIGINT NOT NULL,
    `status` VARCHAR(20) DEFAULT 'ASSIGNED',
    `pick_up_time` DATETIME DEFAULT NULL,
    `deliver_time` DATETIME DEFAULT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`order_id`) REFERENCES `order`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `address` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `receiver_name` VARCHAR(50) NOT NULL,
    `receiver_phone` VARCHAR(20) NOT NULL,
    `province` VARCHAR(50) DEFAULT NULL,
    `city` VARCHAR(50) DEFAULT NULL,
    `district` VARCHAR(50) DEFAULT NULL,
    `detail` VARCHAR(255) NOT NULL,
    `is_default` INT DEFAULT 0,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `complaint` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `order_id` BIGINT DEFAULT NULL,
    `content` TEXT NOT NULL,
    `status` VARCHAR(20) DEFAULT 'PENDING',
    `reply` TEXT DEFAULT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `deliveryman` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL,
    `phone` VARCHAR(20) NOT NULL UNIQUE,
    `id_card` VARCHAR(18) NOT NULL,
    `status` INT DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `user` (`phone`, `password`, `nickname`, `role`, `status`) VALUES 
('13800138000', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '平台管理员', 'ADMIN', 1);

INSERT INTO `merchant` (`name`, `business_license`, `contact_name`, `contact_phone`, `address`, `description`, `delivery_fee`, `status`) VALUES 
('美食餐厅', 'LS2024001', '张三', '13800138001', '北京市朝阳区', '提供各类美食', 5.00, 1),
('快餐小店', 'LS2024002', '李四', '13800138002', '北京市海淀区', '快捷美味', 3.00, 1);

INSERT INTO `dish` (`merchant_id`, `name`, `image`, `price`, `category`, `monthly_sales`, `stock`, `description`, `status`) VALUES 
(1, '红烧肉', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=delicious%20braised%20pork%20belly%20chinese%20cuisine&image_size=square', 38.00, '热菜', 120, 50, '肥而不腻', 1),
(1, '宫保鸡丁', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=kung%20pao%20chicken%20chinese%20dish&image_size=square', 28.00, '热菜', 80, 40, '香辣可口', 1),
(1, '清蒸鲈鱼', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20sea%20bass%20chinese%20cuisine&image_size=square', 48.00, '海鲜', 60, 30, '鲜嫩爽滑', 1),
(1, '凉拌黄瓜', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cold%20cucumber%20salad%20chinese%20appetizer&image_size=square', 12.00, '凉菜', 90, 60, '清爽开胃', 1),
(2, '牛肉面', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=beef%20noodle%20soup%20chinese%20style&image_size=square', 22.00, '主食', 150, 80, '牛肉软烂', 1),
(2, '炸鸡套餐', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=fried%20chicken%20meal%20combo&image_size=square', 25.00, '套餐', 100, 50, '外酥里嫩', 1),
(2, '酸辣粉', 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=hot%20and%20sour%20noodles%20chinese&image_size=square', 18.00, '主食', 70, 40, '酸辣过瘾', 1);

INSERT INTO `deliveryman` (`name`, `phone`, `id_card`, `status`) VALUES 
('王五', '13800138003', '110101199001011234', 1),
('赵六', '13800138004', '110101199102025678', 1);