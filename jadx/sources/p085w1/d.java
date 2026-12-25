package p085w1;

import B.j;
import E2.l;
import N2.v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f12220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12221d;

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x0025 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public d(String str, boolean z3, List list, List list2) {
        this.f12218a = str;
        this.f12219b = z3;
        this.f12220c = list;
        this.f12221d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                list2.add("ASC");
            }
        }
        this.f12221d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f12219b != dVar.f12219b || !this.f12220c.equals(dVar.f12220c) || !l.a(this.f12221d, dVar.f12221d)) {
            return false;
        }
        String str = this.f12218a;
        boolean zS0 = v.s0(str, false, "index_");
        String str2 = dVar.f12218a;
        return zS0 ? v.s0(str2, false, "index_") : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.f12218a;
        return this.f12221d.hashCode() + j.c(this.f12220c, (((v.s0(str, false, "index_") ? -1184239155 : str.hashCode()) * 31) + (this.f12219b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        return "Index{name='" + this.f12218a + "', unique=" + this.f12219b + ", columns=" + this.f12220c + ", orders=" + this.f12221d + "'}";
    }
}
