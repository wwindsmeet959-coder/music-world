package p044l2;

import androidx.lifecycle.K;
import p066r1.c;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f8850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private K f8851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8852c;

    public f(c cVar) {
        this.f8852c = cVar == null;
        this.f8850a = cVar;
    }

    public void a() {
        this.f8850a = null;
    }

    public boolean b() {
        return this.f8851b == null && this.f8850a == null;
    }

    public void c(c cVar) {
        if (this.f8851b != null) {
            return;
        }
        this.f8850a = cVar;
    }
}
