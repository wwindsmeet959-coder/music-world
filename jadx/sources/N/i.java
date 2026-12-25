package N;

import E2.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f2582e = new i(new Object[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f2583d;

    public i(Object[] objArr) {
        this.f2583d = objArr;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f2583d.length;
    }

    @Override // N.c
    public final c g(int i4, Object obj) {
        Object[] objArr = this.f2583d;
        p000a.a.Y(i4, objArr.length);
        if (i4 == objArr.length) {
            return h(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            k.C(0, i4, 6, objArr, objArr2);
            k.y(i4 + 1, i4, objArr.length, objArr, objArr2);
            objArr2[i4] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        l.d("copyOf(this, size)", objArrCopyOf);
        k.y(i4 + 1, i4, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        p000a.a.W(i4, a());
        return this.f2583d[i4];
    }

    @Override // N.c
    public final c h(Object obj) {
        Object[] objArr = this.f2583d;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new e(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        objArrCopyOf[objArr.length] = obj;
        return new i(objArrCopyOf);
    }

    @Override // N.c
    public final c i(Collection collection) {
        Object[] objArr = this.f2583d;
        if (collection.size() + objArr.length > 32) {
            f fVarJ = j();
            fVarJ.addAll(collection);
            return fVarJ.h();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i(objArrCopyOf);
    }

    @Override // p067r2.d, java.util.List
    public final int indexOf(Object obj) {
        return k.I(this.f2583d, obj);
    }

    @Override // N.c
    public final f j() {
        return new f(this, null, this.f2583d, 0);
    }

    @Override // N.c
    public final c k(b bVar) {
        Object[] objArr = this.f2583d;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z3 = false;
        for (int i4 = 0; i4 < length2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z3) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    l.d("copyOf(this, size)", objArrCopyOf);
                    z3 = true;
                    length = i4;
                }
            } else if (z3) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f2582e : new i(k.E(objArrCopyOf, 0, length));
    }

    @Override // N.c
    public final c l(int i4) {
        Object[] objArr = this.f2583d;
        p000a.a.W(i4, objArr.length);
        if (objArr.length == 1) {
            return f2582e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        k.y(i4, i4 + 1, objArr.length, objArr, objArrCopyOf);
        return new i(objArrCopyOf);
    }

    @Override // p067r2.d, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f2583d;
        l.e("<this>", objArr);
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i4 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i4 < 0) {
                    return -1;
                }
                length = i4;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i5 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i5 < 0) {
                    return -1;
                }
                length2 = i5;
            }
        }
    }

    @Override // p067r2.d, java.util.List
    public final ListIterator listIterator(int i4) {
        Object[] objArr = this.f2583d;
        p000a.a.Y(i4, objArr.length);
        return new d(objArr, i4, objArr.length);
    }

    @Override // N.c
    public final c m(int i4, Object obj) {
        Object[] objArr = this.f2583d;
        p000a.a.W(i4, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        l.d("copyOf(this, size)", objArrCopyOf);
        objArrCopyOf[i4] = obj;
        return new i(objArrCopyOf);
    }
}
