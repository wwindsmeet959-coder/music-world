package androidx.compose.foundation;

import D2.f;
import E2.m;
import J.C0127p;
import V.q;
import p013d1.r;
import p057p.C0;
import p065r.C0724m;
import p065r.T;

/* JADX INFO: loaded from: classes.dex */
public final class e extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0 f5726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f5727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0724m f5728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f5729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f5730i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(C0 c4, boolean z3, C0724m c0724m, boolean z4, boolean z5) {
        super(3);
        this.f5726e = c4;
        this.f5727f = z3;
        this.f5728g = c0724m;
        this.f5729h = z4;
        this.f5730i = z5;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(1478351300);
        C0 c4 = this.f5726e;
        boolean z3 = this.f5727f;
        C0724m c0724m = this.f5728g;
        boolean z4 = this.f5729h;
        boolean z5 = this.f5730i;
        q qVarC = r.l(new ScrollSemanticsElement(c4, z3, c0724m, z4, z5), c4, z5 ? T.f10318d : T.f10319e, z4, z3, c0724m, c4.f9745c, c0127p).c(new ScrollingLayoutElement(this.f5726e, this.f5727f, this.f5730i));
        c0127p.q(false);
        return qVarC;
    }
}
