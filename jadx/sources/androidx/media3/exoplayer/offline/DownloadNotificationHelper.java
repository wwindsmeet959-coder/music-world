package androidx.media3.exoplayer.offline;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DownloadNotificationHelper {
    private static final int NULL_STRING_ID = 0;
    private final androidx.core.app.g notificationBuilder;

    public static final class Api31 {
        private Api31() {
        }

        @SuppressLint({"WrongConstant"})
        public static void setForegroundServiceBehavior(androidx.core.app.g gVar) {
            gVar.f5941s = 1;
        }
    }

    public DownloadNotificationHelper(Context context, String str) {
        this.notificationBuilder = new androidx.core.app.g(context.getApplicationContext(), str);
    }

    private Notification buildEndStateNotification(Context context, int i4, PendingIntent pendingIntent, String str, int i5) {
        return buildNotification(context, i4, pendingIntent, str, i5, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, int i4, PendingIntent pendingIntent, String str, int i5, int i6, int i7, boolean z3, boolean z4, boolean z5) {
        androidx.core.app.g gVar = this.notificationBuilder;
        gVar.f5943u.icon = i4;
        androidx.core.app.f fVar = null;
        gVar.d(i5 == 0 ? null : context.getResources().getString(i5));
        androidx.core.app.g gVar2 = this.notificationBuilder;
        gVar2.f5929g = pendingIntent;
        if (str != null) {
            fVar = new androidx.core.app.f(0);
            fVar.f5922b = androidx.core.app.g.c(str);
        }
        gVar2.g(fVar);
        androidx.core.app.g gVar3 = this.notificationBuilder;
        gVar3.f5934l = i6;
        gVar3.f5935m = i7;
        gVar3.f5936n = z3;
        gVar3.e(2, z4);
        androidx.core.app.g gVar4 = this.notificationBuilder;
        gVar4.f5931i = z5;
        if (Util.SDK_INT >= 31) {
            Api31.setForegroundServiceBehavior(gVar4);
        }
        return this.notificationBuilder.b();
    }

    public Notification buildDownloadCompletedNotification(Context context, int i4, PendingIntent pendingIntent, String str) {
        return buildEndStateNotification(context, i4, pendingIntent, str, R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, int i4, PendingIntent pendingIntent, String str) {
        return buildEndStateNotification(context, i4, pendingIntent, str, R.string.exo_download_failed);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    public Notification buildProgressNotification(Context context, int i4, PendingIntent pendingIntent, String str, List<Download> list, int i5) {
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        boolean z4;
        float percentDownloaded;
        boolean z5;
        float f4 = 0.0f;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < list.size(); i11++) {
            Download download = list.get(i11);
            int i12 = download.state;
            if (i12 == 0) {
                z8 = true;
            } else if (i12 == 2) {
                percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f4 += percentDownloaded;
                    z11 = false;
                }
                if (download.getBytesDownloaded() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z9 |= z5;
                i10++;
                z7 = true;
            } else if (i12 == 5) {
                z10 = true;
            } else if (i12 == 7) {
                percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f4 += percentDownloaded;
                    z11 = false;
                }
                if (download.getBytesDownloaded() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z9 |= z5;
                i10++;
                z7 = true;
            }
        }
        if (!z7) {
            if (!z8 || i5 == 0) {
                if (z10) {
                    i7 = R.string.exo_download_removing;
                } else {
                    i6 = 0;
                }
                z3 = true;
            } else {
                i6 = (i5 & 2) != 0 ? R.string.exo_download_paused_for_wifi : (i5 & 1) != 0 ? R.string.exo_download_paused_for_network : R.string.exo_download_paused;
                z3 = false;
            }
            if (z3) {
                if (z7) {
                    int i13 = (int) (f4 / i10);
                    if (z11 && z9) {
                        z6 = true;
                    }
                    i9 = i13;
                    z4 = z6;
                } else {
                    i9 = 0;
                    z4 = true;
                }
                i8 = 100;
            } else {
                i8 = 0;
                i9 = 0;
                z4 = false;
            }
            return buildNotification(context, i4, pendingIntent, str, i6, i8, i9, z4, true, false);
        }
        i7 = R.string.exo_download_downloading;
        i6 = i7;
        z3 = true;
        if (z3) {
            if (z7) {
                int i14 = (int) (f4 / i10);
                if (z11) {
                    z6 = true;
                }
                i9 = i14;
                z4 = z6;
            } else {
                i9 = 0;
                z4 = true;
            }
            i8 = 100;
        } else {
            i8 = 0;
            i9 = 0;
            z4 = false;
        }
        return buildNotification(context, i4, pendingIntent, str, i6, i8, i9, z4, true, false);
    }
}
