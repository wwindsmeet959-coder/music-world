package p080v;

import A.z;
import C.C0017a;
import I0.C0091h;
import J.C0103d;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.W;
import J.Y0;
import R.a;
import S.c;
import S.k;
import S.l;
import S.m;
import androidx.media3.exoplayer.RendererCapabilities;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class N implements k, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f11566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f11567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f11568c;

    public N(k kVar, Map map) {
        K k4 = new K(kVar, 0);
        Y0 y3 = m.f3081a;
        this.f11566a = new l(map, k4);
        this.f11567b = C0103d.N(null, W.f1975i);
        this.f11568c = new LinkedHashSet();
    }

    @Override // S.k
    public final boolean a(Object obj) {
        return this.f11566a.a(obj);
    }

    @Override // S.k
    public final Object b(String str) {
        return this.f11566a.b(str);
    }

    @Override // S.c
    public final void c(Object obj) {
        c cVar = (c) this.f11567b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        cVar.c(obj);
    }

    @Override // S.k
    public final C0091h d(String str, z zVar) {
        return this.f11566a.d(str, zVar);
    }

    @Override // S.c
    public final void e(Object obj, a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-697180401);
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
            c cVar = (c) this.f11567b.getValue();
            if (cVar == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            cVar.e(obj, aVar, c0127p, i5 & 126);
            boolean zI = c0127p.i(this) | c0127p.i(obj);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new M(this, obj, 0);
                c0127p.f0(objL);
            }
            C0103d.c(obj, (D2.c) objL, c0127p);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(this, obj, aVar, i4, 5);
        }
    }
}
