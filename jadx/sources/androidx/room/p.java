package androidx.room;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A.A f7017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f7018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f7019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f7020d;

    public p(A.A a3, int[] iArr, String[] strArr) {
        Set setSingleton;
        this.f7017a = a3;
        this.f7018b = iArr;
        this.f7019c = strArr;
        if (strArr.length == 0) {
            setSingleton = p067r2.v.f10572d;
        } else {
            setSingleton = Collections.singleton(strArr[0]);
            E2.l.d("singleton(...)", setSingleton);
        }
        this.f7020d = setSingleton;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void a(Set set) {
        E2.l.e("invalidatedTablesIds", set);
        int[] iArr = this.f7018b;
        int length = iArr.length;
        Collection collectionE = p067r2.v.f10572d;
        if (length != 0) {
            int i4 = 0;
            if (length != 1) {
                p071s2.g gVar = new p071s2.g();
                int length2 = iArr.length;
                int i5 = 0;
                while (i4 < length2) {
                    int i6 = i5 + 1;
                    if (set.contains(Integer.valueOf(iArr[i4]))) {
                        gVar.add(this.f7019c[i5]);
                    }
                    i4++;
                    i5 = i6;
                }
                collectionE = p018f.b.e(gVar);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                collectionE = this.f7020d;
            }
        }
        if (collectionE.isEmpty()) {
            return;
        }
        ((S2.e) this.f7017a.f2f).l(p064q2.y.f10150a);
    }
}
