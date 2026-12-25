package androidx.compose.ui.graphics;

import A.J;
import E2.l;
import V.p;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.K;
import p009c0.P;
import p009c0.Q;
import p009c0.U;
import p077u0.AbstractC0807f;
import p077u0.S;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f5853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final K f5855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f5856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f5857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5858q;

    public GraphicsLayerElement(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, long j4, P p4, boolean z3, K k4, long j5, long j6, int i4) {
        this.f5842a = f4;
        this.f5843b = f5;
        this.f5844c = f6;
        this.f5845d = f7;
        this.f5846e = f8;
        this.f5847f = f9;
        this.f5848g = f10;
        this.f5849h = f11;
        this.f5850i = f12;
        this.f5851j = f13;
        this.f5852k = j4;
        this.f5853l = p4;
        this.f5854m = z3;
        this.f5855n = k4;
        this.f5856o = j5;
        this.f5857p = j6;
        this.f5858q = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        if (Float.compare(this.f5842a, graphicsLayerElement.f5842a) != 0 || Float.compare(this.f5843b, graphicsLayerElement.f5843b) != 0 || Float.compare(this.f5844c, graphicsLayerElement.f5844c) != 0 || Float.compare(this.f5845d, graphicsLayerElement.f5845d) != 0 || Float.compare(this.f5846e, graphicsLayerElement.f5846e) != 0 || Float.compare(this.f5847f, graphicsLayerElement.f5847f) != 0 || Float.compare(this.f5848g, graphicsLayerElement.f5848g) != 0 || Float.compare(this.f5849h, graphicsLayerElement.f5849h) != 0 || Float.compare(this.f5850i, graphicsLayerElement.f5850i) != 0 || Float.compare(this.f5851j, graphicsLayerElement.f5851j) != 0) {
            return false;
        }
        int i4 = U.f7258c;
        return this.f5852k == graphicsLayerElement.f5852k && l.a(this.f5853l, graphicsLayerElement.f5853l) && this.f5854m == graphicsLayerElement.f5854m && l.a(this.f5855n, graphicsLayerElement.f5855n) && C0518u.d(this.f5856o, graphicsLayerElement.f5856o) && C0518u.d(this.f5857p, graphicsLayerElement.f5857p) && AbstractC0514p.p(this.f5858q, graphicsLayerElement.f5858q);
    }

    @Override // p077u0.S
    public final p f() {
        Q q4 = new Q();
        q4.f7245q = this.f5842a;
        q4.f7246r = this.f5843b;
        q4.f7247s = this.f5844c;
        q4.f7248t = this.f5845d;
        q4.f7249u = this.f5846e;
        q4.f7250v = this.f5847f;
        q4.f7251w = this.f5848g;
        q4.f7252x = this.f5849h;
        q4.f7253y = this.f5850i;
        q4.f7254z = this.f5851j;
        q4.f7239A = this.f5852k;
        q4.f7240B = this.f5853l;
        q4.f7241C = this.f5854m;
        q4.D = this.f5855n;
        q4.E = this.f5856o;
        q4.f7242F = this.f5857p;
        q4.f7243G = this.f5858q;
        q4.f7244H = new J(13, q4);
        return q4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        Q q4 = (Q) pVar;
        q4.f7245q = this.f5842a;
        q4.f7246r = this.f5843b;
        q4.f7247s = this.f5844c;
        q4.f7248t = this.f5845d;
        q4.f7249u = this.f5846e;
        q4.f7250v = this.f5847f;
        q4.f7251w = this.f5848g;
        q4.f7252x = this.f5849h;
        q4.f7253y = this.f5850i;
        q4.f7254z = this.f5851j;
        q4.f7239A = this.f5852k;
        q4.f7240B = this.f5853l;
        q4.f7241C = this.f5854m;
        q4.D = this.f5855n;
        q4.E = this.f5856o;
        q4.f7242F = this.f5857p;
        q4.f7243G = this.f5858q;
        Z z3 = AbstractC0807f.t(q4, 2).f11291p;
        if (z3 != null) {
            z3.q1(q4.f7244H, true);
        }
    }

    public final int hashCode() {
        int iA = p046m0.a.a(this.f5851j, p046m0.a.a(this.f5850i, p046m0.a.a(this.f5849h, p046m0.a.a(this.f5848g, p046m0.a.a(this.f5847f, p046m0.a.a(this.f5846e, p046m0.a.a(this.f5845d, p046m0.a.a(this.f5844c, p046m0.a.a(this.f5843b, Float.hashCode(this.f5842a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i4 = U.f7258c;
        int iB = p046m0.a.b((this.f5853l.hashCode() + p046m0.a.c(iA, this.f5852k, 31)) * 31, 31, this.f5854m);
        K k4 = this.f5855n;
        int iHashCode = (iB + (k4 == null ? 0 : k4.hashCode())) * 31;
        int i5 = C0518u.f7300i;
        return Integer.hashCode(this.f5858q) + p046m0.a.c(p046m0.a.c(iHashCode, this.f5856o, 31), this.f5857p, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f5842a);
        sb.append(", scaleY=");
        sb.append(this.f5843b);
        sb.append(", alpha=");
        sb.append(this.f5844c);
        sb.append(", translationX=");
        sb.append(this.f5845d);
        sb.append(", translationY=");
        sb.append(this.f5846e);
        sb.append(", shadowElevation=");
        sb.append(this.f5847f);
        sb.append(", rotationX=");
        sb.append(this.f5848g);
        sb.append(", rotationY=");
        sb.append(this.f5849h);
        sb.append(", rotationZ=");
        sb.append(this.f5850i);
        sb.append(", cameraDistance=");
        sb.append(this.f5851j);
        sb.append(", transformOrigin=");
        sb.append((Object) U.c(this.f5852k));
        sb.append(", shape=");
        sb.append(this.f5853l);
        sb.append(", clip=");
        sb.append(this.f5854m);
        sb.append(", renderEffect=");
        sb.append(this.f5855n);
        sb.append(", ambientShadowColor=");
        p046m0.a.i(this.f5856o, ", spotShadowColor=", sb);
        sb.append((Object) C0518u.j(this.f5857p));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f5858q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
