package p009c0;

import A.J;
import A.w;
import V.p;
import p046m0.a;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p077u0.InterfaceC0823w;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f7239A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public P f7240B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f7241C;
    public K D;
    public long E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f7242F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f7243G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public J f7244H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7245q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f7246r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f7247s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f7248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f7249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f7250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f7251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f7252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f7253y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f7254z;

    @Override // p077u0.InterfaceC0823w
    public final I e(p069s0.J j4, G g4, long j5) {
        p069s0.Q qC = g4.c(j5);
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new w(qC, this, 15));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f7245q);
        sb.append(", scaleY=");
        sb.append(this.f7246r);
        sb.append(", alpha = ");
        sb.append(this.f7247s);
        sb.append(", translationX=");
        sb.append(this.f7248t);
        sb.append(", translationY=");
        sb.append(this.f7249u);
        sb.append(", shadowElevation=");
        sb.append(this.f7250v);
        sb.append(", rotationX=");
        sb.append(this.f7251w);
        sb.append(", rotationY=");
        sb.append(this.f7252x);
        sb.append(", rotationZ=");
        sb.append(this.f7253y);
        sb.append(", cameraDistance=");
        sb.append(this.f7254z);
        sb.append(", transformOrigin=");
        sb.append((Object) U.c(this.f7239A));
        sb.append(", shape=");
        sb.append(this.f7240B);
        sb.append(", clip=");
        sb.append(this.f7241C);
        sb.append(", renderEffect=");
        sb.append(this.D);
        sb.append(", ambientShadowColor=");
        a.i(this.E, ", spotShadowColor=", sb);
        a.i(this.f7242F, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.f7243G + ')'));
        sb.append(')');
        return sb.toString();
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
