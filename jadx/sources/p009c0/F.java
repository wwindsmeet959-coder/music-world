package p009c0;

import E2.l;
import p005b0.d;

/* JADX INFO: loaded from: classes.dex */
public final class F extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7202a;

    public F(d dVar) {
        this.f7202a = dVar;
    }

    @Override // p009c0.H
    public final d a() {
        return this.f7202a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof F) {
            return l.a(this.f7202a, ((F) obj).f7202a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7202a.hashCode();
    }
}
