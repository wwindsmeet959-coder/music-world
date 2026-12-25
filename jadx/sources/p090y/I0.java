package p090y;

import A.A;
import D0.C0048g;
import E2.l;
import J0.w;
import androidx.media3.extractor.AacUtil;

/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12323a = AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f12324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f12325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f12327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12328f;

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    public final void a(w wVar) {
        A a3;
        this.f12328f = false;
        A a4 = this.f12324b;
        if (wVar.equals(a4 != null ? (w) a4.f2f : null)) {
            return;
        }
        C0048g c0048g = wVar.f2271a;
        String str = c0048g.f655a;
        A a5 = this.f12324b;
        if (l.a(str, a5 != null ? ((w) a5.f2f).f2271a.f655a : null)) {
            A a6 = this.f12324b;
            if (a6 == null) {
                return;
            }
            a6.f2f = wVar;
            return;
        }
        this.f12324b = new A(this.f12324b, wVar, 28);
        this.f12325c = null;
        int length = c0048g.f655a.length() + this.f12326d;
        this.f12326d = length;
        if (length > this.f12323a) {
            A a7 = this.f12324b;
            if ((a7 != null ? (A) a7.f1e : null) == null) {
                return;
            }
            while (true) {
                if (a7 == null) {
                    a3 = null;
                } else {
                    A a8 = (A) a7.f1e;
                    if (a8 != null) {
                        a3 = (A) a8.f1e;
                    } else {
                        a3 = null;
                    }
                }
                if (a3 == null) {
                    break;
                } else {
                    a7 = (A) a7.f1e;
                }
            }
            if (a7 == null) {
                return;
            }
            a7.f1e = null;
        }
    }
}
