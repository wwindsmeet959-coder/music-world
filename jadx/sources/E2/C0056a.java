package E2;

import java.io.Serializable;

/* JADX INFO: renamed from: E2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0056a implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f854h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f856j;

    public C0056a(int i4, int i5, Class cls, Object obj, String str, String str2) {
        this.f850d = obj;
        this.f851e = cls;
        this.f852f = str;
        this.f853g = str2;
        this.f855i = i4;
        this.f856j = i5 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0056a)) {
            return false;
        }
        C0056a c0056a = (C0056a) obj;
        return this.f854h == c0056a.f854h && this.f855i == c0056a.f855i && this.f856j == c0056a.f856j && l.a(this.f850d, c0056a.f850d) && this.f851e.equals(c0056a.f851e) && this.f852f.equals(c0056a.f852f) && this.f853g.equals(c0056a.f853g);
    }

    @Override // E2.i
    public final int getArity() {
        return this.f855i;
    }

    public final int hashCode() {
        Object obj = this.f850d;
        return ((((B.j.b(B.j.b((this.f851e.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f852f), 31, this.f853g) + (this.f854h ? 1231 : 1237)) * 31) + this.f855i) * 31) + this.f856j;
    }

    public final String toString() {
        x.f882a.getClass();
        return y.a(this);
    }
}
