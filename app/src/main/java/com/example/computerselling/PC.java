package com.example.computerselling;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

public class PC implements Parcelable {

    private String id;
    private String name;
    private long price;
    private String imageUrl;
    private String description;

    // ==========================================================
    // CÁC TRƯỜNG MỚI CHO CHỨC NĂNG SALE
    // ==========================================================
    private long originalPrice; // Giá gốc chưa giảm
    private int discountPercent; // Phần trăm giảm giá (ví dụ: 15)


    // ==========================================================
    // 1. CONSTRUCTORS
    // ==========================================================

    /**
     * Constructor KHÔNG đối số. BẮT BUỘC cho Firebase/Firestore
     */
    public PC() {
    }

    /**
     * Constructor đầy đủ (ĐÃ CẬP NHẬT THAM SỐ SALE)
     */
    public PC(String id, String name, long price, String imageUrl, String description,
              long originalPrice, int discountPercent) {
        this.id = id;
        this.name = name;
        this.price = price; // Lưu giá đã giảm vào trường 'price'
        this.imageUrl = imageUrl;
        this.description = description;
        this.originalPrice = originalPrice;
        this.discountPercent = discountPercent;
    }

    // ==========================================================
    // 2. GETTERS VÀ SETTERS (Bắt buộc cho Firebase/Firestore)
    // ==========================================================

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // GETTERS VÀ SETTERS MỚI CHO SALE
    public long getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(long originalPrice) { this.originalPrice = originalPrice; }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int discountPercent) { this.discountPercent = discountPercent; }


    // ==========================================================
    // 3. EQUALS VÀ HASHCODE
    // ==========================================================

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PC pc = (PC) o;
        return Objects.equals(id, pc.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // ==========================================================
    // 4. PARCELABLE IMPLEMENTATION (ĐÃ CẬP NHẬT)
    // ==========================================================

    /**
     * Constructor được Parcel sử dụng để tái tạo đối tượng từ dữ liệu đã ghi.
     */
    protected PC(Parcel in) {
        id = in.readString();
        name = in.readString();
        price = in.readLong();
        imageUrl = in.readString();
        description = in.readString();
        // ĐỌC CÁC TRƯỜNG SALE MỚI
        originalPrice = in.readLong();
        discountPercent = in.readInt();
    }

    /**
     * Creator static bắt buộc cho Parcelable.
     */
    public static final Creator<PC> CREATOR = new Creator<PC>() {
        @Override
        public PC createFromParcel(Parcel in) {
            return new PC(in);
        }

        @Override
        public PC[] newArray(int size) {
            return new PC[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    /**
     * Ghi các thuộc tính của đối tượng vào Parcel để truyền đi.
     * Thứ tự ghi phải khớp với thứ tự đọc trong constructor PC(Parcel in).
     */
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(name);
        dest.writeLong(price);
        dest.writeString(imageUrl);
        dest.writeString(description);
        // GHI CÁC TRƯỜNG SALE MỚI
        dest.writeLong(originalPrice);
        dest.writeInt(discountPercent);
    }
}