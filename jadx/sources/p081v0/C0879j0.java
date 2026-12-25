package p081v0;

import D2.a;
import E2.l;
import E2.m;
import p001a0.p;
import p064q2.y;
import p088x1.e;
import p090y.C0914b0;

/* JADX INFO: renamed from: v0.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0879j0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11935e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f11936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f11938h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879j0(C0914b0 c0914b0, p pVar, boolean z3) {
        super(0);
        this.f11937g = c0914b0;
        this.f11938h = pVar;
        this.f11936f = z3;
    }

    @Override // D2.a
    public final Object a() {
        I0 i1;
        switch (this.f11935e) {
            case 0:
                if (this.f11936f) {
                    e eVar = (e) this.f11937g;
                    eVar.getClass();
                    String str = (String) this.f11938h;
                    l.e("key", str);
                    eVar.f12241a.g(str);
                }
                return y.f10150a;
            default:
                C0914b0 c0914b0 = (C0914b0) this.f11937g;
                if (!c0914b0.b()) {
                    ((p) this.f11938h).b();
                } else if (!this.f11936f && (i1 = c0914b0.f12396c) != null) {
                    ((C0873g0) i1).b();
                }
                return Boolean.TRUE;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0879j0(boolean z3, e eVar, String str) {
        super(0);
        this.f11936f = z3;
        this.f11937g = eVar;
        this.f11938h = str;
    }
}
