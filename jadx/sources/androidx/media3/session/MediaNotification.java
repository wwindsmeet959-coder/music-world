package androidx.media3.session;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.app.C0377b;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
public final class MediaNotification {
    public final Notification notification;
    public final int notificationId;

    @UnstableApi
    public interface ActionFactory {
        C0377b createCustomAction(MediaSession mediaSession, IconCompat iconCompat, CharSequence charSequence, String str, Bundle bundle);

        C0377b createCustomActionFromCustomCommandButton(MediaSession mediaSession, CommandButton commandButton);

        C0377b createMediaAction(MediaSession mediaSession, IconCompat iconCompat, CharSequence charSequence, int i4);

        PendingIntent createMediaActionPendingIntent(MediaSession mediaSession, long j4);
    }

    @UnstableApi
    public interface Provider {

        public interface Callback {
            void onNotificationChanged(MediaNotification mediaNotification);
        }

        MediaNotification createNotification(MediaSession mediaSession, Z1.Y y3, ActionFactory actionFactory, Callback callback);

        boolean handleCustomCommand(MediaSession mediaSession, String str, Bundle bundle);
    }

    public MediaNotification(int i4, Notification notification) {
        this.notificationId = i4;
        this.notification = (Notification) Assertions.checkNotNull(notification);
    }
}
