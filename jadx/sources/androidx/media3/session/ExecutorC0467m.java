package androidx.media3.session;

import android.os.Handler;
import androidx.media3.common.util.Util;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.media3.session.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0467m implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6891e;

    public /* synthetic */ ExecutorC0467m(int i4, Object obj) {
        this.f6890d = i4;
        this.f6891e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaLibrarySessionImpl.S(androidx.media3.session.MediaLibrarySessionImpl, java.lang.Runnable):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaNotificationManager.f(android.os.Handler, java.lang.Runnable):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaSessionImpl.J(androidx.media3.session.MediaSessionImpl, java.lang.Runnable):void */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f6890d) {
            case 0:
                ((MediaControllerHolder) this.f6891e).lambda$setController$1(runnable);
                break;
            case 1:
                ((MediaLibrarySessionImpl) this.f6891e).postOrRunOnApplicationHandler(runnable);
                break;
            case 2:
                Util.postOrRun((Handler) this.f6891e, runnable);
                break;
            default:
                ((MediaSessionImpl) this.f6891e).postOrRunOnApplicationHandler(runnable);
                break;
        }
    }
}
