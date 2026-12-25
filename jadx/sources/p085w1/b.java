package p085w1;

import B.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12213e;

    public b(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.f12209a = str;
        this.f12210b = str2;
        this.f12211c = str3;
        this.f12212d = arrayList;
        this.f12213e = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f12209a.equals(bVar.f12209a) && this.f12210b.equals(bVar.f12210b) && this.f12211c.equals(bVar.f12211c) && this.f12212d.equals(bVar.f12212d)) {
            return this.f12213e.equals(bVar.f12213e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12213e.hashCode() + ((this.f12212d.hashCode() + j.b(j.b(this.f12209a.hashCode() * 31, 31, this.f12210b), 31, this.f12211c)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f12209a + "', onDelete='" + this.f12210b + " +', onUpdate='" + this.f12211c + "', columnNames=" + this.f12212d + ", referenceColumnNames=" + this.f12213e + '}';
    }
}
