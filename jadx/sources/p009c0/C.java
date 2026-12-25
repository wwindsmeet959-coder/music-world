package p009c0;

import E2.l;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000a.a;
import p005b0.c;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class C extends N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f7195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f7196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7199k;

    public C(List list, ArrayList arrayList, long j4, long j5, int i4) {
        this.f7195g = list;
        this.f7196h = arrayList;
        this.f7197i = j4;
        this.f7198j = j5;
        this.f7199k = i4;
    }

    @Override // p009c0.N
    public final Shader M(long j4) {
        float[] fArr;
        long j5 = this.f7197i;
        float fE = c.d(j5) == Float.POSITIVE_INFINITY ? f.e(j4) : c.d(j5);
        float fB = c.e(j5) == Float.POSITIVE_INFINITY ? f.b(j4) : c.e(j5);
        long j6 = this.f7198j;
        float fE2 = c.d(j6) == Float.POSITIVE_INFINITY ? f.e(j4) : c.d(j6);
        float fB2 = c.e(j6) == Float.POSITIVE_INFINITY ? f.b(j4) : c.e(j6);
        long jP = a.P(fE, fB);
        long jP2 = a.P(fE2, fB2);
        ArrayList arrayList = this.f7196h;
        List list = this.f7195g;
        AbstractC0514p.K(list, arrayList);
        float fD = c.d(jP);
        float fE3 = c.e(jP);
        float fD2 = c.d(jP2);
        float fE4 = c.e(jP2);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = AbstractC0514p.F(((C0518u) list.get(i4)).f7301a);
        }
        if (arrayList != null) {
            fArr = new float[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                fArr[i5] = ((Number) it.next()).floatValue();
                i5++;
            }
        } else {
            fArr = null;
        }
        return new LinearGradient(fD, fE3, fD2, fE4, iArr, fArr, AbstractC0514p.E(this.f7199k));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c4 = (C) obj;
        return l.a(this.f7195g, c4.f7195g) && l.a(this.f7196h, c4.f7196h) && c.b(this.f7197i, c4.f7197i) && c.b(this.f7198j, c4.f7198j) && AbstractC0514p.t(this.f7199k, c4.f7199k);
    }

    public final int hashCode() {
        int iHashCode = this.f7195g.hashCode() * 31;
        ArrayList arrayList = this.f7196h;
        return Integer.hashCode(this.f7199k) + p046m0.a.c(p046m0.a.c((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, this.f7197i, 31), this.f7198j, 31);
    }

    public final String toString() {
        String str;
        long j4 = this.f7197i;
        String str2 = "";
        if (a.s0(j4)) {
            str = "start=" + ((Object) c.j(j4)) + ", ";
        } else {
            str = "";
        }
        long j5 = this.f7198j;
        if (a.s0(j5)) {
            str2 = "end=" + ((Object) c.j(j5)) + ", ";
        }
        return "LinearGradient(colors=" + this.f7195g + ", stops=" + this.f7196h + ", " + str + str2 + "tileMode=" + ((Object) AbstractC0514p.J(this.f7199k)) + ')';
    }
}
