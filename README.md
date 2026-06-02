Trong kiến trúc bảo mật cho nền tảng Game Arcade, ta có hai cách chính để phân quyền:

Phân quyền dựa trên URL (requestMatchers trong SecurityConfig)

Ưu điểm: dễ dàng chặn toàn bộ nhóm API theo đường dẫn, ví dụ /admin/** chỉ cho ADMIN, /moderator/** chỉ cho GAME_MODERATOR.

Dùng tốt cho các API quản trị hoặc kiểm duyệt, nơi quyền truy cập phụ thuộc hoàn toàn vào vai trò.

Giúp giảm thiểu rủi ro vì không cần viết lại logic ở từng controller.

Phân quyền cấp phương thức (@PreAuthorize, @Secured)

Ưu điểm: linh hoạt, có thể kiểm tra điều kiện phức tạp dựa trên dữ liệu đầu vào (ví dụ: chỉ cho phép người chơi cập nhật profile của chính họ).

@Secured: đơn giản, chỉ kiểm tra role.

@PreAuthorize: mạnh mẽ hơn, hỗ trợ SpEL để kiểm tra dữ liệu động (ví dụ: #userId == authentication.name).