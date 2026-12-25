package F;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p009c0.C0518u;
import p057p.InterfaceC0671a0;
import p057p.Z;

/* JADX INFO: renamed from: F.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0062f implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0102c0 f929c;

    public C0062f(boolean z3, float f4, InterfaceC0102c0 interfaceC0102c0) {
        this.f927a = z3;
        this.f928b = f4;
        this.f929c = interfaceC0102c0;
    }

    @Override // p057p.Z
    public final InterfaceC0671a0 a(p068s.i iVar, C0127p c0127p) {
        long jB;
        c0127p.V(988743187);
        z zVar = (z) c0127p.l(B.f885a);
        InterfaceC0102c0 interfaceC0102c0 = this.f929c;
        if (((C0518u) interfaceC0102c0.getValue()).f7301a != 16) {
            c0127p.V(-303571590);
            c0127p.q(false);
            jB = ((C0518u) interfaceC0102c0.getValue()).f7301a;
        } else {
            c0127p.V(-303521246);
            jB = zVar.b(c0127p);
            c0127p.q(false);
        }
        InterfaceC0102c0 interfaceC0102c0R = C0103d.R(new C0518u(jB), c0127p);
        InterfaceC0102c0 interfaceC0102c0R2 = C0103d.R(zVar.a(c0127p), c0127p);
        c0127p.V(331259447);
        ViewGroup viewGroupB = C.b((View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f));
        boolean zG = c0127p.g(iVar) | c0127p.g(this) | c0127p.g(viewGroupB);
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (zG || objL == obj) {
            objL = new C0057a(this.f927a, this.f928b, interfaceC0102c0R, interfaceC0102c0R2, viewGroupB);
            c0127p.f0(objL);
        }
        C0057a c0057a = (C0057a) objL;
        c0127p.q(false);
        boolean zG2 = c0127p.g(iVar) | c0127p.i(c0057a);
        Object objL2 = c0127p.L();
        if (zG2 || objL2 == obj) {
            objL2 = new C0063g(iVar, c0057a, null);
            c0127p.f0(objL2);
        }
        C0103d.h(c0057a, iVar, (D2.e) objL2, c0127p);
        c0127p.q(false);
        return c0057a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0062f)) {
            return false;
        }
        C0062f c0062f = (C0062f) obj;
        return this.f927a == c0062f.f927a && P0.e.a(this.f928b, c0062f.f928b) && this.f929c.equals(c0062f.f929c);
    }

    public final int hashCode() {
        return this.f929c.hashCode() + p046m0.a.a(this.f928b, Boolean.hashCode(this.f927a) * 31, 31);
    }
}
