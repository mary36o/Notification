package com.demo.notification;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(RemoteMessage message) {

        String title =
                message.getNotification().getTitle();

        String body =
                message.getNotification().getBody();

        showNotification(title, body);
    }

    private void showNotification(String title, String body){

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, "my_channel")
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle(title)
                        .setContentText(body)
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat.from(this)
                .notify(2, builder.build());
    }
}
