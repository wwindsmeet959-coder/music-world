package p041l;

import E2.l;
import androidx.datastore.preferences.protobuf.g0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p045m.a;
import p067r2.k;

/* JADX INFO: renamed from: l.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0630e implements Map {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f8739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0 f8741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0627b f8742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0629d f8743i;

    public C0630e(int i4) {
        this.f8738d = i4 == 0 ? a.f8926a : new int[i4];
        this.f8739e = i4 == 0 ? a.f8928c : new Object[i4 << 1];
    }

    public final int a(Object obj) {
        int i4 = this.f8740f * 2;
        Object[] objArr = this.f8739e;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public final boolean b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Method merged with bridge method: containsKey(Ljava/lang/Object;)Z */
    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.f8740f > 0) {
            this.f8738d = a.f8926a;
            this.f8739e = a.f8928c;
            this.f8740f = 0;
        }
        if (this.f8740f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(int i4, Object obj) {
        int i5 = this.f8740f;
        if (i5 == 0) {
            return -1;
        }
        int iA = a.a(i5, i4, this.f8738d);
        if (iA < 0 || l.a(obj, this.f8739e[iA << 1])) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i5 && this.f8738d[i6] == i4) {
            if (l.a(obj, this.f8739e[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f8738d[i7] == i4; i7--) {
            if (l.a(obj, this.f8739e[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g0 g0Var = this.f8741g;
        if (g0Var != null) {
            return g0Var;
        }
        g0 g0Var2 = new g0(this, 1);
        this.f8741g = g0Var2;
        return g0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0630e) {
                int i4 = this.f8740f;
                if (i4 != ((C0630e) obj).f8740f) {
                    return false;
                }
                C0630e c0630e = (C0630e) obj;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object objG = g(i5);
                    Object objK = k(i5);
                    Object obj2 = c0630e.get(objG);
                    if (objK == null) {
                        if (obj2 != null || !c0630e.containsKey(objG)) {
                            return false;
                        }
                    } else if (!objK.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f8740f != ((Map) obj).size()) {
                return false;
            }
            int i6 = this.f8740f;
            for (int i7 = 0; i7 < i6; i7++) {
                Object objG2 = g(i7);
                Object objK2 = k(i7);
                Object obj3 = ((Map) obj).get(objG2);
                if (objK2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objG2)) {
                        return false;
                    }
                } else if (!objK2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int f() {
        int i4 = this.f8740f;
        if (i4 == 0) {
            return -1;
        }
        int iA = a.a(i4, 0, this.f8738d);
        if (iA < 0 || this.f8739e[iA << 1] == null) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f8738d[i5] == 0) {
            if (this.f8739e[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f8738d[i6] == 0; i6--) {
            if (this.f8739e[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    public final Object g(int i4) {
        boolean z3 = false;
        if (i4 >= 0 && i4 < this.f8740f) {
            z3 = true;
        }
        if (z3) {
            return this.f8739e[i4 << 1];
        }
        a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return this.f8739e[(iE << 1) + 1];
        }
        return null;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f8739e[(iE << 1) + 1] : obj2;
    }

    /* JADX DEBUG: Method merged with bridge method: remove(Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int[] iArr = this.f8738d;
        Object[] objArr = this.f8739e;
        int i4 = this.f8740f;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i4) {
        if (!(i4 >= 0 && i4 < this.f8740f)) {
            a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        Object[] objArr = this.f8739e;
        int i5 = i4 << 1;
        Object obj = objArr[i5 + 1];
        int i6 = this.f8740f;
        if (i6 <= 1) {
            clear();
        } else {
            int i7 = i6 - 1;
            int[] iArr = this.f8738d;
            if (iArr.length <= 8 || i6 >= iArr.length / 3) {
                if (i4 < i7) {
                    int i8 = i4 + 1;
                    k.x(i4, i8, i6, iArr, iArr);
                    Object[] objArr2 = this.f8739e;
                    k.y(i5, i8 << 1, i6 << 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.f8739e;
                int i9 = i7 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                int i10 = i6 > 8 ? i6 + (i6 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
                l.d("copyOf(this, newSize)", iArrCopyOf);
                this.f8738d = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f8739e, i10 << 1);
                l.d("copyOf(this, newSize)", objArrCopyOf);
                this.f8739e = objArrCopyOf;
                if (i6 != this.f8740f) {
                    throw new ConcurrentModificationException();
                }
                if (i4 > 0) {
                    k.x(0, 0, i4, iArr, this.f8738d);
                    k.y(0, 0, i5, objArr, this.f8739e);
                }
                if (i4 < i7) {
                    int i11 = i4 + 1;
                    k.x(i4, i11, i6, iArr, this.f8738d);
                    k.y(i5, i11 << 1, i6 << 1, objArr, this.f8739e);
                }
            }
            if (i6 != this.f8740f) {
                throw new ConcurrentModificationException();
            }
            this.f8740f = i7;
        }
        return obj;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f8740f <= 0;
    }

    public final Object j(int i4, Object obj) {
        boolean z3 = false;
        if (i4 >= 0 && i4 < this.f8740f) {
            z3 = true;
        }
        if (!z3) {
            a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f8739e;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public final Object k(int i4) {
        boolean z3 = false;
        if (i4 >= 0 && i4 < this.f8740f) {
            z3 = true;
        }
        if (z3) {
            return this.f8739e[(i4 << 1) + 1];
        }
        a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0627b c0627b = this.f8742h;
        if (c0627b != null) {
            return c0627b;
        }
        C0627b c0627b2 = new C0627b(this);
        this.f8742h = c0627b2;
        return c0627b2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i4 = this.f8740f;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iD = obj != null ? d(iHashCode, obj) : f();
        if (iD >= 0) {
            int i5 = (iD << 1) + 1;
            Object[] objArr = this.f8739e;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~iD;
        int[] iArr = this.f8738d;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f8738d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8739e, i7 << 1);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f8739e = objArrCopyOf;
            if (i4 != this.f8740f) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f8738d;
            int i8 = i6 + 1;
            k.x(i8, i6, i4, iArr2, iArr2);
            Object[] objArr2 = this.f8739e;
            k.y(i8 << 1, i6 << 1, this.f8740f << 1, objArr2, objArr2);
        }
        int i9 = this.f8740f;
        if (i4 == i9) {
            int[] iArr3 = this.f8738d;
            if (i6 < iArr3.length) {
                iArr3[i6] = iHashCode;
                Object[] objArr3 = this.f8739e;
                int i10 = i6 << 1;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f8740f = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f8740f;
        int i4 = this.f8740f;
        int[] iArr = this.f8738d;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f8738d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8739e, size * 2);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f8739e = objArrCopyOf;
        }
        if (this.f8740f != i4) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE, obj2);
        }
        return null;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8740f;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8740f * 28);
        sb.append('{');
        int i4 = this.f8740f;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object objG = g(i5);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objK = k(i5);
            if (objK != sb) {
                sb.append(objK);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        C0629d c0629d = this.f8743i;
        if (c0629d != null) {
            return c0629d;
        }
        C0629d c0629d2 = new C0629d(this);
        this.f8743i = c0629d2;
        return c0629d2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0 || !l.a(obj2, k(iE))) {
            return false;
        }
        i(iE);
        return true;
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0 || !l.a(obj2, k(iE))) {
            return false;
        }
        j(iE, obj3);
        return true;
    }
}
