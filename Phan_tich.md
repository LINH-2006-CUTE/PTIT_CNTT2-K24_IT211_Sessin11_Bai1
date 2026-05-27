hãy phân tích tại sao phí vận chuyển không chính xác khi cân nặng là số lẻ (ví dụ: 1.5kg) hoặc khoảng cách nằm ở các
ngưỡng biên (ví dụ: 49km, 50km). Lỗi logic nào đang xảy ra trong các phép tính?

Trả lời:
- Math.floor(weightKg - 1) luôn làm tròn xuống
- Math.ceil(weightKg - 1) Hàm ceil luôn làm tròn lên, đảm bảo đơn hàng lẻ dù chỉ 0.1kg cũng được tính tròn thành 1kg tiếp theo
- lỗi logic: vì sử  dụng các điều kiện if-else nên logic dẽ nhảy vào các nhánh else -> càng  đi nhanh càng rẻ 
- nên cần tách các trường hợp riêng 