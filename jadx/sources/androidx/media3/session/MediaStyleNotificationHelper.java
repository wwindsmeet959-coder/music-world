package androidx.media3.session;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.C0377b;
import androidx.core.app.InterfaceC0376a;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class MediaStyleNotificationHelper {
    public static final String EXTRA_MEDIA3_SESSION = "androidx.media3.session";

    public static class Api24Impl {
        private Api24Impl() {
        }

        public static Notification.DecoratedMediaCustomViewStyle createDecoratedMediaCustomViewStyle() {
            return new Notification.DecoratedMediaCustomViewStyle();
        }
    }

    public static class Api34Impl {
        private Api34Impl() {
        }

        @CanIgnoreReturnValue
        @SuppressLint({"MissingPermission"})
        public static Notification.MediaStyle setRemotePlaybackInfo(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i4, PendingIntent pendingIntent) {
            mediaStyle.setRemotePlaybackInfo(charSequence, i4, pendingIntent);
            return mediaStyle;
        }
    }

    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        public DecoratedMediaCustomViewStyle(MediaSession mediaSession) {
            super(mediaSession);
        }

        private void setBackgroundColor(RemoteViews remoteViews) {
            this.mBuilder.getClass();
            remoteViews.setInt(R.id.status_bar_latest_event_content, "setBackgroundColor", this.mBuilder.f5923a.getResources().getColor(R.color.notification_material_background_media_default_color));
        }

        @Override // androidx.media3.session.MediaStyleNotificationHelper.MediaStyle, androidx.core.app.v
        public void apply(InterfaceC0376a interfaceC0376a) {
            CharSequence charSequence;
            int i4 = Util.SDK_INT;
            if (i4 < 24) {
                super.apply(interfaceC0376a);
                return;
            }
            Notification.DecoratedMediaCustomViewStyle decoratedMediaCustomViewStyleCreateDecoratedMediaCustomViewStyle = Api24Impl.createDecoratedMediaCustomViewStyle();
            int[] iArr = this.actionsToShowInCompact;
            if (iArr != null) {
                decoratedMediaCustomViewStyleCreateDecoratedMediaCustomViewStyle.setShowActionsInCompactView(iArr);
            }
            if (i4 >= 34 && (charSequence = this.remoteDeviceName) != null) {
                Api34Impl.setRemotePlaybackInfo(decoratedMediaCustomViewStyleCreateDecoratedMediaCustomViewStyle, charSequence, this.remoteDeviceIconRes, this.remoteDeviceIntent);
                ((androidx.core.app.x) interfaceC0376a).f5967b.setStyle(decoratedMediaCustomViewStyleCreateDecoratedMediaCustomViewStyle);
            } else {
                ((androidx.core.app.x) interfaceC0376a).f5967b.setStyle(decoratedMediaCustomViewStyleCreateDecoratedMediaCustomViewStyle);
                Bundle bundle = new Bundle();
                bundle.putBundle(MediaStyleNotificationHelper.EXTRA_MEDIA3_SESSION, this.session.getToken().toBundle());
                ((androidx.core.app.x) interfaceC0376a).f5967b.addExtras(bundle);
            }
        }

        @Override // androidx.media3.session.MediaStyleNotificationHelper.MediaStyle
        public int getBigContentViewLayoutResource(int i4) {
            return i4 <= 3 ? R.layout.media3_notification_template_big_media_narrow_custom : R.layout.media3_notification_template_big_media_custom;
        }

        @Override // androidx.media3.session.MediaStyleNotificationHelper.MediaStyle
        public int getContentViewLayoutResource() {
            this.mBuilder.getClass();
            return super.getContentViewLayoutResource();
        }

        @Override // androidx.core.app.v
        public RemoteViews makeBigContentView(InterfaceC0376a interfaceC0376a) {
            if (Util.SDK_INT >= 24) {
                return null;
            }
            this.mBuilder.getClass();
            this.mBuilder.getClass();
            return null;
        }

        @Override // androidx.core.app.v
        public RemoteViews makeContentView(InterfaceC0376a interfaceC0376a) {
            if (Util.SDK_INT >= 24) {
                return null;
            }
            this.mBuilder.getClass();
            this.mBuilder.getClass();
            return null;
        }

        @Override // androidx.core.app.v
        public RemoteViews makeHeadsUpContentView(InterfaceC0376a interfaceC0376a) {
            if (Util.SDK_INT >= 24) {
                return null;
            }
            this.mBuilder.getClass();
            this.mBuilder.getClass();
            return null;
        }
    }

    public static class MediaStyle extends androidx.core.app.v {
        private static final int MAX_MEDIA_BUTTONS = 5;
        private static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
        int[] actionsToShowInCompact;
        int remoteDeviceIconRes;
        PendingIntent remoteDeviceIntent;
        CharSequence remoteDeviceName;
        final MediaSession session;

        public MediaStyle(MediaSession mediaSession) {
            this.session = mediaSession;
        }

        private RemoteViews generateMediaActionButton(C0377b c0377b) {
            boolean z3 = c0377b.f5916h == null;
            RemoteViews remoteViews = new RemoteViews(this.mBuilder.f5923a.getPackageName(), R.layout.media3_notification_media_action);
            IconCompat iconCompatA = c0377b.a();
            if (iconCompatA != null) {
                remoteViews.setImageViewResource(R.id.action0, iconCompatA.e());
            }
            if (!z3) {
                remoteViews.setOnClickPendingIntent(R.id.action0, c0377b.f5916h);
            }
            remoteViews.setContentDescription(R.id.action0, c0377b.f5915g);
            return remoteViews;
        }

        public static SessionToken getSessionToken(Notification notification) {
            Bundle bundle;
            Bundle bundle2 = notification.extras;
            if (bundle2 == null || (bundle = bundle2.getBundle(MediaStyleNotificationHelper.EXTRA_MEDIA3_SESSION)) == null) {
                return null;
            }
            return SessionToken.fromBundle(bundle);
        }

        @Override // androidx.core.app.v
        public void apply(InterfaceC0376a interfaceC0376a) {
            CharSequence charSequence;
            Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession((android.media.session.MediaSession.Token) this.session.getSessionCompat().getSessionToken().getToken());
            int[] iArr = this.actionsToShowInCompact;
            if (iArr != null) {
                mediaSession.setShowActionsInCompactView(iArr);
            }
            if (Util.SDK_INT >= 34 && (charSequence = this.remoteDeviceName) != null) {
                Api34Impl.setRemotePlaybackInfo(mediaSession, charSequence, this.remoteDeviceIconRes, this.remoteDeviceIntent);
                ((androidx.core.app.x) interfaceC0376a).f5967b.setStyle(mediaSession);
            } else {
                ((androidx.core.app.x) interfaceC0376a).f5967b.setStyle(mediaSession);
                Bundle bundle = new Bundle();
                bundle.putBundle(MediaStyleNotificationHelper.EXTRA_MEDIA3_SESSION, this.session.getToken().toBundle());
                ((androidx.core.app.x) interfaceC0376a).f5967b.addExtras(bundle);
            }
        }

        public RemoteViews generateBigContentView() {
            int iMin = Math.min(this.mBuilder.f5924b.size(), 5);
            RemoteViews remoteViewsApplyStandardTemplate = applyStandardTemplate(false, getBigContentViewLayoutResource(iMin), false);
            remoteViewsApplyStandardTemplate.removeAllViews(R.id.media_actions);
            if (iMin > 0) {
                for (int i4 = 0; i4 < iMin; i4++) {
                    remoteViewsApplyStandardTemplate.addView(R.id.media_actions, generateMediaActionButton((C0377b) this.mBuilder.f5924b.get(i4)));
                }
            }
            return remoteViewsApplyStandardTemplate;
        }

        public RemoteViews generateContentView() {
            RemoteViews remoteViewsApplyStandardTemplate = applyStandardTemplate(false, getContentViewLayoutResource(), true);
            int size = this.mBuilder.f5924b.size();
            int[] iArr = this.actionsToShowInCompact;
            if (iArr != null) {
                int iMin = Math.min(iArr.length, 3);
                remoteViewsApplyStandardTemplate.removeAllViews(R.id.media_actions);
                if (iMin > 0) {
                    for (int i4 = 0; i4 < iMin; i4++) {
                        if (i4 >= size) {
                            throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i4), Integer.valueOf(size - 1)));
                        }
                        remoteViewsApplyStandardTemplate.addView(R.id.media_actions, generateMediaActionButton((C0377b) this.mBuilder.f5924b.get(iArr[i4])));
                    }
                }
            }
            remoteViewsApplyStandardTemplate.setViewVisibility(R.id.end_padder, 0);
            return remoteViewsApplyStandardTemplate;
        }

        public int getBigContentViewLayoutResource(int i4) {
            return i4 <= 3 ? R.layout.media3_notification_template_big_media_narrow : R.layout.media3_notification_template_big_media;
        }

        public int getContentViewLayoutResource() {
            return R.layout.media3_notification_template_media;
        }

        @CanIgnoreReturnValue
        @Deprecated
        public MediaStyle setCancelButtonIntent(PendingIntent pendingIntent) {
            return this;
        }

        @CanIgnoreReturnValue
        public MediaStyle setRemotePlaybackInfo(CharSequence charSequence, int i4, PendingIntent pendingIntent) {
            Assertions.checkArgument(charSequence != null);
            this.remoteDeviceName = charSequence;
            this.remoteDeviceIconRes = i4;
            this.remoteDeviceIntent = pendingIntent;
            return this;
        }

        @CanIgnoreReturnValue
        public MediaStyle setShowActionsInCompactView(int... iArr) {
            this.actionsToShowInCompact = iArr;
            return this;
        }

        @CanIgnoreReturnValue
        @Deprecated
        public MediaStyle setShowCancelButton(boolean z3) {
            return this;
        }
    }

    private MediaStyleNotificationHelper() {
    }
}
