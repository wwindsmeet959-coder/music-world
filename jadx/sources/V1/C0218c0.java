package V1;

import J.C0103d;
import J.C0127p;
import p009c0.C0518u;
import p031i0.C0621f;

/* JADX INFO: renamed from: V1.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0218c0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4491d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0621f f4492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f4494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0518u f4495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D2.a f4496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4499l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0218c0(C0621f c0621f, String str, C0621f c0621f2, boolean z3, C0518u c0518u, D2.a aVar, int i4, int i5) {
        this.f4492e = c0621f;
        this.f4493f = str;
        this.f4499l = c0621f2;
        this.f4494g = z3;
        this.f4495h = c0518u;
        this.f4496i = aVar;
        this.f4497j = i4;
        this.f4498k = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4491d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f4497j | 1);
                boolean z3 = this.f4494g;
                C0.t(this.f4493f, this.f4496i, (V.q) this.f4499l, this.f4492e, this.f4495h, z3, (C0127p) obj, iZ, this.f4498k);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = C0103d.Z(this.f4497j | 1);
                C0621f c0621f = this.f4492e;
                D2.a aVar = this.f4496i;
                android.support.v4.media.session.b.f(c0621f, this.f4493f, (C0621f) this.f4499l, this.f4494g, this.f4495h, aVar, (C0127p) obj, iZ2, this.f4498k);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0218c0(String str, D2.a aVar, V.q qVar, C0621f c0621f, C0518u c0518u, boolean z3, int i4, int i5) {
        this.f4493f = str;
        this.f4496i = aVar;
        this.f4499l = qVar;
        this.f4492e = c0621f;
        this.f4495h = c0518u;
        this.f4494g = z3;
        this.f4497j = i4;
        this.f4498k = i5;
    }
}
