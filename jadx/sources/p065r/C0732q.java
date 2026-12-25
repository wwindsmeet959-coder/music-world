package p065r;

import D2.c;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0116j0;
import J.W;
import Q2.AbstractC0180y;
import p057p.j0;
import p057p.m0;
import p064q2.y;
import p083v2.a;

/* JADX INFO: renamed from: r.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0732q implements InterfaceC0729o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f10472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0730p f10473b = new C0730p(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f10474c = new m0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f10475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f10476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f10477f;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public C0732q(c cVar) {
        this.f10472a = (m) cVar;
        Boolean bool = Boolean.FALSE;
        W w3 = W.f1975i;
        this.f10475d = C0103d.N(bool, w3);
        this.f10476e = C0103d.N(bool, w3);
        this.f10477f = C0103d.N(bool, w3);
    }

    @Override // p065r.InterfaceC0729o0
    public final Object b(j0 j0Var, e eVar, w2.c cVar) {
        Object objE = AbstractC0180y.e(new C0728o(this, j0Var, eVar, null), cVar);
        return objE == a.f12117d ? objE : y.f10150a;
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean c() {
        return ((Boolean) this.f10475d.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.c, E2.m] */
    @Override // p065r.InterfaceC0729o0
    public final float e(float f4) {
        return ((Number) this.f10472a.invoke(Float.valueOf(f4))).floatValue();
    }
}
