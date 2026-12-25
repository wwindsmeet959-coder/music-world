package A;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p009c0.AbstractC0514p;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0008e f10a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f11b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public J0.w f19j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D0.G f20k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public J0 f21l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p005b0.d f22m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p005b0.d f23n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f24o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f25p = p009c0.D.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f26q = new Matrix();

    public D(C0008e c0008e, A a3) {
        this.f10a = c0008e;
        this.f11b = a3;
    }

    public final void a() {
        D0.G g4;
        A a3 = this.f11b;
        InputMethodManager inputMethodManagerX = a3.x();
        View view = (View) a3.f1e;
        if (!inputMethodManagerX.isActive(view) || this.f19j == null || this.f21l == null || this.f20k == null || this.f22m == null || this.f23n == null) {
            return;
        }
        float[] fArr = this.f25p;
        p009c0.D.d(fArr);
        p069s0.r rVar = (p069s0.r) this.f10a.f73l.f9t.getValue();
        if (rVar != null) {
            if (!rVar.U()) {
                rVar = null;
            }
            if (rVar != null) {
                rVar.V(fArr);
            }
        }
        p005b0.d dVar = this.f23n;
        E2.l.b(dVar);
        float f4 = -dVar.f7062a;
        p005b0.d dVar2 = this.f23n;
        E2.l.b(dVar2);
        p009c0.D.h(fArr, f4, -dVar2.f7063b, 0.0f);
        Matrix matrix = this.f26q;
        AbstractC0514p.y(matrix, fArr);
        J0.w wVar = this.f19j;
        E2.l.b(wVar);
        J0 j4 = this.f21l;
        E2.l.b(j4);
        D0.G g5 = this.f20k;
        E2.l.b(g5);
        p005b0.d dVar3 = this.f22m;
        E2.l.b(dVar3);
        p005b0.d dVar4 = this.f23n;
        E2.l.b(dVar4);
        boolean z3 = this.f15f;
        boolean z4 = this.f16g;
        boolean z5 = this.f17h;
        boolean z6 = this.f18i;
        CursorAnchorInfo.Builder builder = this.f24o;
        builder.reset();
        builder.setMatrix(matrix);
        long j5 = wVar.f2272b;
        int iE = D0.I.e(j5);
        builder.setSelectionRange(iE, D0.I.d(j5));
        O0.f fVar = O0.f.f2693e;
        if (!z3 || iE < 0) {
            g4 = g5;
        } else {
            j4.a(iE);
            g4 = g5;
            p005b0.d dVarC = g4.c(iE);
            float fB = E1.b.B(dVarC.f7062a, 0.0f, (int) (g4.f617c >> 32));
            boolean zP = G2.a.p(dVar3, fB, dVarC.f7063b);
            boolean zP2 = G2.a.p(dVar3, fB, dVarC.f7065d);
            boolean z7 = g4.a(iE) == fVar;
            int i4 = (zP || zP2) ? 1 : 0;
            if (!zP || !zP2) {
                i4 |= 2;
            }
            int i5 = z7 ? i4 | 4 : i4;
            float f5 = dVarC.f7063b;
            float f6 = dVarC.f7065d;
            builder.setInsertionMarkerLocation(fB, f5, f6, f6, i5);
        }
        if (z4) {
            D0.I i6 = wVar.f2273c;
            int iE2 = i6 != null ? D0.I.e(i6.f627a) : -1;
            int iD = i6 != null ? D0.I.d(i6.f627a) : -1;
            if (iE2 >= 0 && iE2 < iD) {
                builder.setComposingText(iE2, wVar.f2271a.f655a.subSequence(iE2, iD));
                J0 j6 = j4;
                j6.a(iE2);
                j6.a(iD);
                float[] fArr2 = new float[(iD - iE2) * 4];
                g4.f616b.a(p046m0.d.p(iE2, iD), fArr2);
                int i7 = iE2;
                while (i7 < iD) {
                    j6.a(i7);
                    int i8 = (i7 - iE2) * 4;
                    float f7 = fArr2[i8];
                    int i9 = iD;
                    float f8 = fArr2[i8 + 1];
                    J0 j7 = j6;
                    float f9 = fArr2[i8 + 2];
                    float f10 = fArr2[i8 + 3];
                    float[] fArr3 = fArr2;
                    int i10 = (dVar3.f7064c <= f7 || f9 <= dVar3.f7062a || dVar3.f7065d <= f8 || f10 <= dVar3.f7063b) ? 0 : 1;
                    if (!G2.a.p(dVar3, f7, f8) || !G2.a.p(dVar3, f9, f10)) {
                        i10 |= 2;
                    }
                    int i11 = iE2;
                    if (g4.a(i7) == fVar) {
                        i10 |= 4;
                    }
                    builder.addCharacterBounds(i7, f7, f8, f9, f10, i10);
                    i7++;
                    iD = i9;
                    j6 = j7;
                    fArr2 = fArr3;
                    iE2 = i11;
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33 && z5) {
            AbstractC0016m.a(builder, dVar4);
        }
        if (i12 >= 34 && z6) {
            o.a(builder, g4, dVar3);
        }
        a3.x().updateCursorAnchorInfo(view, builder.build());
        this.f14e = false;
    }
}
