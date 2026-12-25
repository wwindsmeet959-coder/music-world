package p090y;

import A.A;
import C.X;
import C.g0;
import D2.c;
import J0.k;
import J0.w;
import java.util.ArrayList;
import java.util.List;
import p067r2.l;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0914b0 f12571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f12572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f12573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0 f12576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J0 f12577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I0 f12578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N f12579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final T f12580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f12581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12582l;

    public r0(C0914b0 c0914b0, X x3, w wVar, boolean z3, boolean z4, g0 g0Var, J0 j4, I0 i1, N n4, A a3, int i4) {
        U u4 = X.f12368a;
        this.f12571a = c0914b0;
        this.f12572b = x3;
        this.f12573c = wVar;
        this.f12574d = z3;
        this.f12575e = z4;
        this.f12576f = g0Var;
        this.f12577g = j4;
        this.f12578h = i1;
        this.f12579i = n4;
        this.f12580j = u4;
        this.f12581k = a3;
        this.f12582l = i4;
    }

    public final void a(List list) {
        A a3 = this.f12571a.f12397d;
        ArrayList arrayListZ = l.Z(list);
        arrayListZ.add(0, new k());
        this.f12581k.invoke(a3.s(arrayListZ));
    }
}
