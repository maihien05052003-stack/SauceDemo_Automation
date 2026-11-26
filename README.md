# DỰ ÁN AUTOMATION TESTING - SAUCEDEMO

## 1. Giới thiệu dự án

Đây là dự án kiểm thử tự động (Automation Testing) được xây dựng nhằm thực hành và áp dụng các kiến thức về kiểm thử phần mềm tự động bằng Java, Selenium WebDriver, TestNG và Maven.

Website được sử dụng để kiểm thử:

https://www.saucedemo.com/

**Mục tiêu dự án:**
- Xây dựng và thực thi các kịch bản kiểm thử tự động cho website thương mại điện tử.
- Áp dụng mô hình thiết kế Page Object Model (POM).
- Sử dụng TestNG để quản lý và thực thi các testcase.
- Sử dụng Maven để quản lý thư viện và cấu hình dự án.
- Kiểm tra kết quả thực thi và tạo báo cáo kiểm thử.

## 2. Công nghệ sử dụng

| Công nghệ | Phiên bản |
|---|---|
| Java | 21 |
| Selenium WebDriver | 4.51.0 |
| TestNG | 7.10.2 |
| Maven | - |
| Apache POI | 5.2.5 |
| Allure TestNG | 2.29.1 |
| ExtentReports | 5.1.2 |
| IntelliJ IDEA | - |

## 3. Phạm vi kiểm thử

Dự án tập trung kiểm thử 4 tính năng chính:

### 3.1. Đăng nhập (Login)
- Đăng nhập với tài khoản hợp lệ.
- Đăng nhập với tài khoản không hợp lệ.
- Kiểm tra thông báo lỗi khi đăng nhập.
- Kiểm tra chức năng đăng nhập.

### 3.2. Quản lý sản phẩm (Inventory)
- Kiểm tra hiển thị danh sách sản phẩm.
- Kiểm tra thông tin sản phẩm.
- Kiểm tra chức năng sắp xếp sản phẩm.
- Thêm sản phẩm vào giỏ hàng.
- Xóa sản phẩm khỏi giỏ hàng.

### 3.3. Giỏ hàng (Cart)
- Kiểm tra hiển thị giỏ hàng.
- Kiểm tra danh sách sản phẩm đã thêm.
- Xóa sản phẩm khỏi giỏ hàng.
- Tiếp tục mua sắm.
- Chuyển đến bước thanh toán.

### 3.4. Thanh toán (Checkout)
- Kiểm tra form nhập thông tin thanh toán.
- Kiểm tra các trường thông tin bắt buộc.
- Kiểm tra thông tin đơn hàng.
- Kiểm tra giá sản phẩm và tổng tiền.
- Hoàn tất quá trình thanh toán.
- Kiểm tra thông báo xác nhận đơn hàng thành công.

## 4. Cấu trúc dự án

```text
SauceDemo_Automation/
│
├── src/
│   └── test/
│       └── java/
│           ├── action/
│           │   ├── LoginAction.java
│           │   ├── InventoryAction.java
│           │   ├── CartAction.java
│           │   ├── CheckoutStepOneAction.java
│           │   ├── CheckoutStepTwoAction.java
│           │   └── CheckoutCompleteAction.java
│           │
│           ├── ui/
│           │   ├── LoginUI.java
│           │   ├── InventoryUI.java
│           │   ├── CartUI.java
│           │   ├── CheckoutStepOneUI.java
│           │   ├── CheckoutStepTwoUI.java
│           │   └── CheckoutCompleteUI.java
│           │
│           ├── utils/
│           │   ├── Hook.java
│           │   ├── WaitUtils.java
│           │   └── ConfigReader.java
│           │
│           └── feature/
│               ├── login/
│               │   └── LoginTest.java
│               ├── inventory/
│               │   └── InventoryTest.java
│               ├── cart/
│               │   └── CartTest.java
│               └── checkout/
│                   ├── CheckoutStepOneTest.java
│                   ├── CheckoutStepTwoTest.java
│                   └── CheckoutCompleteTest.java
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## 5. Mô hình thiết kế (Design Pattern)

Dự án áp dụng mô hình **Page Object Model (POM)** nhằm tách biệt các thành phần giao diện, thao tác và kịch bản kiểm thử.

- **UI:** Khai báo các locator của từng màn hình.
- **Action:** Xây dựng các phương thức thao tác với phần tử giao diện.
- **Feature:** Chứa các testcase được xây dựng bằng TestNG.
- **Utils:** Chứa các tiện ích dùng chung như khởi tạo WebDriver, xử lý thời gian chờ và đọc cấu hình.

Việc áp dụng POM giúp code dễ quản lý, tái sử dụng và bảo trì.

## 6. Cài đặt và cấu hình

### Yêu cầu môi trường

Cài đặt các công cụ sau trước khi chạy dự án:

- JDK 21
- IntelliJ IDEA
- Maven
- Trình duyệt Google Chrome
- Git

### Tải source code

```bash
git clone <LINK_GITHUB_REPOSITORY>
```

### Mở dự án

1. Mở IntelliJ IDEA.
2. Chọn Open và trỏ đến thư mục dự án.
3. Chờ Maven tải các thư viện cần thiết.
4. Kiểm tra cấu hình JDK 21 trong IntelliJ IDEA.

## 7. Hướng dẫn chạy kiểm thử

### Cách 1: Chạy toàn bộ testcase bằng TestNG

1. Mở file `testng.xml`.
2. Nhấn chuột phải vào file.
3. Chọn Run 'testng.xml'.

### Cách 2: Chạy bằng Maven

Mở Terminal tại thư mục gốc dự án và thực hiện lệnh:

```bash
mvn clean test
```

Maven Surefire sẽ thực thi các testcase được khai báo trong `testng.xml`.

## 8. Báo cáo kiểm thử (Test Report)

Sau khi chạy kiểm thử bằng Maven, kết quả được lưu tại:

## 9. Test Report

[View Automation Test Report](https://maihien05052003-stack.github.io/SauceDemo_Automation/)
```text
target/surefire-reports/
```

Thư mục chứa các file báo cáo kết quả thực thi TestNG, bao gồm thông tin Passed, Failed và Skipped.
