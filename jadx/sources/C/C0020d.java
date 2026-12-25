package C;

import J.C0103d;
import J.C0127p;
import p081v0.AbstractC0871f0;
import p081v0.N0;

/* JADX INFO: renamed from: C.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0020d extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N0 f465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V.q f468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0030n f469i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0020d(N0 n4, long j4, boolean z3, V.q qVar, InterfaceC0030n interfaceC0030n) {
        super(2);
        this.f465e = n4;
        this.f466f = j4;
        this.f467g = z3;
        this.f468h = qVar;
        this.f469i = interfaceC0030n;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0103d.a(AbstractC0871f0.f11917q.a(this.f465e), R.f.b(-1426434671, new C0019c(this.f466f, this.f467g, this.f468h, this.f469i), c0127p), c0127p, 56);
        }
        return p064q2.y.f10150a;
    }
}
