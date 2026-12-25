package p077u0;

import E2.l;
import J.C0134t;
import L.d;
import V.a;
import V.o;
import V.p;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f11257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f11259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f11260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0134t f11262f;

    public U(C0134t c0134t, p pVar, int i4, d dVar, d dVar2, boolean z3) {
        this.f11262f = c0134t;
        this.f11257a = pVar;
        this.f11258b = i4;
        this.f11259c = dVar;
        this.f11260d = dVar2;
        this.f11261e = z3;
    }

    public final boolean a(int i4, int i5) {
        d dVar = this.f11259c;
        int i6 = this.f11258b;
        o oVar = (o) dVar.f2476d[i4 + i6];
        o oVar2 = (o) this.f11260d.f2476d[i6 + i5];
        V v4 = W.f11263a;
        return l.a(oVar, oVar2) || a.a(oVar, oVar2);
    }
}
