package p047m1;

import java.util.concurrent.ThreadPoolExecutor;
import p013d1.L;
import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public final class j extends L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f8975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f8976b;

    public j(L l4, ThreadPoolExecutor threadPoolExecutor) {
        this.f8975a = l4;
        this.f8976b = threadPoolExecutor;
    }

    @Override // p013d1.L
    public final void n(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f8976b;
        try {
            this.f8975a.n(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p013d1.L
    public final void o(C0603m c0603m) {
        ThreadPoolExecutor threadPoolExecutor = this.f8976b;
        try {
            this.f8975a.o(c0603m);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
