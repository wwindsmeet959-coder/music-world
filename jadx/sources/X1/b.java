package X1;

import A.z;
import E2.l;
import J.A0;
import J.C0103d;
import J.C0116j0;
import J.W;
import P0.k;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import p005b0.f;
import p009c0.AbstractC0502d;
import p009c0.C0510l;
import p009c0.r;
import p064q2.n;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p027h0.b implements A0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f5249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0116j0 f5250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0116j0 f5251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f5252k;

    public b(Drawable drawable) {
        l.e("drawable", drawable);
        this.f5249h = drawable;
        W w3 = W.f1975i;
        this.f5250i = C0103d.N(0, w3);
        Object obj = d.f5254a;
        this.f5251j = C0103d.N(new f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : p3.d.m(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), w3);
        this.f5252k = p064q2.a.d(new z(17, this));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.graphics.drawable.Drawable */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // J.A0
    public final void a() {
        Drawable.Callback callback = (Drawable.Callback) this.f5252k.getValue();
        Drawable drawable = this.f5249h;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // p027h0.b
    public final void b(float f4) {
        this.f5249h.setAlpha(E1.b.C(G2.a.H(f4 * 255), 0, 255));
    }

    @Override // J.A0
    public final void c() {
        d();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: android.graphics.drawable.Drawable */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // J.A0
    public final void d() {
        Drawable drawable = this.f5249h;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // p027h0.b
    public final void e(C0510l c0510l) {
        this.f5249h.setColorFilter(c0510l != null ? c0510l.f7278a : null);
    }

    @Override // p027h0.b
    public final void f(k kVar) {
        int i4;
        l.e("layoutDirection", kVar);
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            i4 = 1;
            if (iOrdinal != 1) {
                throw new B1.c();
            }
        } else {
            i4 = 0;
        }
        this.f5249h.setLayoutDirection(i4);
    }

    @Override // p027h0.b
    public final long h() {
        return ((f) this.f5251j.getValue()).f7074a;
    }

    @Override // p027h0.b
    public final void i(F f4) {
        p015e0.b bVar = f4.f11158d;
        r rVarJ = bVar.f7680e.j();
        ((Number) this.f5250i.getValue()).intValue();
        int iH = G2.a.H(f.e(bVar.b()));
        int iH2 = G2.a.H(f.b(bVar.b()));
        Drawable drawable = this.f5249h;
        drawable.setBounds(0, 0, iH, iH2);
        try {
            rVarJ.n();
            drawable.draw(AbstractC0502d.a(rVarJ));
        } finally {
            rVarJ.l();
        }
    }
}
