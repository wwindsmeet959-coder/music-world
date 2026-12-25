package p072t;

import D2.c;
import E2.m;
import P0.k;
import V.d;
import p064q2.y;
import p069s0.G;
import p069s0.J;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: renamed from: t.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0791o extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f10908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G f10909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J f10910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0793q f10913j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0791o(Q q4, G g4, J j4, int i4, int i5, C0793q c0793q) {
        super(1);
        this.f10908e = q4;
        this.f10909f = g4;
        this.f10910g = j4;
        this.f10911h = i4;
        this.f10912i = i5;
        this.f10913j = c0793q;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        k layoutDirection = this.f10910g.getLayoutDirection();
        d dVar = this.f10913j.f10921a;
        AbstractC0790n.b((P) obj, this.f10908e, this.f10909f, layoutDirection, this.f10911h, this.f10912i, dVar);
        return y.f10150a;
    }
}
