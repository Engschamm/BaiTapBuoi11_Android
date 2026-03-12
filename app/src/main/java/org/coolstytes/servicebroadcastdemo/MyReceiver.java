package org.coolstytes.servicebroadcastdemo; // ĐỔI THÀNH PACKAGE CỦA BẠN

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Kiểm tra xem sự kiện nhận được có đúng là thay đổi Chế độ máy bay không
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {
            // Lấy trạng thái hiện tại (true = Đang bật, false = Đang tắt)
            boolean isAirplaneModeOn = intent.getBooleanExtra("state", false);

            if (isAirplaneModeOn) {
                Toast.makeText(context, "Chế độ máy bay: ĐÃ BẬT ✈️", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(context, "Chế độ máy bay: ĐÃ TẮT 📶", Toast.LENGTH_LONG).show();
            }
        }
    }
}