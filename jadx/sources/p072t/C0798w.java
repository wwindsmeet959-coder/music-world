package p072t;

import P0.a;
import V.g;
import androidx.media3.common.util.Log;
import java.util.List;
import p067r2.u;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.InterfaceC0766o;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: renamed from: t.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0798w implements H, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0783g f10936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10937b;

    public C0798w(InterfaceC0783g interfaceC0783g, g gVar) {
        this.f10936a = interfaceC0783g;
        this.f10937b = gVar;
    }

    @Override // p069s0.H
    public final int a(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10936a.a());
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
            int iJ0 = g4.j0(i4);
            if (fG == 0.0f) {
                i5 += iJ0;
            } else if (fG > 0.0f) {
                f4 += fG;
                iMax = Math.max(iMax, Math.round(iJ0 / fG));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f4) + i5;
    }

    @Override // p069s0.H
    public final int b(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10936a.a());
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
                int iMin2 = Math.min(g4.d(Log.LOG_LEVEL_OFF), i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i4 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g4.f0(iMin2));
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
                iMax = Math.max(iMax, g5.f0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p072t.b0
    public final long c(boolean z3, int i4, int i5, int i6) {
        return AbstractC0796u.b(z3, i4, i5, i6);
    }

    @Override // p072t.b0
    public final int d(Q q4) {
        return q4.f10624d;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        return AbstractC0778b.i(this, a.i(j5), a.j(j5), a.g(j5), a.h(j5), j4.S(this.f10936a.a()), j4, list, new Q[list.size()], 0, list.size(), null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0798w)) {
            return false;
        }
        C0798w c0798w = (C0798w) obj;
        return this.f10936a.equals(c0798w.f10936a) && this.f10937b.equals(c0798w.f10937b);
    }

    @Override // p069s0.H
    public final int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10936a.a());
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
                int iMin2 = Math.min(g4.d(Log.LOG_LEVEL_OFF), i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i4 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g4.i0(iMin2));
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
                iMax = Math.max(iMax, g5.i0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p072t.b0
    public final void g(int i4, J j4, int[] iArr, int[] iArr2) {
        this.f10936a.c(i4, j4, iArr, iArr2);
    }

    @Override // p072t.b0
    public final I h(Q[] qArr, J j4, int[] iArr, int i4, int i5, int[] iArr2, int i6, int i7, int i8) {
        return j4.R(i5, i4, u.f10571d, new C0797v(qArr, this, i5, j4, iArr));
    }

    public final int hashCode() {
        return Float.hashCode(this.f10937b.f3679a) + (this.f10936a.hashCode() * 31);
    }

    @Override // p072t.b0
    public final int i(Q q4) {
        return q4.f10625e;
    }

    @Override // p069s0.H
    public final int j(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int iS = interfaceC0766o.S(this.f10936a.a());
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
            int iD = g4.d(i4);
            if (fG == 0.0f) {
                i5 += iD;
            } else if (fG > 0.0f) {
                f4 += fG;
                iMax = Math.max(iMax, Math.round(iD / fG));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f4) + i5;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f10936a + ", horizontalAlignment=" + this.f10937b + ')';
    }
}
