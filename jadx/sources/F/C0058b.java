package F;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import p009c0.AbstractC0502d;
import p077u0.AbstractC0807f;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0058b extends y implements s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public r f919A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public u f920B;

    @Override // V.p
    public final void B0() {
        r rVar = this.f919A;
        if (rVar != null) {
            i0();
            A.A a3 = rVar.f969g;
            u uVar = (u) ((LinkedHashMap) a3.f1e).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) a3.f1e;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f968f.add(uVar);
            }
        }
    }

    @Override // F.y
    public final void I0(p068s.k kVar, long j4, float f4) {
        r rVarA = this.f919A;
        if (rVarA == null) {
            rVarA = C.a(C.b((View) AbstractC0807f.i(this, AndroidCompositionLocals_androidKt.f5875f)));
            this.f919A = rVarA;
            E2.l.b(rVarA);
        }
        u uVarA = rVarA.a(this);
        int iH = G2.a.H(f4);
        long jP = this.f989t.p();
        C0064h c0064h = (C0064h) this.f990u.a();
        uVarA.b(kVar, this.f987r, j4, iH, jP, c0064h.f937d, new A.z(6, this));
        this.f920B = uVarA;
        AbstractC0807f.n(this);
    }

    @Override // F.y
    public final void J0(p077u0.F f4) {
        p009c0.r rVarJ = f4.f11158d.f7680e.j();
        u uVar = this.f920B;
        if (uVar != null) {
            uVar.e(this.f993x, this.f989t.p(), ((C0064h) this.f990u.a()).f937d);
            uVar.draw(AbstractC0502d.a(rVarJ));
        }
    }

    @Override // F.y
    public final void L0(p068s.k kVar) {
        u uVar = this.f920B;
        if (uVar != null) {
            uVar.d();
        }
    }

    @Override // F.s
    public final void i0() {
        this.f920B = null;
        AbstractC0807f.n(this);
    }
}
