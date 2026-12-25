package androidx.compose.ui.draw;

import A.J;
import E2.l;
import P0.e;
import V.p;
import p009c0.C0512n;
import p009c0.C0518u;
import p009c0.P;
import p077u0.AbstractC0807f;
import p077u0.S;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f5823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5826e;

    public ShadowGraphicsLayerElement(float f4, P p4, boolean z3, long j4, long j5) {
        this.f5822a = f4;
        this.f5823b = p4;
        this.f5824c = z3;
        this.f5825d = j4;
        this.f5826e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return e.a(this.f5822a, shadowGraphicsLayerElement.f5822a) && l.a(this.f5823b, shadowGraphicsLayerElement.f5823b) && this.f5824c == shadowGraphicsLayerElement.f5824c && C0518u.d(this.f5825d, shadowGraphicsLayerElement.f5825d) && C0518u.d(this.f5826e, shadowGraphicsLayerElement.f5826e);
    }

    @Override // p077u0.S
    public final p f() {
        return new C0512n(new J(12, this));
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0512n c0512n = (C0512n) pVar;
        c0512n.f7282q = new J(12, this);
        Z z3 = AbstractC0807f.t(c0512n, 2).f11291p;
        if (z3 != null) {
            z3.q1(c0512n.f7282q, true);
        }
    }

    public final int hashCode() {
        int iB = p046m0.a.b((this.f5823b.hashCode() + (Float.hashCode(this.f5822a) * 31)) * 31, 31, this.f5824c);
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f5826e) + p046m0.a.c(iB, this.f5825d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) e.b(this.f5822a));
        sb.append(", shape=");
        sb.append(this.f5823b);
        sb.append(", clip=");
        sb.append(this.f5824c);
        sb.append(", ambientColor=");
        p046m0.a.i(this.f5825d, ", spotColor=", sb);
        sb.append((Object) C0518u.j(this.f5826e));
        sb.append(')');
        return sb.toString();
    }
}
