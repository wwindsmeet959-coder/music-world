package p072t;

import D2.c;
import E2.l;
import E2.m;
import P0.k;
import p064q2.y;
import p069s0.J;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: renamed from: t.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0797v extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q[] f10931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0798w f10932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ J f10934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f10935i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0797v(Q[] qArr, C0798w c0798w, int i4, J j4, int[] iArr) {
        super(1);
        this.f10931e = qArr;
        this.f10932f = c0798w;
        this.f10933g = i4;
        this.f10934h = j4;
        this.f10935i = iArr;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        P p4 = (P) obj;
        Q[] qArr = this.f10931e;
        int length = qArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            Q q4 = qArr[i4];
            int i6 = i5 + 1;
            l.b(q4);
            Object objJ = q4.j();
            c0 c0Var = objJ instanceof c0 ? (c0) objJ : null;
            k layoutDirection = this.f10934h.getLayoutDirection();
            C0798w c0798w = this.f10932f;
            c0798w.getClass();
            AbstractC0778b abstractC0778b = c0Var != null ? c0Var.f10842c : null;
            int i7 = this.f10933g;
            P.d(p4, q4, abstractC0778b != null ? abstractC0778b.c(i7 - q4.f10624d, layoutDirection) : c0798w.f10937b.a(0, i7 - q4.f10624d, layoutDirection), this.f10935i[i5]);
            i4++;
            i5 = i6;
        }
        return y.f10150a;
    }
}
