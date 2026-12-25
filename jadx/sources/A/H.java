package A;

import C.X;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.media3.extractor.ts.TsExtractor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p081v0.N0;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f32b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0914b0 f35e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X f36f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public N0 f37g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f42l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D f43m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E2.m f33c = C0005b.f65g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E2.m f34d = C0005b.f66h;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J0.w f38h = new J0.w("", 4, D0.I.f625b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public J0.m f39i = J0.m.f2246g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f40j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f41k = p064q2.a.c(p064q2.g.f10126e, new z(1, this));

    public H(View view, C0008e c0008e, A a3) {
        this.f31a = view;
        this.f32b = a3;
        this.f43m = new D(c0008e, a3);
    }

    public final K a(EditorInfo editorInfo) {
        int i4;
        int i5;
        J0.w wVar = this.f38h;
        String str = wVar.f2271a.f655a;
        J0.m mVar = this.f39i;
        int i6 = mVar.f2251e;
        boolean zA = J0.l.a(i6, 1);
        boolean z3 = mVar.f2247a;
        if (zA) {
            i4 = z3 ? 6 : 0;
        } else if (J0.l.a(i6, 0)) {
            i4 = 1;
        } else if (J0.l.a(i6, 2)) {
            i4 = 2;
        } else if (J0.l.a(i6, 6)) {
            i4 = 5;
        } else if (J0.l.a(i6, 5)) {
            i4 = 7;
        } else if (J0.l.a(i6, 3)) {
            i4 = 3;
        } else if (J0.l.a(i6, 4)) {
            i4 = 4;
        } else {
            if (!J0.l.a(i6, 7)) {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
        editorInfo.imeOptions = i4;
        I.f44a.a(editorInfo, mVar.f2252f);
        int i7 = mVar.f2250d;
        if (J0.o.a(i7, 1)) {
            i5 = 1;
        } else if (J0.o.a(i7, 2)) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i5 = 1;
        } else if (J0.o.a(i7, 3)) {
            i5 = 2;
        } else if (J0.o.a(i7, 4)) {
            i5 = 3;
        } else if (J0.o.a(i7, 5)) {
            i5 = 17;
        } else if (J0.o.a(i7, 6)) {
            i5 = 33;
        } else if (J0.o.a(i7, 7)) {
            i5 = TsExtractor.TS_STREAM_TYPE_AC3;
        } else if (J0.o.a(i7, 8)) {
            i5 = 18;
        } else {
            if (!J0.o.a(i7, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            i5 = 8194;
        }
        editorInfo.inputType = i5;
        if (!z3 && (i5 & 1) == 1) {
            editorInfo.inputType = i5 | 131072;
            if (J0.l.a(mVar.f2251e, 1)) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i8 = mVar.f2248b;
            if (J0.n.a(i8, 1)) {
                editorInfo.inputType |= 4096;
            } else if (J0.n.a(i8, 2)) {
                editorInfo.inputType |= 8192;
            } else if (J0.n.a(i8, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (mVar.f2249c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i9 = D0.I.f626c;
        long j4 = wVar.f2272b;
        editorInfo.initialSelStart = (int) (j4 >> 32);
        editorInfo.initialSelEnd = (int) (j4 & 4294967295L);
        p013d1.L.r(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!p094z.d.f12715a || J0.o.a(i7, 7) || J0.o.a(i7, 8)) {
            p013d1.L.s(editorInfo, false);
        } else {
            p013d1.L.s(editorInfo, true);
            s.f101a.a(editorInfo);
        }
        E e4 = F.f28a;
        if (p047m1.h.c()) {
            p047m1.h.a().f(editorInfo);
        }
        K k4 = new K(this.f38h, new G(0, this), this.f39i.f2249c, this.f35e, this.f36f, this.f37g);
        this.f40j.add(new WeakReference(k4));
        return k4;
    }
}
