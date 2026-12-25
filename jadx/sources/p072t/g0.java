package p072t;

import A.w;
import E1.b;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import P0.k;
import V.q;
import X0.c;
import android.view.View;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import p069s0.J;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements f0, InterfaceC0781e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f10851b = new g0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10852a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [t.b.<clinit>():void, t.g0.<clinit>():void, t.i.<clinit>():void] */
    public /* synthetic */ g0(int i4) {
        this.f10852a = i4;
    }

    public static final C0777a d(int i4, String str) {
        WeakHashMap weakHashMap = m0.f10883u;
        return new C0777a(i4, str);
    }

    public static final k0 e(int i4, String str) {
        WeakHashMap weakHashMap = m0.f10883u;
        return new k0(AbstractC0778b.k(c.f5234e), str);
    }

    public static m0 f(C0127p c0127p) {
        m0 m0Var;
        View view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
        WeakHashMap weakHashMap = m0.f10883u;
        synchronized (weakHashMap) {
            try {
                Object m0Var2 = weakHashMap.get(view);
                if (m0Var2 == null) {
                    m0Var2 = new m0(view);
                    weakHashMap.put(view, m0Var2);
                }
                m0Var = (m0) m0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = c0127p.i(m0Var) | c0127p.i(view);
        Object objL = c0127p.L();
        if (zI || objL == C0119l.f2024a) {
            objL = new w(m0Var, view, 29);
            c0127p.f0(objL);
        }
        C0103d.c(m0Var, (D2.c) objL, c0127p);
        return m0Var;
    }

    @Override // p072t.InterfaceC0781e
    public void b(J j4, int i4, int[] iArr, k kVar, int[] iArr2) {
        switch (this.f10852a) {
            case 1:
                AbstractC0785i.c(iArr, iArr2, false);
                break;
            case 2:
                AbstractC0785i.d(i4, iArr, iArr2, false);
                break;
            case 3:
                if (kVar != k.f2771d) {
                    AbstractC0785i.c(iArr, iArr2, true);
                } else {
                    AbstractC0785i.d(i4, iArr, iArr2, false);
                }
                break;
            default:
                if (kVar != k.f2771d) {
                    AbstractC0785i.d(i4, iArr, iArr2, true);
                } else {
                    AbstractC0785i.c(iArr, iArr2, false);
                }
                break;
        }
    }

    public q g(float f4, boolean z3) {
        if (f4 > 0.0d) {
            return new LayoutWeightElement(b.z(f4, Float.MAX_VALUE), z3);
        }
        throw new IllegalArgumentException(("invalid weight " + f4 + "; must be greater than zero").toString());
    }

    public String toString() {
        switch (this.f10852a) {
            case 1:
                return "AbsoluteArrangement#Left";
            case 2:
                return "AbsoluteArrangement#Right";
            case 3:
                return "Arrangement#End";
            case 4:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
