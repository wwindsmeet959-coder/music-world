package p064q2;

import D2.a;
import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class z implements f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f10151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10152e;

    @Override // p064q2.f
    public final Object getValue() {
        if (this.f10152e == v.f10147a) {
            a aVar = this.f10151d;
            l.b(aVar);
            this.f10152e = aVar.a();
            this.f10151d = null;
        }
        return this.f10152e;
    }

    public final String toString() {
        return this.f10152e != v.f10147a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
