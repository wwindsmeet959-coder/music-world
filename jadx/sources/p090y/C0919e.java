package p090y;

import C.h0;
import C.i0;
import D2.c;
import D2.e;
import D2.f;
import E2.m;
import J.C0119l;
import J.C0127p;
import V.n;
import V.q;
import androidx.compose.ui.draw.a;
import p064q2.y;

/* JADX INFO: renamed from: y.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0919e extends m implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0919e f12426f = new C0919e(3, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0919e f12427g = new C0919e(3, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12428e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0919e(int i4, int i5) {
        super(i4);
        this.f12428e = i5;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f12428e) {
            case 0:
                q qVar = (q) obj;
                C0127p c0127p = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p.V(-2126899193);
                long j4 = ((h0) c0127p.l(i0.f502a)).f497a;
                n nVar = n.f3688a;
                boolean zF = c0127p.f(j4);
                Object objL = c0127p.L();
                if (zF || objL == C0119l.f2024a) {
                    objL = new C0917d(j4, 0);
                    c0127p.f0(objL);
                }
                q qVarC = qVar.c(a.b(nVar, (c) objL));
                c0127p.q(false);
                return qVarC;
            default:
                e eVar = (e) obj;
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c0127p2.i(eVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    eVar.invoke(c0127p2, Integer.valueOf(iIntValue & 14));
                }
                return y.f10150a;
        }
    }
}
