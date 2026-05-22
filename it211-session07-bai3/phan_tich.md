# Phân tích vấn đề

## Input / Output

### Input

- Các phương thức giao dịch nhận tham số OTP từ người dùng.
- OTP có thể:
    - Hợp lệ
    - Sai
    - Rỗng (`""`)
    - `null`

### Output

- Nếu OTP hợp lệ:
    - Cho phép thực thi giao dịch.
- Nếu OTP sai hoặc rỗng:
    - Chặn giao dịch.
    - Trả về lỗi hoặc ném Exception.

---

# Tại sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?

## Cách cũ: Quét theo tên hàm

Ví dụ:

```java
execution(* *withdraw*(..)) || execution(* *transfer*(..))
```

### Nhược điểm

- Phụ thuộc vào tên method.
- Đổi tên hàm dễ làm mất bảo mật.
- Khó mở rộng khi có nhiều nghiệp vụ mới.
- Logic bảo mật bị "ẩn", khó đọc và khó maintain.
- Dev dễ quên thêm pattern mới vào Pointcut.

---

## Cách mới: Dùng Custom Annotation

Ví dụ:

```java
@RequiresOTP
public String withdraw(...) {}
```

### Ưu điểm

- Đánh dấu bảo mật rõ ràng ngay trên method.
- Không phụ thuộc tên hàm.
- Dễ mở rộng và bảo trì.
- Chỉ cần thêm annotation là tự động áp dụng OTP.
- Tách biệt hoàn toàn logic bảo mật và business logic.
- Giảm copy-paste và hạn chế lỗi do con người.

---

# Kết luận

Custom Annotation giúp hệ thống:

- Linh hoạt hơn
- Dễ mở rộng hơn
- Bảo trì tốt hơn
- Tuân thủ nguyên tắc Separation of Concerns trong AOP