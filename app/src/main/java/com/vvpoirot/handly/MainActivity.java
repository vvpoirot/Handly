package com.vvpoirot.handly;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.provider.Settings.Secure;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
		
		if (!hasNotificationAccess(this)) {
			showPermissionInterface();
		}
    }
	
	private boolean hasNotificationAccess(Context context) {
	    String enabledListeners = Settings.Secure.getString(
		    context.getContentResolver(),
			"enabled_notification_listeners"
		);
		return enabledListeners != null && enabledListeners.contains(context.getPackageName());
	}
	
	private void showPermissionInterface() {
		new AlertDialog.Builder(this)
		    .setTitle("Permission required")
			.setMessage("Handly needs access to your notifications")
			.setPositiveButton("Open settings", (dialog, which) -> {
				openPermissions();
			})
			.setNegativeButton("Close", null)
			.show();
	}
	
	private void openPermissions() {
	    try {
			Intent settingsIntent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
			startActivity(settingsIntent);
		} catch (ActivityNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	private void alertNotif(String message) {
		new AlertDialog.Builder(this)
			.setMessage(message)
			.setPositiveButton("Ok", null)
			.show();
	}

	public class ImageChangeBroadcastReceiver extends BroadcastReceiver {
		@Override
		public void onReceive(Context context, Intent intent) {
			String appName = intent.getStringExtra("Notification Author");
			alertNotif(appName + " : New notif received");
		}
	}
}
