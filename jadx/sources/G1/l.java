package G1;

import E2.C0056a;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements InterfaceC0193g, E2.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f1352d;

    public l(r rVar) {
        this.f1352d = rVar;
    }

    @Override // E2.h
    public final p064q2.e a() {
        return new C0056a(2, 4, r.class, this.f1352d, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V");
    }

    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        this.f1352d.k((i) obj);
        return p064q2.y.f10150a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC0193g) && (obj instanceof E2.h)) {
            return a().equals(((E2.h) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
