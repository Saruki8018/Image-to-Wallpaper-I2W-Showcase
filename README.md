# Image to Wallpaper

Ứng dụng Android ghép nhiều ảnh thành một hình nền, chạy hoàn toàn trên máy.

> Đây là **repo trưng bày**: chỉ có mô tả và một phần code tiêu biểu. Mã nguồn đầy đủ nằm ở repo riêng tư.

<p>
  <img src="docs/editor.png" width="240" alt="Màn hình chỉnh sửa">
  <img src="docs/repeat.png" width="240" alt="Lặp ảnh theo chiều dọc">
  <img src="docs/mirror.png" width="240" alt="Lặp ảnh kèm lật gương">
</p>
<p>
  <img src="docs/grid.png" width="240" alt="Lặp ảnh thành lưới">
  <img src="docs/grid-mirror.png" width="240" alt="Lưới lật gương">
</p>

## Tính năng chính

- Ghép nhiều ảnh: xếp dọc, xếp ngang hoặc tự động lấp chỗ trống; cắt, lặp ảnh, làm mềm đường nối.
- Đặt làm hình nền cho màn hình khóa, màn hình chính hoặc cả hai.
- Tự đổi hình nền theo chu kỳ hoặc mỗi lần mở khóa; có nút đổi nhanh ở thanh thông báo.
- Hình nền động: GIF, video ngắn, Lottie nằm xen giữa các lớp ảnh.
- Giao diện tiếng Anh và tiếng Việt.
- Không xin quyền Internet, không xin quyền đọc bộ nhớ.

## Công nghệ

Kotlin, Jetpack Compose, Material 3, WallpaperService, Lottie. Đã thử trên OPPO Reno6 Z (Android 13).

## Case khó: biết màn hình đang hiện hình nào

Android không cho app thường đọc lại hình nền đang đặt (`getDrawable` ném `SecurityException`). Trên máy thử, `getWallpaperInfo()` còn trả về `null` cho chính live wallpaper của app.

Cách xử lý: ghi lại ID mà `setBitmap` trả về, rồi so với `getWallpaperId` của từng màn hình. Khớp thì hiện đúng ảnh đã đặt, không khớp thì ghi là hình nền từ nơi khác.

## Phần code trích

| File | Nội dung |
|---|---|
| `ShuffleBag.kt` | Xáo trộn kiểu "túi": mỗi ảnh hiện một lần trước khi lặp lại, không lặp ảnh ở ranh giới hai lượt |
| `ShuffleBagTest.kt` | Unit test cho các trường hợp biên |

Cần JDK 17 trở lên:

```bash
./gradlew test
```

## Cách làm

Dự án được phát triển với hỗ trợ của AI. Tôi phụ trách yêu cầu, kiểm thử và quyết định thiết kế.
