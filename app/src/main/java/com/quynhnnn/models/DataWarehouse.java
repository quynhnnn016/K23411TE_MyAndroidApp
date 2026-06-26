package com.quynhnnn.models;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.text.SimpleDateFormat;

public class DataWarehouse {
    public static ArrayList<Category>getCategories()
    {
        ArrayList<Category> categories = new ArrayList<>();
        Category c1= new Category("c1", "Mì gói", "Mì Ba Miền");
        Category c2= new Category("c2", "Rau củ quả", "Rau củ quả tươi");
        Category c3= new Category("c3", "Trai cay", "Trai cay VietGap");
        Category c4 = new Category("c4", "Thực phẩm đông lạnh", "Thực phẩm đông lạnh");
        categories.add(c1);
        categories.add(c2);
        categories.add(c3);
        categories.add(c4);
        return categories;
    }
    public static ArrayList<Product>getProducts()
    {
        ArrayList<Product> products = new ArrayList<>();
        ArrayList<Category> categories = getCategories();

        // Danh mục c1: Mì gói
        products.add(new Product("p1", "Mì Omaichi", 10, 20000, 0.1, 0.1, categories.get(0).getCategoryId()));
        products.add(new Product("p2", "Mì Hảo Hảo", 50, 4500, 0.05, 0.1, categories.get(0).getCategoryId()));
        products.add(new Product("p3", "Mì Kokomi", 30, 3500, 0.0, 0.1, categories.get(0).getCategoryId()));
        products.add(new Product("p4", "Mì Indomie", 20, 6000, 0.1, 0.1, categories.get(0).getCategoryId()));
        products.add(new Product("p17", "Mì ly Modern", 15, 8000, 0.0, 0.1, categories.get(0).getCategoryId()));

        // Danh mục c2: Rau củ quả
        products.add(new Product("p5", "Cải thìa", 15, 12000, 0.0, 0.05, categories.get(1).getCategoryId()));
        products.add(new Product("p6", "Xà lách", 20, 15000, 0.05, 0.05, categories.get(1).getCategoryId()));
        products.add(new Product("p7", "Cà rốt", 25, 18000, 0.0, 0.05, categories.get(1).getCategoryId()));
        products.add(new Product("p8", "Khoai tây", 40, 22000, 0.1, 0.05, categories.get(1).getCategoryId()));
        products.add(new Product("p18", "Bắp cải", 10, 20000, 0.0, 0.05, categories.get(1).getCategoryId()));

        // Danh mục c3: Trái cây
        products.add(new Product("p9", "Táo Envy", 12, 120000, 0.1, 0.08, categories.get(2).getCategoryId()));
        products.add(new Product("p10", "Cam sành", 35, 35000, 0.05, 0.08, categories.get(2).getCategoryId()));
        products.add(new Product("p11", "Chuối sứ", 50, 25000, 0.0, 0.08, categories.get(2).getCategoryId()));
        products.add(new Product("p12", "Nho Mỹ", 10, 150000, 0.15, 0.08, categories.get(2).getCategoryId()));
        products.add(new Product("p19", "Xoài Cát Hòa Lộc", 8, 85000, 0.1, 0.08, categories.get(2).getCategoryId()));

        // Danh mục c4: Thực phẩm đông lạnh
        products.add(new Product("p13", "Cá viên", 100, 45000, 0.05, 0.1, categories.get(3).getCategoryId()));
        products.add(new Product("p14", "Tôm đông lạnh", 20, 180000, 0.1, 0.1, categories.get(3).getCategoryId()));
        products.add(new Product("p15", "Pizza đông lạnh", 15, 95000, 0.0, 0.1, categories.get(3).getCategoryId()));
        products.add(new Product("p16", "Xúc xích Đức", 45, 65000, 0.1, 0.1, categories.get(3).getCategoryId()));
        products.add(new Product("p20", "Sủi cảo tôm", 30, 75000, 0.05, 0.1, categories.get(3).getCategoryId()));

        for (Product p : products) {
            p.setImageUrl("https://picsum.photos/seed/" + p.getProductId() + "/300/300");
        }

        return products;
    }

    public static Product downloadProduct(int i)
    {
        ArrayList<Product> products = getProducts();
        if(i<0 || i>=products.size())
            return null;
        return products.get(i);
    }

    public static ArrayList<Employee>getEmployees()
    {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("e1", "Nguyễn Văn A", "0123456789", "Hà Nội"));
        employees.add(new Employee("e2", "Trần Thị B", "0987654321", "TP. Hồ Chí Minh"));
        employees.add(new Employee("e3", "Lê Văn C", "0912345678", "Đà Nẵng"));
        employees.add(new Employee("e4", "Phạm Thị D", "0905123456", "Cần Thơ"));
        employees.add(new Employee("e5", "Hoàng Văn E", "0934123456", "Hải Phòng"));
        employees.add(new Employee("e6", "Vũ Thị F", "0978123456", "Bình Dương"));
        employees.add(new Employee("e7", "Đặng Văn G", "0967123456", "Đồng Nai"));
        employees.add(new Employee("e8", "Bùi Thị H", "0945123456", "Long An"));
        employees.add(new Employee("e9", "Ngô Văn I", "0923123456", "Bắc Ninh"));
        employees.add(new Employee("e10", "Đỗ Thị K", "0919123456", "Quảng Ninh"));
        employees.add(new Employee("e11", "Trương Văn L", "0988123456", "Thanh Hóa"));
        return employees;
    }
    public static ArrayList<Customer> getCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();
        // Sử dụng seed cố định để dữ liệu không thay đổi mỗi lần chạy
        Random rd = new Random(12345);
        String[] ho = {"Nguyễn", "Trần", "Lê", "Phạm", "Hoàng", "Huỳnh", "Phan", "Vũ", "Võ", "Đặng"};
        String[] lot = {"Văn", "Thị", "Hữu", "Minh", "Quốc", "Anh", "Đình", "Kim"};
        String[] ten = {"Anh", "Bình", "Cường", "Dũng", "An", "Chi", "Hương", "Hòa", "Hùng", "Lan", "Nam", "Sơn", "Tùng", "Vinh", "Ngọc"};
        String[] tinh = {"Hà Nội", "TP. Hồ Chí Minh", "Đà Nẵng", "Cần Thơ", "Hải Phòng", "Bình Dương", "Đồng Nai", "Long An", "Bắc Ninh", "Quảng Ninh"};

        for (int i = 1; i <= 100; i++) {
            String customerId = "cust" + i;
            String fullName = ho[rd.nextInt(ho.length)] + " " + lot[rd.nextInt(lot.length)] + " " + ten[rd.nextInt(ten.length)];
            String phone = "09" + (10000000 + rd.nextInt(90000000));
            String email = "customer" + i + "@gmail.com";

            Calendar cal = Calendar.getInstance();
            int year = 1950 + rd.nextInt(2005 - 1950 + 1);
            int month = rd.nextInt(12);
            int day = rd.nextInt(28) + 1; 
            cal.set(year, month, day);

            String address = tinh[rd.nextInt(tinh.length)];

            customers.add(new Customer(customerId, fullName, phone, email, cal.getTime(), address));
        }
        return customers;
    }
    public static ArrayList<Order> getOrders() {
        ArrayList<Order> orders = new ArrayList<>();
        ArrayList<Employee> employees = getEmployees();
        ArrayList<Customer> customers = getCustomers();

        // Sử dụng seed cố định để dữ liệu nhất quán
        Random rd = new Random(54321);

        // Danh sách các trạng thái thực tế (bỏ qua trạng thái All dùng để lọc)
        OrderStatus[] statuses = {
                OrderStatus.Completed,
                OrderStatus.NotPayment,
                OrderStatus.OnLogistic,
                OrderStatus.Complait
        };

        // Thiết lập mốc thời gian từ 01/01/2025 đến hết 31/03/2026 (Hết Quý 1)
        Calendar startCal = Calendar.getInstance();
        startCal.set(2025, Calendar.JANUARY, 1, 0, 0, 0);
        long startMillis = startCal.getTimeInMillis();

        Calendar endCal = Calendar.getInstance();
        endCal.set(2026, Calendar.MARCH, 31, 23, 59, 59);
        long endMillis = endCal.getTimeInMillis();
        long diffMillis = endMillis - startMillis;

        for (int i = 1; i <= 1000; i++) {
            String orderId = "o" + i;

            // Chọn ngẫu nhiên khách hàng từ danh sách 100 người
            String customerId = customers.get(rd.nextInt(customers.size())).getCustomerId();

            // Phân bổ đều cho các nhân viên (Sử dụng modulo)
            String employeeId = employees.get((i - 1) % employees.size()).getId();

            // Tạo ngày ngẫu nhiên trong khoảng thời gian quy định
            long randomMillis = startMillis + (long) (rd.nextDouble() * diffMillis);
            Date orderDate = new Date(randomMillis);

            // Chọn trạng thái ngẫu nhiên
            OrderStatus status = statuses[rd.nextInt(statuses.length)];

            orders.add(new Order(orderId, customerId, employeeId, orderDate, status));
        }
        return orders;
    }
    public static ArrayList<OrderDetail> getOrderDetails() {
        ArrayList<OrderDetail> orderDetails = new ArrayList<>();
        ArrayList<Order> orders = getOrders();
        ArrayList<Product> products = getProducts();

        // Sử dụng seed cố định để dữ liệu không thay đổi cho mỗi lần gọi
        Random rd = new Random(99999);

        for (Order order : orders) {
            // Mỗi order có từ 1 tới 10 order detail
            int numberOfDetails = rd.nextInt(10) + 1;

            // Đảm bảo không trùng lặp sản phẩm trong cùng một hóa đơn
            ArrayList<Product> availableProducts = new ArrayList<>(products);

            for (int i = 1; i <= numberOfDetails; i++) {
                // Chọn ngẫu nhiên một sản phẩm không trùng lặp
                int selectedIndex = rd.nextInt(availableProducts.size());
                Product p = availableProducts.get(selectedIndex);
                availableProducts.remove(selectedIndex);

                OrderDetail detail = new OrderDetail();
                detail.setOrderDetailId(order.getOrderId() + "_" + i);
                detail.setOrderId(order.getOrderId());
                detail.setProductId(p.getProductId());

                // Số lượng ngẫu nhiên từ 1 đến 5
                int quantity = rd.nextInt(5) + 1;
                detail.setQuantity(quantity);

                detail.setPrice(p.getPrice());

                // Coupon và VAT lấy từ sản phẩm (đã được chia sẵn cho 100 trong getProducts)
                detail.setCoupon(String.valueOf(p.getCoupon()));
                detail.setVAT(p.getVAT());

                orderDetails.add(detail);
            }
        }
        return orderDetails;
    }
    public static double sumOfMoneyForOrder(Order od) {
        double sum = 0;
        if (od == null) return sum;

        ArrayList<OrderDetail> allDetails = getOrderDetails();
        for (OrderDetail detail : allDetails) {
            if (detail.getOrderId() != null && detail.getOrderId().equals(od.getOrderId())) {
                double lineTotal = detail.getQuantity() * detail.getPrice();
                
                double discountPercentage = 0.0;
                try {
                    if (detail.getCoupon() != null && !detail.getCoupon().isEmpty()) {
                        discountPercentage = Double.parseDouble(detail.getCoupon());
                    }
                } catch (NumberFormatException e) {
                    discountPercentage = 0.0;
                }
                
                // Giá sau khi giảm
                double afterDiscount = lineTotal * (1 - discountPercentage);
                
                // Cộng thêm thuế VAT trên giá sau khi giảm
                double finalLineTotal = afterDiscount * (1 + detail.getVAT());
                
                sum += finalLineTotal;
            }
        }
        return sum;
    }
    public static ArrayList<Order> filterOrders(String fromDate, String toDate) {
        ArrayList<Order> orders = getOrders();
        ArrayList<Order> results = new ArrayList<>();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date dFrom = sdf.parse(fromDate);
            Date dTo = sdf.parse(toDate);
            
            for (Order od : orders) {
                Date odDate = od.getOrderDate();
                if (odDate != null) {
                    // Loại bỏ giờ, phút, giây bằng cách chuyển thành chuỗi và parse lại thành Date
                    Date odDateOnly = sdf.parse(sdf.format(odDate));
                    
                    // Chỉ lấy các Order nằm trong khoảng từ dFrom đến dTo (Bao gồm cả 2)
                    if (!odDateOnly.before(dFrom) && !odDateOnly.after(dTo)) {
                        results.add(od);
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        return results;
    }

    public static ArrayList<Order> filterOrdersbyStatus(OrderStatus status) {
        ArrayList<Order> orders = getOrders();
        if (status == OrderStatus.All) {
            return orders;
        }
        ArrayList<Order> results = new ArrayList<>();
        for (Order od : orders) {
            if (od.getOrderStatus() == status) {
                results.add(od);
            }
        }
        return results;
    }
}
