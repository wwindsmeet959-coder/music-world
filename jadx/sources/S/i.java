package S;

import A.A;
import C.C0017a;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import androidx.media3.exoplayer.RendererCapabilities;
import java.util.LinkedHashMap;
import java.util.Map;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A f3071d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f3072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f3073b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f3074c;

    static {
        d dVar = d.f3054f;
        e eVar = e.f3057f;
        A a3 = o.f3082a;
        f3071d = new A(dVar, eVar, 7);
    }

    public i(Map map) {
        this.f3072a = map;
    }

    @Override // S.c
    public final void c(Object obj) {
        f fVar = (f) this.f3073b.get(obj);
        if (fVar != null) {
            fVar.f3061b = false;
        } else {
            this.f3072a.remove(obj);
        }
    }

    @Override // S.c
    public final void e(Object obj, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1198538093);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(this) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.Y(obj);
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (objL == obj2) {
                k kVar = this.f3074c;
                if (!(kVar != null ? kVar.a(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objL = new f(this, obj);
                c0127p.f0(objL);
            }
            f fVar = (f) objL;
            C0103d.a(m.f3081a.a(fVar.f3062c), aVar, c0127p, (i5 & 112) | 8);
            y yVar = y.f10150a;
            boolean zI = c0127p.i(this) | c0127p.i(obj) | c0127p.i(fVar);
            Object objL2 = c0127p.L();
            if (zI || objL2 == obj2) {
                objL2 = new h(this, obj, fVar, 0);
                c0127p.f0(objL2);
            }
            C0103d.c(yVar, (D2.c) objL2, c0127p);
            if (c0127p.f2083x && c0127p.f2049F.f1855i == c0127p.f2084y) {
                c0127p.f2084y = -1;
                c0127p.f2083x = false;
            }
            c0127p.q(false);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(this, obj, aVar, i4, 2);
        }
    }
}
