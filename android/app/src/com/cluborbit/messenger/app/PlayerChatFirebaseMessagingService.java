package com.cluborbit.messenger.app;

import android.util.Log;

import com.google.firebase.messaging.RemoteMessage;

import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService;

public class PlayerChatFirebaseMessagingService extends FlutterFirebaseMessagingService {
    private static final String TAG = "PlayerChatFCM";

    @Override
    public void onMessageReceived(RemoteMessage message) {
        Log.i(
            TAG,
            "onMessageReceived from=" + valueOrEmpty(message.getFrom())
                + " messageId=" + valueOrEmpty(message.getMessageId())
                + " sentTime=" + message.getSentTime()
                + " ttl=" + message.getTtl()
                + " priority=" + message.getPriority()
                + " originalPriority=" + message.getOriginalPriority()
                + " collapseKey=" + valueOrEmpty(message.getCollapseKey())
                + " data=" + message.getData()
                + " notificationTitle=" + valueOrEmpty(message.getNotification() != null ? message.getNotification().getTitle() : null)
                + " notificationBody=" + valueOrEmpty(message.getNotification() != null ? message.getNotification().getBody() : null)
        );
        super.onMessageReceived(message);
    }

    @Override
    public void onNewToken(String token) {
        Log.i(TAG, "onNewToken token=" + maskToken(token));
        super.onNewToken(token);
    }

    @Override
    public void onDeletedMessages() {
        Log.w(TAG, "onDeletedMessages invoked");
        super.onDeletedMessages();
    }

    private static String maskToken(String token) {
        if (token == null || token.length() <= 12) {
            return valueOrEmpty(token);
        }
        return token.substring(0, 6) + "..." + token.substring(token.length() - 6);
    }

    private static String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}