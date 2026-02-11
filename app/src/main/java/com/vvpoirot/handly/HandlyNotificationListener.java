package com.vvpoirot.handly;

import android.content.Intent;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.appcompat.app.AlertDialog;

public class HandlyNotificationListener extends NotificationListenerService {
	@Override
	public void onNotificationPosted(StatusBarNotification sbn) {
		String appName = sbn.getPackageName();
		Intent intent = new Intent("com.vvpoirot.handly");
		intent.putExtra("Notification Author", appName);
		sendBroadcast(intent);
	}
}
