package p071s2;

import E2.l;
import F2.d;
import O.i;
import androidx.media3.common.util.Log;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p013d1.AbstractC0551d;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Map, Serializable, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f10715q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f10716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f10717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f10719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f10725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f10726n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f f10727o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10728p;

    static {
        e eVar = new e(0);
        eVar.f10728p = true;
        f10715q = eVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i4 = this.f10720h * 2;
            int length = this.f10719g.length / 2;
            if (i4 > length) {
                i4 = length;
            }
            int i5 = 0;
            while (true) {
                int[] iArr = this.f10719g;
                int i6 = iArr[iJ];
                if (i6 <= 0) {
                    int i7 = this.f10721i;
                    Object[] objArr = this.f10716d;
                    if (i7 >= objArr.length) {
                        g(1);
                        break;
                    }
                    int i8 = i7 + 1;
                    this.f10721i = i8;
                    objArr[i7] = obj;
                    this.f10718f[i7] = iJ;
                    iArr[iJ] = i8;
                    this.f10724l++;
                    this.f10723k++;
                    if (i5 > this.f10720h) {
                        this.f10720h = i5;
                    }
                    return i7;
                }
                if (l.a(this.f10716d[i6 - 1], obj)) {
                    return -i6;
                }
                i5++;
                if (i5 > i4) {
                    k(this.f10719g.length * 2);
                    break;
                }
                iJ = iJ == 0 ? this.f10719g.length - 1 : iJ - 1;
            }
        }
    }

    public final e b() {
        c();
        this.f10728p = true;
        if (this.f10724l > 0) {
            return this;
        }
        e eVar = f10715q;
        l.c("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>", eVar);
        return eVar;
    }

    public final void c() {
        if (this.f10728p) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i4 = this.f10721i - 1;
        if (i4 >= 0) {
            int i5 = 0;
            while (true) {
                int[] iArr = this.f10718f;
                int i6 = iArr[i5];
                if (i6 >= 0) {
                    this.f10719g[i6] = 0;
                    iArr[i5] = -1;
                }
                if (i5 == i4) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        AbstractC0551d.p(this.f10716d, 0, this.f10721i);
        Object[] objArr = this.f10717e;
        if (objArr != null) {
            AbstractC0551d.p(objArr, 0, this.f10721i);
        }
        this.f10724l = 0;
        this.f10721i = 0;
        this.f10723k++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z3) {
        int i4;
        Object[] objArr = this.f10717e;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i4 = this.f10721i;
            if (i5 >= i4) {
                break;
            }
            int[] iArr = this.f10718f;
            int i7 = iArr[i5];
            if (i7 >= 0) {
                Object[] objArr2 = this.f10716d;
                objArr2[i6] = objArr2[i5];
                if (objArr != null) {
                    objArr[i6] = objArr[i5];
                }
                if (z3) {
                    iArr[i6] = i7;
                    this.f10719g[i7] = i6 + 1;
                }
                i6++;
            }
            i5++;
        }
        AbstractC0551d.p(this.f10716d, i6, i4);
        if (objArr != null) {
            AbstractC0551d.p(objArr, i6, this.f10721i);
        }
        this.f10721i = i6;
    }

    public final boolean e(Collection collection) {
        l.e("m", collection);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        f fVar = this.f10727o;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 0);
        this.f10727o = fVar2;
        return fVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f10724l != map.size() || !e(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f(Map.Entry entry) {
        l.e("entry", entry);
        int iH = h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = this.f10717e;
        l.b(objArr);
        return l.a(objArr[iH], entry.getValue());
    }

    public final void g(int i4) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f10716d;
        int length = objArr.length;
        int i5 = this.f10721i;
        int i6 = length - i5;
        int i7 = i5 - this.f10724l;
        if (i6 < i4 && i6 + i7 >= i4 && i7 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i8 = i5 + i4;
        if (i8 < 0) {
            throw new OutOfMemoryError();
        }
        if (i8 > objArr.length) {
            int length2 = objArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - i8 < 0) {
                i9 = i8;
            }
            if (i9 - 2147483639 > 0) {
                i9 = i8 > 2147483639 ? Log.LOG_LEVEL_OFF : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i9);
            l.d("copyOf(...)", objArrCopyOf2);
            this.f10716d = objArrCopyOf2;
            Object[] objArr2 = this.f10717e;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i9);
                l.d("copyOf(...)", objArrCopyOf);
            } else {
                objArrCopyOf = null;
            }
            this.f10717e = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f10718f, i9);
            l.d("copyOf(...)", iArrCopyOf);
            this.f10718f = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i9 >= 1 ? i9 : 1) * 3);
            if (iHighestOneBit > this.f10719g.length) {
                k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f10717e;
        l.b(objArr);
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iJ = j(obj);
        int i4 = this.f10720h;
        while (true) {
            int i5 = this.f10719g[iJ];
            if (i5 == 0) {
                return -1;
            }
            if (i5 > 0) {
                int i6 = i5 - 1;
                if (l.a(this.f10716d[i6], obj)) {
                    return i6;
                }
            }
            i4--;
            if (i4 < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.f10719g.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i4 = 0;
        while (cVar.hasNext()) {
            int i5 = cVar.f9133d;
            e eVar = (e) cVar.f9136g;
            if (i5 >= eVar.f10721i) {
                throw new NoSuchElementException();
            }
            cVar.f9133d = i5 + 1;
            cVar.f9134e = i5;
            Object obj = eVar.f10716d[i5];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = eVar.f10717e;
            l.b(objArr);
            Object obj2 = objArr[cVar.f9134e];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.c();
            i4 += iHashCode ^ iHashCode2;
        }
        return i4;
    }

    public final int i(Object obj) {
        int i4 = this.f10721i;
        while (true) {
            i4--;
            if (i4 < 0) {
                return -1;
            }
            if (this.f10718f[i4] >= 0) {
                Object[] objArr = this.f10717e;
                l.b(objArr);
                if (l.a(objArr[i4], obj)) {
                    return i4;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10724l == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f10722j;
    }

    public final void k(int i4) {
        int[] iArr;
        this.f10723k++;
        int i5 = 0;
        if (this.f10721i > this.f10724l) {
            d(false);
        }
        this.f10719g = new int[i4];
        this.f10722j = Integer.numberOfLeadingZeros(i4) + 1;
        while (i5 < this.f10721i) {
            int i6 = i5 + 1;
            int iJ = j(this.f10716d[i5]);
            int i7 = this.f10720h;
            while (true) {
                iArr = this.f10719g;
                if (iArr[iJ] == 0) {
                    break;
                }
                i7--;
                if (i7 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iJ = iJ == 0 ? iArr.length - 1 : iJ - 1;
            }
            iArr[iJ] = i6;
            this.f10718f[i5] = iJ;
            i5 = i6;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        f fVar = this.f10725m;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 1);
        this.f10725m = fVar2;
        return fVar2;
    }

    public final void l(int i4) {
        Object[] objArr = this.f10716d;
        l.e("<this>", objArr);
        objArr[i4] = null;
        Object[] objArr2 = this.f10717e;
        if (objArr2 != null) {
            objArr2[i4] = null;
        }
        int length = this.f10718f[i4];
        int i5 = this.f10720h * 2;
        int length2 = this.f10719g.length / 2;
        if (i5 > length2) {
            i5 = length2;
        }
        int i6 = i5;
        int i7 = 0;
        int i8 = length;
        do {
            length = length == 0 ? this.f10719g.length - 1 : length - 1;
            i7++;
            if (i7 > this.f10720h) {
                this.f10719g[i8] = 0;
            } else {
                int[] iArr = this.f10719g;
                int i9 = iArr[length];
                if (i9 == 0) {
                    iArr[i8] = 0;
                } else {
                    if (i9 < 0) {
                        iArr[i8] = -1;
                    } else {
                        int i10 = i9 - 1;
                        int iJ = j(this.f10716d[i10]) - length;
                        int[] iArr2 = this.f10719g;
                        if ((iJ & (iArr2.length - 1)) >= i7) {
                            iArr2[i8] = i9;
                            this.f10718f[i10] = i8;
                        }
                        i6--;
                    }
                    i8 = length;
                    i7 = 0;
                    i6--;
                }
            }
            this.f10718f[i4] = -1;
            this.f10724l--;
            this.f10723k++;
        } while (i6 >= 0);
        this.f10719g[i8] = -1;
        this.f10718f[i4] = -1;
        this.f10724l--;
        this.f10723k++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.f10717e;
        if (objArr == null) {
            int length = this.f10716d.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f10717e = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i4 = (-iA) - 1;
        Object obj3 = objArr[i4];
        objArr[i4] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        l.e("from", map);
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f10717e;
            if (objArr == null) {
                int length = this.f10716d.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f10717e = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i4 = (-iA) - 1;
                if (!l.a(entry.getValue(), objArr[i4])) {
                    objArr[i4] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f10717e;
        l.b(objArr);
        Object obj2 = objArr[iH];
        l(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10724l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f10724l * 3) + 2);
        sb.append("{");
        c cVar = new c(this, 0);
        int i4 = 0;
        while (cVar.hasNext()) {
            if (i4 > 0) {
                sb.append(", ");
            }
            int i5 = cVar.f9133d;
            e eVar = (e) cVar.f9136g;
            if (i5 >= eVar.f10721i) {
                throw new NoSuchElementException();
            }
            cVar.f9133d = i5 + 1;
            cVar.f9134e = i5;
            Object obj = eVar.f10716d[i5];
            if (obj == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = eVar.f10717e;
            l.b(objArr);
            Object obj2 = objArr[cVar.f9134e];
            if (obj2 == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            cVar.c();
            i4++;
        }
        sb.append("}");
        String string = sb.toString();
        l.d("toString(...)", string);
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.f10726n;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.f10726n = iVar2;
        return iVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public e(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i4];
        int[] iArr = new int[i4];
        int iHighestOneBit = Integer.highestOneBit((i4 < 1 ? 1 : i4) * 3);
        this.f10716d = objArr;
        this.f10717e = null;
        this.f10718f = iArr;
        this.f10719g = new int[iHighestOneBit];
        this.f10720h = 2;
        this.f10721i = 0;
        this.f10722j = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
