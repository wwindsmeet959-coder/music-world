package p049n;

import A.w;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import R.a;
import V.q;
import p053o.h0;
import p061q.b;
import p061q.g;
import p061q.o;
import p064q2.y;

/* JADX INFO: renamed from: n.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0638d extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f9036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f9038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f9039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9040k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0638d(h0 h0Var, q qVar, v vVar, w wVar, a aVar, int i4, int i5) {
        super(2);
        this.f9034e = i5;
        this.f9035f = h0Var;
        this.f9036g = qVar;
        this.f9037h = vVar;
        this.f9038i = wVar;
        this.f9039j = aVar;
        this.f9040k = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9034e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f9040k | 1);
                a aVar = (a) this.f9039j;
                h0 h0Var = (h0) this.f9035f;
                v vVar = (v) this.f9037h;
                w wVar = (w) this.f9038i;
                androidx.compose.animation.a.a(h0Var, this.f9036g, vVar, wVar, aVar, (C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f9040k | 1);
                a aVar2 = (a) this.f9039j;
                androidx.compose.animation.a.c((h0) this.f9035f, this.f9036g, (v) this.f9037h, (w) this.f9038i, aVar2, (C0127p) obj, iZ2);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ3 = C0103d.Z(this.f9040k | 1);
                w wVar2 = (w) this.f9039j;
                D2.a aVar3 = (D2.a) this.f9037h;
                q qVar = this.f9036g;
                o.d((g) this.f9035f, aVar3, qVar, (b) this.f9038i, wVar2, (C0127p) obj, iZ3);
                break;
        }
        return y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0638d(g gVar, D2.a aVar, q qVar, b bVar, w wVar, int i4) {
        super(2);
        this.f9034e = 2;
        this.f9035f = gVar;
        this.f9037h = aVar;
        this.f9036g = qVar;
        this.f9038i = bVar;
        this.f9039j = wVar;
        this.f9040k = i4;
    }
}
