package p065r;

import E2.l;
import Q2.AbstractC0177v;
import Q2.C0164h;
import p084w.e;
import p3.d;

/* JADX INFO: renamed from: r.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0714h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0164h f10397b;

    public C0714h(e eVar, C0164h c0164h) {
        this.f10396a = eVar;
        this.f10397b = c0164h;
    }

    public final String toString() {
        C0164h c0164h = this.f10397b;
        if (c0164h.f2967h.f(AbstractC0177v.f2994e) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        d.q(16);
        String string = Integer.toString(iHashCode, 16);
        l.d("toString(this, checkRadix(radix))", string);
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.f10396a.a());
        sb.append(", continuation=");
        sb.append(c0164h);
        sb.append(')');
        return sb.toString();
    }
}
