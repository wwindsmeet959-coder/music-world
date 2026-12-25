package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Handler.Callback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6548e;

    public /* synthetic */ f(int i4, Object obj) {
        this.f6547d = i4;
        this.f6548e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.offline.DownloadManager.b(androidx.media3.exoplayer.offline.DownloadManager, android.os.Message):boolean */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6547d) {
            case 0:
                return ((DownloadHelper.MediaPreparer) this.f6548e).handleDownloadHelperCallbackMessage(message);
            default:
                return ((DownloadManager) this.f6548e).handleMainMessage(message);
        }
    }
}
