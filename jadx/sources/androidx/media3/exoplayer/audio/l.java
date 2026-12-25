package androidx.media3.exoplayer.audio;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f6491d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6491d.post(runnable);
    }
}
