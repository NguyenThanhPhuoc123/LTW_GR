package com.example.computerselling;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Thiết lập Action Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Chi tiết sản phẩm");
        }

        // Ánh xạ View
        ImageView imgProduct = findViewById(R.id.imgProduct);
        TextView txtName = findViewById(R.id.txtName);
        TextView txtPrice = findViewById(R.id.txtPrice);
        TextView txtDescription = findViewById(R.id.txtDescription);

        // Nút Back
        Button btnBack = findViewById(R.id.btnBack);

        // Nút THÊM VÀO GIỎ HÀNG (Quan trọng)
        Button btnAddToCart = findViewById(R.id.btnAddToCart);

        // Nút TÙY CHỌN: Nếu bạn có nút "Tới giỏ hàng" khác, hãy ánh xạ ở đây
        // Button btnGoToCart = findViewById(R.id.btnGoToCart);

        Intent intent = getIntent();
        // Lấy đối tượng PC từ Intent
        PC currentProduct = intent.getParcelableExtra("selected_pc");

        if (currentProduct != null) {
            // Hiển thị dữ liệu
            txtName.setText(currentProduct.getName());

            // Định dạng và hiển thị giá
            String formattedPrice = String.format(Locale.getDefault(), "%,d VNĐ", currentProduct.getPrice());
            txtPrice.setText(formattedPrice);

            txtDescription.setText(currentProduct.getDescription());

            // 2. HIỂN THỊ HÌNH ẢNH TỪ URL (Dùng Glide)
            String imageUrl = currentProduct.getImageUrl();

            if (imageUrl != null && !imageUrl.isEmpty()) {
                Glide.with(this)
                        .load(imageUrl)
                        .into(imgProduct);
            } else {
                imgProduct.setImageResource(R.drawable.ic_launcher_background);
            }

        } else {
            Toast.makeText(this, "Không tìm thấy dữ liệu sản phẩm!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // --- Xử lý sự kiện Nút Back ---
        btnBack.setOnClickListener(v -> finish());

        // ************************************************************
        // LOGIC CHỨC NĂNG THÊM VÀO GIỎ HÀNG
        // ************************************************************
        btnAddToCart.setOnClickListener(v -> {

            // 1. LƯU SẢN PHẨM VÀO GIỎ HÀNG (Sử dụng CartManager)
            CartManager.getInstance().addToCart(currentProduct);

            // 2. THÔNG BÁO THÀNH CÔNG
            Toast.makeText(this, "Đã thêm " + currentProduct.getName() + " vào giỏ hàng!", Toast.LENGTH_SHORT).show();

            // 3. CHUYỂN SANG MÀN HÌNH GIỎ HÀNG (CartActivity)
            Intent cartIntent = new Intent(ProductDetailActivity.this, CartActivity.class);
            startActivity(cartIntent);
        });

        // TÙY CHỌN: Nếu bạn có nút "Tới giỏ hàng" riêng, uncomment đoạn này
        /*
        btnGoToCart.setOnClickListener(v -> {
            Intent cartIntent = new Intent(ProductDetailActivity.this, CartActivity.class);
            startActivity(cartIntent);
        });
        */
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}