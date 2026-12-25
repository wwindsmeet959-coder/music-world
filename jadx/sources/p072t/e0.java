package p072t;

import E2.l;
import J.F;
import P0.a;
import V.h;
import androidx.media3.common.util.Log;
import java.io.Serializable;
import java.util.List;
import p067r2.u;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.InterfaceC0766o;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements H, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0781e f10846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f10847b;

    public e0(InterfaceC0781e interfaceC0781e, h hVar) {
        this.f10846a = interfaceC0781e;
        this.f10847b = hVar;
    }

    @Override // p069s0.H
    public final int a(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10846a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iS, i4);
        int size = list.size();
        int iMax = 0;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            G g4 = (G) list.get(i5);
            float fG = AbstractC0778b.g(AbstractC0778b.f(g4));
            if (fG == 0.0f) {
                int iMin2 = Math.min(g4.i0(Log.LOG_LEVEL_OFF), i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i4 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g4.j0(iMin2));
            } else if (fG > 0.0f) {
                f4 += fG;
            }
        }
        int iRound = f4 == 0.0f ? 0 : i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i4 - iMin, 0) / f4);
        int size2 = list.size();
        for (int i6 = 0; i6 < size2; i6++) {
            G g5 = (G) list.get(i6);
            float fG2 = AbstractC0778b.g(AbstractC0778b.f(g5));
            if (fG2 > 0.0f) {
                iMax = Math.max(iMax, g5.j0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p069s0.H
    public final int b(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10846a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i5 = 0;
        float f4 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            G g4 = (G) list.get(i6);
            float fG = AbstractC0778b.g(AbstractC0778b.f(g4));
            int iF0 = g4.f0(i4);
            if (fG == 0.0f) {
                i5 += iF0;
            } else if (fG > 0.0f) {
                f4 += fG;
                iMax = Math.max(iMax, Math.round(iF0 / fG));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f4) + i5;
    }

    @Override // p072t.b0
    public final long c(boolean z3, int i4, int i5, int i6) {
        return d0.a(z3, i4, i5, i6);
    }

    @Override // p072t.b0
    public final int d(Q q4) {
        return q4.f10625e;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        return AbstractC0778b.i(this, a.j(j5), a.i(j5), a.h(j5), a.g(j5), j4.S(this.f10846a.a()), j4, list, new Q[list.size()], 0, list.size(), null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return l.a(this.f10846a, e0Var.f10846a) && l.a(this.f10847b, e0Var.f10847b);
    }

    @Override // p069s0.H
    public final int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10846a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i5 = 0;
        float f4 = 0.0f;
        for (int i6 = 0; i6 < size; i6++) {
            G g4 = (G) list.get(i6);
            float fG = AbstractC0778b.g(AbstractC0778b.f(g4));
            int iI0 = g4.i0(i4);
            if (fG == 0.0f) {
                i5 += iI0;
            } else if (fG > 0.0f) {
                f4 += fG;
                iMax = Math.max(iMax, Math.round(iI0 / fG));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f4) + i5;
    }

    @Override // p072t.b0
    public final void g(int i4, J j4, int[] iArr, int[] iArr2) {
        this.f10846a.b(j4, i4, iArr, j4.getLayoutDirection(), iArr2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: int[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p072t.b0
    public final I h(Q[] qArr, J j4, int[] iArr, int i4, int i5, int[] iArr2, int i6, int i7, int i8) {
        return j4.R(i4, i5, u.f10571d, new F((Object) qArr, (Object) this, i5, (Serializable) iArr, 3));
    }

    public final int hashCode() {
        return Float.hashCode(this.f10847b.f3680a) + (this.f10846a.hashCode() * 31);
    }

    @Override // p072t.b0
    public final int i(Q q4) {
        return q4.f10624d;
    }

    @Override // p069s0.H
    public final int j(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10846a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iS, i4);
        int size = list.size();
        int iMax = 0;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            G g4 = (G) list.get(i5);
            float fG = AbstractC0778b.g(AbstractC0778b.f(g4));
            if (fG == 0.0f) {
                int iMin2 = Math.min(g4.i0(Log.LOG_LEVEL_OFF), i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i4 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g4.d(iMin2));
            } else if (fG > 0.0f) {
                f4 += fG;
            }
        }
        int iRound = f4 == 0.0f ? 0 : i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i4 - iMin, 0) / f4);
        int size2 = list.size();
        for (int i6 = 0; i6 < size2; i6++) {
            G g5 = (G) list.get(i6);
            float fG2 = AbstractC0778b.g(AbstractC0778b.f(g5));
            if (fG2 > 0.0f) {
                iMax = Math.max(iMax, g5.d(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f10846a + ", verticalAlignment=" + this.f10847b + ')';
    }
}
