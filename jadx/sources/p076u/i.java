package p076u;

import C.C0028l;
import D2.c;
import E2.l;
import I0.C0091h;
import J.C0127p;
import J.C0133s0;
import R.f;
import S0.q;
import androidx.media3.exoplayer.RendererCapabilities;
import p013d1.r;
import p080v.C0845f;
import p080v.C0847h;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f10983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0028l f10986d;

    public i(w wVar, g gVar, c cVar, C0028l c0028l) {
        this.f10983a = wVar;
        this.f10984b = gVar;
        this.f10985c = cVar;
        this.f10986d = c0028l;
    }

    public final void a(int i4, Object obj, C0127p c0127p, int i5) {
        int i6;
        c0127p.X(-462424778);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.e(i4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.i(obj) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(this) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            r.a(obj, i4, this.f10983a.f11105r, f.b(-824725566, new q(this, i4, 3), c0127p), c0127p, ((i6 >> 3) & 14) | 3072 | ((i6 << 3) & 112));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new h(this, i4, obj, i5);
        }
    }

    public final Object b(int i4) {
        g gVar = this.f10984b;
        gVar.getClass();
        C0847h c0847hD = gVar.f10978a.d(i4);
        int i5 = i4 - c0847hD.f11606a;
        C0091h c0091h = c0847hD.f11608c;
        return ((c) c0091h.f1745f).invoke(Integer.valueOf(i5));
    }

    public final int c() {
        g gVar = this.f10984b;
        gVar.getClass();
        return gVar.f10978a.f507e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(int i4) {
        Object obj;
        Object objInvoke;
        C0028l c0028l = this.f10986d;
        int i5 = i4 - c0028l.f507e;
        if (i5 >= 0) {
            Object[] objArr = (Object[]) c0028l.f509g;
            l.e("<this>", objArr);
            if (i5 <= objArr.length - 1) {
                obj = objArr[i5];
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        g gVar = this.f10984b;
        gVar.getClass();
        C0847h c0847hD = gVar.f10978a.d(i4);
        int i6 = i4 - c0847hD.f11606a;
        c cVar = (c) c0847hD.f11608c.f1744e;
        return (cVar == null || (objInvoke = cVar.invoke(Integer.valueOf(i6))) == null) ? new C0845f(i4) : objInvoke;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return l.a(this.f10984b, ((i) obj).f10984b);
    }

    public final int hashCode() {
        return this.f10984b.hashCode();
    }
}
