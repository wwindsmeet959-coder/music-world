package C;

import D0.C0048g;
import J.C0103d;
import J.C0127p;
import J.C0130q0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.List;
import p081v0.C0897t;
import p090y.AbstractC0925h;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f401h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(int i4, int i5, Object obj, Object obj2) {
        super(2);
        this.f398e = i5;
        this.f401h = obj;
        this.f399f = obj2;
        this.f400g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f398e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f400g | 1);
                R.a aVar = (R.a) this.f399f;
                p046m0.d.o((V.q) this.f401h, aVar, (C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f400g | 1);
                R.a aVar2 = (R.a) this.f399f;
                G.M.a((D0.J) this.f401h, aVar2, (C0127p) obj, iZ2);
                break;
            case 2:
                ((Number) obj2).intValue();
                C0130q0[] c0130q0Arr = (C0130q0[]) this.f401h;
                C0130q0[] c0130q0Arr2 = (C0130q0[]) Arrays.copyOf(c0130q0Arr, c0130q0Arr.length);
                int iZ3 = C0103d.Z(this.f400g | 1);
                C0103d.b(c0130q0Arr2, (R.a) this.f399f, (C0127p) obj, iZ3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iZ4 = C0103d.Z(this.f400g | 1);
                R.a aVar3 = (R.a) this.f399f;
                C0103d.a((C0130q0) this.f401h, aVar3, (C0127p) obj, iZ4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iZ5 = C0103d.Z(this.f400g) | 1;
                ((R.a) this.f399f).d(this.f401h, (C0127p) obj, iZ5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iZ6 = C0103d.Z(this.f400g | 1);
                ((p053o.h0) this.f401h).a(this.f399f, (C0127p) obj, iZ6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iZ7 = C0103d.Z(this.f400g | 1);
                p016e1.f.a((V.q) this.f401h, (D2.c) this.f399f, (C0127p) obj, iZ7);
                break;
            case 7:
                ((Number) obj2).intValue();
                int iZ8 = C0103d.Z(this.f400g | 1);
                ((p061q.i) this.f401h).a((p061q.b) this.f399f, (C0127p) obj, iZ8);
                break;
            case 8:
                ((Number) obj2).intValue();
                int iZ9 = C0103d.Z(this.f400g | 1);
                p069s0.W.b((V.q) this.f401h, (D2.e) this.f399f, (C0127p) obj, iZ9);
                break;
            case 9:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    ((p076u.i) this.f401h).a(this.f400g, this.f399f, c0127p, 0);
                }
                break;
            case 10:
                ((Number) obj2).intValue();
                int iZ10 = C0103d.Z(this.f400g | 1);
                AndroidCompositionLocals_androidKt.a((C0897t) this.f401h, (R.a) this.f399f, (C0127p) obj, iZ10);
                break;
            case 11:
                ((Number) obj2).intValue();
                int iZ11 = C0103d.Z(this.f400g | 1);
                AbstractC0925h.a((C0048g) this.f401h, (List) this.f399f, (C0127p) obj, iZ11);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ12 = C0103d.Z(this.f400g | 1);
                p090y.X.c((X) this.f401h, (R.a) this.f399f, (C0127p) obj, iZ12);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(int i4, Object obj, p076u.i iVar) {
        super(2);
        this.f398e = 9;
        this.f401h = iVar;
        this.f400g = i4;
        this.f399f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(R.a aVar, Object obj, int i4) {
        super(2);
        this.f398e = 4;
        this.f399f = aVar;
        this.f401h = obj;
        this.f400g = i4;
    }
}
