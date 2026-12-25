package p072t;

import D2.c;
import E2.l;
import E2.m;
import P0.k;
import p064q2.y;
import p069s0.J;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class L extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f10772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Q[] f10776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N f10777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J f10779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int[] f10780m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(int[] iArr, int i4, int i5, int i6, Q[] qArr, N n4, int i7, J j4, int[] iArr2) {
        super(1);
        this.f10772e = iArr;
        this.f10773f = i4;
        this.f10774g = i5;
        this.f10775h = i6;
        this.f10776i = qArr;
        this.f10777j = n4;
        this.f10778k = i7;
        this.f10779l = j4;
        this.f10780m = iArr2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        AbstractC0778b abstractC0778b;
        P p4 = (P) obj;
        int[] iArr = this.f10772e;
        int i4 = iArr != null ? iArr[this.f10773f] : 0;
        int i5 = this.f10774g;
        for (int i6 = i5; i6 < this.f10775h; i6++) {
            Q q4 = this.f10776i[i6];
            l.b(q4);
            Object objJ = q4.j();
            c0 c0Var = objJ instanceof c0 ? (c0) objJ : null;
            this.f10779l.getLayoutDirection();
            N n4 = this.f10777j;
            if (c0Var != null) {
                n4.getClass();
                abstractC0778b = c0Var.f10842c;
                if (abstractC0778b == null) {
                    abstractC0778b = n4.f10788d;
                }
            } else {
                abstractC0778b = n4.f10788d;
            }
            n4.getClass();
            P.d(p4, q4, this.f10780m[i6 - i5], abstractC0778b.c(this.f10778k - q4.m0(), k.f2771d) + i4);
        }
        return y.f10150a;
    }
}
