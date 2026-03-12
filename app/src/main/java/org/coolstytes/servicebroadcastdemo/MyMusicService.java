package org.coolstytes.servicebroadcastdemo; // NHỚ ĐỔI THÀNH PACKAGE CỦA BẠN NHÉ

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class MyMusicService extends Service {

    private MediaPlayer mediaPlayer;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (mediaPlayer == null) {
            try {
                // Lấy đường dẫn (URI) của nhạc chuông mặc định trên máy ảo
                Uri defaultRingtoneUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE);

                // Khởi tạo MediaPlayer với nhạc chuông đó
                mediaPlayer = new MediaPlayer();
                mediaPlayer.setDataSource(this, defaultRingtoneUri);
                mediaPlayer.setLooping(true); // Cho phép lặp lại liên tục
                mediaPlayer.prepare();        // Chuẩn bị dữ liệu âm thanh
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Bắt đầu phát nhạc chuông
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // Dừng và giải phóng bộ nhớ khi bấm nút Stop
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }
}