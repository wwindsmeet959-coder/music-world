package p049n;

import A.w;
import D2.a;
import D2.e;
import D2.f;
import E2.m;
import J.C0103d;
import J.C0127p;
import V.q;
import java.io.Serializable;
import p013d1.S;
import p061q.b;
import p061q.n;
import p061q.o;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9051e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f9052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f9053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f9054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f9055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f9056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f9057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Serializable f9058l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(String str, boolean z3, b bVar, q qVar, f fVar, a aVar, int i4) {
        super(2);
        this.f9058l = str;
        this.f9053g = z3;
        this.f9056j = bVar;
        this.f9052f = qVar;
        this.f9057k = fVar;
        this.f9054h = (m) aVar;
        this.f9055i = i4;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [D2.a, E2.m] */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9051e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f9055i | 1);
                R.a aVar = (R.a) this.f9054h;
                v vVar = (v) this.f9056j;
                w wVar = (w) this.f9057k;
                androidx.compose.animation.a.b(this.f9053g, this.f9052f, vVar, wVar, (String) this.f9058l, aVar, (C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f9055i | 1);
                R.a aVar2 = (R.a) this.f9054h;
                w wVar2 = (w) this.f9058l;
                q qVar = this.f9052f;
                S.b((n) this.f9056j, (a) this.f9057k, wVar2, qVar, this.f9053g, aVar2, (C0127p) obj, iZ2);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ3 = C0103d.Z(this.f9055i | 1);
                ?? r6 = (m) this.f9054h;
                b bVar = (b) this.f9056j;
                q qVar2 = this.f9052f;
                o.b((String) this.f9058l, this.f9053g, bVar, qVar2, (f) this.f9057k, r6, (C0127p) obj, iZ3);
                break;
        }
        return y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, a aVar, w wVar, q qVar, boolean z3, R.a aVar2, int i4) {
        super(2);
        this.f9056j = nVar;
        this.f9057k = aVar;
        this.f9058l = wVar;
        this.f9052f = qVar;
        this.f9053g = z3;
        this.f9054h = aVar2;
        this.f9055i = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z3, q qVar, v vVar, w wVar, String str, R.a aVar, int i4) {
        super(2);
        this.f9053g = z3;
        this.f9052f = qVar;
        this.f9056j = vVar;
        this.f9057k = wVar;
        this.f9058l = str;
        this.f9054h = aVar;
        this.f9055i = i4;
    }
}
