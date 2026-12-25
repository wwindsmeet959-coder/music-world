package i3;

import E2.l;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8573b;

    public /* synthetic */ a(String str, boolean z3) {
        this.f8572a = str;
        this.f8573b = z3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f8572a;
        l.e("$name", str);
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(this.f8573b);
        return thread;
    }
}
