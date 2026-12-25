package V1;

import J.C0103d;
import J.C0127p;
import p009c0.C0518u;
import p031i0.C0621f;

/* JADX INFO: renamed from: V1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0321x implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f5009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f5014k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0321x(C0621f c0621f, String str, String str2, C0518u c0518u, D2.a aVar, int i4, int i5) {
        this.f5007d = 0;
        this.f5012i = c0621f;
        this.f5008e = str;
        this.f5009f = str2;
        this.f5013j = c0518u;
        this.f5014k = aVar;
        this.f5010g = i4;
        this.f5011h = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5007d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f5010g | 1);
                C0621f c0621f = (C0621f) this.f5012i;
                String str = this.f5008e;
                D2.a aVar = (D2.a) this.f5014k;
                android.support.v4.media.session.b.m(c0621f, str, this.f5009f, (C0518u) this.f5013j, aVar, (C0127p) obj, iZ, this.f5011h);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = C0103d.Z(this.f5010g | 1);
                String str2 = this.f5009f;
                D2.e eVar = (D2.e) this.f5014k;
                C0.q(this.f5008e, str2, (String) this.f5012i, (V.q) this.f5013j, eVar, (C0127p) obj, iZ2, this.f5011h);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = C0103d.Z(this.f5010g | 1);
                String str3 = this.f5009f;
                D2.a aVar2 = (D2.a) this.f5014k;
                C0.r(this.f5008e, str3, (V.q) this.f5012i, (String) this.f5013j, aVar2, (C0127p) obj, iZ3, this.f5011h);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0321x(String str, String str2, Object obj, Object obj2, p064q2.e eVar, int i4, int i5, int i6) {
        this.f5007d = i6;
        this.f5008e = str;
        this.f5009f = str2;
        this.f5012i = obj;
        this.f5013j = obj2;
        this.f5014k = eVar;
        this.f5010g = i4;
        this.f5011h = i5;
    }
}
