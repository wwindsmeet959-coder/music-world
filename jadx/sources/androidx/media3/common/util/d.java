package androidx.media3.common.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6343b;

    public /* synthetic */ d(String str, int i4) {
        this.f6342a = i4;
        this.f6343b = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.common.util.Util.d(java.lang.String, java.lang.Runnable):java.lang.Thread */
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f6342a) {
            case 0:
                return Util.lambda$newSingleThreadExecutor$3(this.f6343b, runnable);
            case 1:
                return Util.lambda$newSingleThreadScheduledExecutor$4(this.f6343b, runnable);
            default:
                Thread thread = new Thread(runnable, this.f6343b);
                thread.setPriority(10);
                return thread;
        }
    }
}
