package p072t;

import D2.c;
import E2.l;
import E2.m;
import E2.u;
import java.util.List;
import p064q2.y;
import p069s0.G;
import p069s0.J;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: renamed from: t.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0792p extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q[] f10915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f10916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J f10917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f10918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f10919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0793q f10920j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0792p(Q[] qArr, List list, J j4, u uVar, u uVar2, C0793q c0793q) {
        super(1);
        this.f10915e = qArr;
        this.f10916f = list;
        this.f10917g = j4;
        this.f10918h = uVar;
        this.f10919i = uVar2;
        this.f10920j = c0793q;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        P p4 = (P) obj;
        Q[] qArr = this.f10915e;
        int length = qArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            Q q4 = qArr[i5];
            l.c("null cannot be cast to non-null type androidx.compose.ui.layout.Placeable", q4);
            AbstractC0790n.b(p4, q4, (G) this.f10916f.get(i4), this.f10917g.getLayoutDirection(), this.f10918h.f879d, this.f10919i.f879d, this.f10920j.f10921a);
            i5++;
            i4++;
        }
        return y.f10150a;
    }
}
