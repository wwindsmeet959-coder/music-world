package J0;

import D0.G;
import D0.I;
import I0.C0091h;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p009c0.AbstractC0514p;
import p081v0.C0897t;
import p081v0.K;
import p090y.J0;

/* JADX INFO: renamed from: J0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0152e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0897t f2218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091h f2219b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f2227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G f2228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public J0 f2229l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p005b0.d f2231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p005b0.d f2232o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2220c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E2.m f2230m = C0151d.f2212g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f2233p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f2234q = p009c0.D.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f2235r = new Matrix();

    public C0152e(C0897t c0897t, C0091h c0091h) {
        this.f2218a = c0897t;
        this.f2219b = c0091h;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r3v3, types: [D2.c, E2.m] */
    public final void a() {
        O0.f fVar;
        C0091h c0091h = this.f2219b;
        ?? r4 = c0091h.f1745f;
        InputMethodManager inputMethodManager = (InputMethodManager) r4.getValue();
        View view = (View) c0091h.f1744e;
        if (inputMethodManager.isActive(view)) {
            ?? r5 = this.f2230m;
            float[] fArr = this.f2234q;
            r5.invoke(new p009c0.D(fArr));
            C0897t c0897t = this.f2218a;
            c0897t.C();
            p009c0.D.g(fArr, c0897t.f12026O);
            float fD = p005b0.c.d(c0897t.f12030S);
            float fE = p005b0.c.e(c0897t.f12030S);
            float[] fArr2 = c0897t.f12025N;
            p009c0.D.d(fArr2);
            p009c0.D.h(fArr2, fD, fE, 0.0f);
            K.s(fArr, fArr2);
            Matrix matrix = this.f2235r;
            AbstractC0514p.y(matrix, fArr);
            w wVar = this.f2227j;
            E2.l.b(wVar);
            J0 j4 = this.f2229l;
            E2.l.b(j4);
            G g4 = this.f2228k;
            E2.l.b(g4);
            p005b0.d dVar = this.f2231n;
            E2.l.b(dVar);
            p005b0.d dVar2 = this.f2232o;
            E2.l.b(dVar2);
            boolean z3 = this.f2223f;
            boolean z4 = this.f2224g;
            boolean z5 = this.f2225h;
            boolean z6 = this.f2226i;
            CursorAnchorInfo.Builder builder = this.f2233p;
            builder.reset();
            builder.setMatrix(matrix);
            long j5 = wVar.f2272b;
            int iE = I.e(j5);
            builder.setSelectionRange(iE, I.d(j5));
            O0.f fVar2 = O0.f.f2693e;
            if (!z3 || iE < 0) {
                fVar = fVar2;
            } else {
                j4.a(iE);
                p005b0.d dVarC = g4.c(iE);
                float fB = E1.b.B(dVarC.f7062a, 0.0f, (int) (g4.f617c >> 32));
                boolean zS = p3.d.s(dVar, fB, dVarC.f7063b);
                boolean zS2 = p3.d.s(dVar, fB, dVarC.f7065d);
                boolean z7 = g4.a(iE) == fVar2;
                int i4 = (zS || zS2) ? 1 : 0;
                if (!zS || !zS2) {
                    i4 |= 2;
                }
                int i5 = z7 ? i4 | 4 : i4;
                float f4 = dVarC.f7063b;
                float f5 = dVarC.f7065d;
                fVar = fVar2;
                builder.setInsertionMarkerLocation(fB, f4, f5, f5, i5);
            }
            if (z4) {
                I i6 = wVar.f2273c;
                int iE2 = i6 != null ? I.e(i6.f627a) : -1;
                int iD = i6 != null ? I.d(i6.f627a) : -1;
                if (iE2 >= 0 && iE2 < iD) {
                    builder.setComposingText(iE2, wVar.f2271a.f655a.subSequence(iE2, iD));
                    j4.a(iE2);
                    j4.a(iD);
                    float[] fArr3 = new float[(iD - iE2) * 4];
                    g4.f616b.a(p046m0.d.p(iE2, iD), fArr3);
                    int i7 = iE2;
                    while (i7 < iD) {
                        j4.a(i7);
                        int i8 = (i7 - iE2) * 4;
                        float f6 = fArr3[i8];
                        float f7 = fArr3[i8 + 1];
                        float f8 = fArr3[i8 + 2];
                        float f9 = fArr3[i8 + 3];
                        int i9 = iD;
                        int i10 = (dVar.f7064c <= f6 || f8 <= dVar.f7062a || dVar.f7065d <= f7 || f9 <= dVar.f7063b) ? 0 : 1;
                        if (!p3.d.s(dVar, f6, f7) || !p3.d.s(dVar, f8, f9)) {
                            i10 |= 2;
                        }
                        float[] fArr4 = fArr3;
                        if (g4.a(i7) == fVar) {
                            i10 |= 4;
                        }
                        builder.addCharacterBounds(i7, f6, f7, f8, f9, i10);
                        i7++;
                        iD = i9;
                        fArr3 = fArr4;
                    }
                }
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 33 && z5) {
                AbstractC0149b.a(builder, dVar2);
            }
            if (i11 >= 34 && z6) {
                AbstractC0150c.a(builder, g4, dVar);
            }
            ((InputMethodManager) r4.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f2222e = false;
        }
    }
}
