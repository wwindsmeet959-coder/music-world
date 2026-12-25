package p072t;

import E2.l;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10840a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10841b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC0778b f10842c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Float.compare(this.f10840a, c0Var.f10840a) == 0 && this.f10841b == c0Var.f10841b && l.a(this.f10842c, c0Var.f10842c) && l.a(null, null);
    }

    public final int hashCode() {
        int iB = a.b(Float.hashCode(this.f10840a) * 31, 31, this.f10841b);
        AbstractC0778b abstractC0778b = this.f10842c;
        return (iB + (abstractC0778b == null ? 0 : abstractC0778b.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f10840a + ", fill=" + this.f10841b + ", crossAxisAlignment=" + this.f10842c + ", flowLayoutData=null)";
    }
}
