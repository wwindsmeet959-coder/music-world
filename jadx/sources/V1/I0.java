package V1;

import J.C0103d;
import J.C0127p;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3913d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f3916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f3917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.q f3918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3921l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ I0(C0621f c0621f, String str, String str2, String str3, D2.a aVar, boolean z3, V.q qVar, int i4) {
        this.f3920k = c0621f;
        this.f3914e = str;
        this.f3915f = str2;
        this.f3916g = str3;
        this.f3921l = aVar;
        this.f3917h = z3;
        this.f3918i = qVar;
        this.f3919j = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3913d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f3919j | 1);
                String str = (String) this.f3921l;
                V.q qVar = this.f3918i;
                p3.l.g(this.f3914e, this.f3915f, this.f3916g, (String) this.f3920k, this.f3917h, str, qVar, (C0127p) obj, iZ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = C0103d.Z(this.f3919j | 1);
                C0621f c0621f = (C0621f) this.f3920k;
                String str2 = this.f3914e;
                boolean z3 = this.f3917h;
                V.q qVar2 = this.f3918i;
                p000a.a.N(c0621f, str2, this.f3915f, this.f3916g, (D2.a) this.f3921l, z3, qVar2, (C0127p) obj, iZ2);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ I0(String str, String str2, String str3, String str4, boolean z3, String str5, V.q qVar, int i4) {
        this.f3914e = str;
        this.f3915f = str2;
        this.f3916g = str3;
        this.f3920k = str4;
        this.f3917h = z3;
        this.f3921l = str5;
        this.f3918i = qVar;
        this.f3919j = i4;
    }
}
