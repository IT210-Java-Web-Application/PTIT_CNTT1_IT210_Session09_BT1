# Phần 1 – Phân tích logic lỗi giỏ hàng

## Mô tả luồng chạy

1. Người dùng gọi API `/add-to-cart`
2. **Controller**:
    - Lấy `cart` từ `request.getAttribute("myCart")`
    - Nếu `null` → tạo mới `ArrayList`
    - Thêm sản phẩm vào `cart`
    - Lưu lại bằng `request.setAttribute("cart", cart)`
    - Trả về: `redirect:/checkout`
3. Trình duyệt gửi request mới đến `/checkout`
4. **Controller `/checkout`**:
    - Lấy `cart` bằng `request.getAttribute("cart")`
    - Kết quả: `null` → giỏ hàng rỗng

## Nguyên nhân gốc

- `HttpServletRequest` chỉ tồn tại trong **1 request duy nhất**
- Khi dùng `redirect`, Spring tạo **request hoàn toàn mới**
- → Toàn bộ dữ liệu lưu bằng `request.setAttribute()` bị mất

## Kết luận

**Lỗi xảy ra do:**
- Sử dụng sai scope (request scope)
- Kết hợp với redirect làm mất dữ liệu

**Không phải do:**
- Logic thêm sản phẩm
- Database
- Hay lỗi framework

> **Bản chất:** request không giữ state qua nhiều request