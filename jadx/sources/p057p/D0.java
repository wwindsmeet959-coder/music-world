package p057p;

import D0.C0043b;
import D0.q;
import D2.c;
import E0.A;
import E2.m;
import android.graphics.Matrix;
import android.graphics.Path;
import p000a.a;
import p009c0.C0507i;
import p064q2.y;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9755h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(int i4, int i5, int i6, Object obj) {
        super(1);
        this.f9752e = i6;
        this.f9753f = obj;
        this.f9754g = i4;
        this.f9755h = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9752e) {
            case 0:
                P.g((P) obj, (Q) this.f9753f, this.f9754g, this.f9755h);
                return y.f10150a;
            case 1:
                P.d((P) obj, (Q) this.f9753f, this.f9754g, this.f9755h);
                return y.f10150a;
            case 2:
                P.d((P) obj, (Q) this.f9753f, -this.f9754g, -this.f9755h);
                return y.f10150a;
            default:
                q qVar = (q) obj;
                C0043b c0043b = qVar.f692a;
                int iB = qVar.b(this.f9754g);
                int iB2 = qVar.b(this.f9755h);
                CharSequence charSequence = c0043b.f640e;
                if (iB < 0 || iB > iB2 || iB2 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + iB + ") or end(" + iB2 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                A a3 = c0043b.f639d;
                a3.f767f.getSelectionPath(iB, iB2, path);
                int i4 = a3.f769h;
                if (i4 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i4);
                }
                long jP = a.P(0.0f, qVar.f697f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(p005b0.c.d(jP), p005b0.c.e(jP));
                path.transform(matrix);
                ((C0507i) this.f9753f).f7273a.addPath(path, p005b0.c.d(0L), p005b0.c.e(0L));
                return y.f10150a;
        }
    }
}
