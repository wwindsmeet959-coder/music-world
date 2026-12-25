package p089x2;

import E2.l;
import java.io.Serializable;
import p067r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enum[] f12250d;

    public a(Enum[] enumArr) {
        this.f12250d = enumArr;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f12250d.length;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        l.e("element", r5);
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f12250d;
        l.e("<this>", enumArr);
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Enum[] enumArr = this.f12250d;
        int length = enumArr.length;
        if (i4 < 0 || i4 >= length) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, length, "index: ", ", size: "));
        }
        return enumArr[i4];
    }

    @Override // p067r2.d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        l.e("element", r5);
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f12250d;
        l.e("<this>", enumArr);
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p067r2.d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        l.e("element", r4);
        return indexOf(r4);
    }
}
