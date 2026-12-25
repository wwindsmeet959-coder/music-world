package v3;

import E2.l;
import java.io.IOException;
import u3.C0834h;
import u3.J;
import u3.q;

/* JADX INFO: loaded from: classes.dex */
public final class e extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12138g;

    public e(J j4, long j5, boolean z3) {
        super(j4);
        this.f12136e = j5;
        this.f12137f = z3;
    }

    @Override // u3.q, u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        l.e("sink", c0834h);
        long j5 = this.f12138g;
        long j6 = this.f12136e;
        if (j5 > j6) {
            j4 = 0;
        } else if (this.f12137f) {
            long j7 = j6 - j5;
            if (j7 == 0) {
                return -1L;
            }
            j4 = Math.min(j4, j7);
        }
        long jM = super.m(c0834h, j4);
        if (jM != -1) {
            this.f12138g += jM;
        }
        long j8 = this.f12138g;
        if ((j8 >= j6 || jM != -1) && j8 <= j6) {
            return jM;
        }
        if (jM > 0 && j8 > j6) {
            long j9 = c0834h.f11489e - (j8 - j6);
            C0834h c0834h2 = new C0834h();
            c0834h2.X(c0834h);
            c0834h.O(c0834h2, j9);
            c0834h2.S(c0834h2.f11489e);
        }
        throw new IOException("expected " + j6 + " bytes but got " + this.f12138g);
    }
}
