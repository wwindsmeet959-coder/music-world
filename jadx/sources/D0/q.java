package D0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0043b f692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f698g;

    public q(C0043b c0043b, int i4, int i5, int i6, int i7, float f4, float f5) {
        this.f692a = c0043b;
        this.f693b = i4;
        this.f694c = i5;
        this.f695d = i6;
        this.f696e = i7;
        this.f697f = f4;
        this.f698g = f5;
    }

    public final long a(long j4, boolean z3) {
        if (z3) {
            int i4 = I.f626c;
            long j5 = I.f625b;
            if (I.a(j4, j5)) {
                return j5;
            }
        }
        int i5 = I.f626c;
        int i6 = (int) (j4 >> 32);
        int i7 = this.f693b;
        return p046m0.d.p(i6 + i7, ((int) (j4 & 4294967295L)) + i7);
    }

    public final int b(int i4) {
        int i5 = this.f694c;
        int i6 = this.f693b;
        return E1.b.C(i4, i6, i5) - i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f692a.equals(qVar.f692a) && this.f693b == qVar.f693b && this.f694c == qVar.f694c && this.f695d == qVar.f695d && this.f696e == qVar.f696e && Float.compare(this.f697f, qVar.f697f) == 0 && Float.compare(this.f698g, qVar.f698g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f698g) + p046m0.a.a(this.f697f, AbstractC0649j.a(this.f696e, AbstractC0649j.a(this.f695d, AbstractC0649j.a(this.f694c, AbstractC0649j.a(this.f693b, this.f692a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f692a);
        sb.append(", startIndex=");
        sb.append(this.f693b);
        sb.append(", endIndex=");
        sb.append(this.f694c);
        sb.append(", startLineIndex=");
        sb.append(this.f695d);
        sb.append(", endLineIndex=");
        sb.append(this.f696e);
        sb.append(", top=");
        sb.append(this.f697f);
        sb.append(", bottom=");
        return p046m0.a.f(sb, this.f698g, ')');
    }
}
