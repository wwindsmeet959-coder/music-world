package O0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f2696b = new h(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f2697c = new h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f2698d = new h(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2699a;

    public h(int i4) {
        this.f2699a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return this.f2699a == ((h) obj).f2699a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2699a;
    }

    public final String toString() {
        int i4 = this.f2699a;
        if (i4 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i4 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i4 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return B.j.m(new StringBuilder("TextDecoration["), p046m0.d.J(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
