package A;

import T2.InterfaceC0193g;
import U2.C0206a;
import android.os.Build;
import android.view.View;
import p028h1.P;
import p028h1.Q;
import p081v0.C0898t0;

/* JADX INFO: renamed from: A.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006c implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f69e;

    public /* synthetic */ C0006c(int i4, Object obj) {
        this.f68d = i4;
        this.f69e = obj;
    }

    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        Object objD;
        switch (this.f68d) {
            case 0:
                A a3 = (A) this.f69e;
                if (Build.VERSION.SDK_INT >= 34) {
                    C0015l.f93a.a(a3.x(), (View) a3.f1e);
                }
                return p064q2.y.f10150a;
            case 1:
                ((E2.w) this.f69e).f881d = obj;
                throw new C0206a(this);
            case 2:
                Object objM = ((S2.q) ((S2.r) this.f69e)).f3232g.m(obj, dVar);
                return objM == p083v2.a.f12117d ? objM : p064q2.y.f10150a;
            case 3:
                P p4 = (P) this.f69e;
                boolean z3 = p4.f8053g.a() instanceof Q;
                p064q2.y yVar = p064q2.y.f10150a;
                return (z3 || (objD = P.d(p4, true, dVar)) != p083v2.a.f12117d) ? yVar : objD;
            default:
                ((C0898t0) this.f69e).f12082d.i(((Number) obj).floatValue());
                return p064q2.y.f10150a;
        }
    }
}
