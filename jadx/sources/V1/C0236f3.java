package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Palette;
import java.io.Serializable;

/* JADX INFO: renamed from: V1.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0236f3 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4584d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Serializable f4589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4591k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0236f3(String str, String str2, boolean z3, boolean z4, D2.c cVar, int i4, int i5) {
        this.f4589i = str;
        this.f4590j = str2;
        this.f4585e = z3;
        this.f4586f = z4;
        this.f4591k = cVar;
        this.f4587g = i4;
        this.f4588h = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4584d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                int iZ = C0103d.Z(this.f4588h | 1);
                p046m0.d.l(this.f4585e, this.f4586f, (float[]) this.f4589i, (Palette) this.f4590j, (V.q) this.f4591k, this.f4587g, c0127p, iZ);
                break;
            default:
                int iZ2 = C0103d.Z(this.f4587g | 1);
                p3.l.k((String) this.f4589i, (String) this.f4590j, this.f4585e, this.f4586f, (D2.c) this.f4591k, c0127p, iZ2, this.f4588h);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: float[] */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0236f3(boolean z3, boolean z4, float[] fArr, Palette palette, V.q qVar, int i4, int i5) {
        this.f4585e = z3;
        this.f4586f = z4;
        this.f4589i = fArr;
        this.f4590j = palette;
        this.f4591k = qVar;
        this.f4587g = i4;
        this.f4588h = i5;
    }
}
