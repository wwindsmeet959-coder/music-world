package Z1;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f5385m = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object f5386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f5387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Object[] f5388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Object[] f5389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f5390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f5391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient A f5392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient A f5393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient C f5394l;

    public static D a(int i4) {
        D d4 = new D();
        android.support.v4.media.session.b.v("Expected size must be >= 0", i4 >= 0);
        d4.f5390h = E1.b.E(i4, 1);
        return d4;
    }

    public final Map b() {
        Object obj = this.f5386d;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.f5390h & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f5390h += 32;
        Map mapB = b();
        if (mapB != null) {
            this.f5390h = E1.b.E(size(), 3);
            mapB.clear();
            this.f5386d = null;
            this.f5391i = 0;
            return;
        }
        Arrays.fill(i(), 0, this.f5391i, (Object) null);
        Arrays.fill(j(), 0, this.f5391i, (Object) null);
        Object obj = this.f5386d;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(h(), 0, this.f5391i, 0);
        this.f5391i = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i4 = 0; i4 < this.f5391i; i4++) {
            if (p000a.a.f0(obj, j()[i4])) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (f()) {
            return -1;
        }
        int iQ = AbstractC0374y.q(obj);
        int iC = c();
        Object obj2 = this.f5386d;
        Objects.requireNonNull(obj2);
        int iR = AbstractC0374y.r(iQ & iC, obj2);
        if (iR == 0) {
            return -1;
        }
        int i4 = ~iC;
        int i5 = iQ & i4;
        do {
            int i6 = iR - 1;
            int i7 = h()[i6];
            if ((i7 & i4) == i5 && p000a.a.f0(obj, i()[i6])) {
                return i6;
            }
            iR = i7 & iC;
        } while (iR != 0);
        return -1;
    }

    public final void e(int i4, int i5) {
        Object obj = this.f5386d;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        Object[] objArrI = i();
        Object[] objArrJ = j();
        int size = size();
        int i6 = size - 1;
        if (i4 >= i6) {
            objArrI[i4] = null;
            objArrJ[i4] = null;
            iArrH[i4] = 0;
            return;
        }
        Object obj2 = objArrI[i6];
        objArrI[i4] = obj2;
        objArrJ[i4] = objArrJ[i6];
        objArrI[i6] = null;
        objArrJ[i6] = null;
        iArrH[i4] = iArrH[i6];
        iArrH[i6] = 0;
        int iQ = AbstractC0374y.q(obj2) & i5;
        int iR = AbstractC0374y.r(iQ, obj);
        if (iR == size) {
            AbstractC0374y.s(iQ, i4 + 1, obj);
            return;
        }
        while (true) {
            int i7 = iR - 1;
            int i8 = iArrH[i7];
            int i9 = i8 & i5;
            if (i9 == size) {
                iArrH[i7] = AbstractC0374y.k(i8, i4 + 1, i5);
                return;
            }
            iR = i9;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        A a3 = this.f5393k;
        if (a3 != null) {
            return a3;
        }
        A a4 = new A(this, 0);
        this.f5393k = a4;
        return a4;
    }

    public final boolean f() {
        return this.f5386d == null;
    }

    public final Object g(Object obj) {
        boolean zF = f();
        Object obj2 = f5385m;
        if (zF) {
            return obj2;
        }
        int iC = c();
        Object obj3 = this.f5386d;
        Objects.requireNonNull(obj3);
        int iM = AbstractC0374y.m(obj, null, iC, obj3, h(), i(), null);
        if (iM == -1) {
            return obj2;
        }
        Object obj4 = j()[iM];
        e(iM, iC);
        this.f5391i--;
        this.f5390h += 32;
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        return j()[iD];
    }

    public final int[] h() {
        int[] iArr = this.f5387e;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] i() {
        Object[] objArr = this.f5388f;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.f5389g;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int k(int i4, int i5, int i6, int i7) {
        Object objD = AbstractC0374y.d(i5);
        int i8 = i5 - 1;
        if (i7 != 0) {
            AbstractC0374y.s(i6 & i8, i7 + 1, objD);
        }
        Object obj = this.f5386d;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        for (int i9 = 0; i9 <= i4; i9++) {
            int iR = AbstractC0374y.r(i9, obj);
            while (iR != 0) {
                int i10 = iR - 1;
                int i11 = iArrH[i10];
                int i12 = ((~i4) & i11) | i9;
                int i13 = i12 & i8;
                int iR2 = AbstractC0374y.r(i13, objD);
                AbstractC0374y.s(i13, iR, objD);
                iArrH[i10] = AbstractC0374y.k(i12, iR2, i8);
                iR = i11 & i4;
            }
        }
        this.f5386d = objD;
        this.f5390h = AbstractC0374y.k(this.f5390h, 32 - Integer.numberOfLeadingZeros(i8), 31);
        return i8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        A a3 = this.f5392j;
        if (a3 != null) {
            return a3;
        }
        A a4 = new A(this, 1);
        this.f5392j = a4;
        return a4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d5 -> B:27:0x00bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x00aa
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            boolean r3 = r18.f()
            r4 = 1
            if (r3 == 0) goto L3f
            boolean r3 = r18.f()
            java.lang.String r5 = "Arrays already allocated"
            android.support.v4.media.session.b.B(r5, r3)
            int r3 = r0.f5390h
            int r5 = Z1.AbstractC0374y.t(r3)
            java.lang.Object r6 = Z1.AbstractC0374y.d(r5)
            r0.f5386d = r6
            int r5 = r5 - r4
            int r5 = java.lang.Integer.numberOfLeadingZeros(r5)
            int r5 = 32 - r5
            int r6 = r0.f5390h
            r7 = 31
            int r5 = Z1.AbstractC0374y.k(r6, r5, r7)
            r0.f5390h = r5
            int[] r5 = new int[r3]
            r0.f5387e = r5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r0.f5388f = r5
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r0.f5389g = r3
        L3f:
            java.util.Map r3 = r18.b()
            if (r3 == 0) goto L4a
            java.lang.Object r1 = r3.put(r1, r2)
            return r1
        L4a:
            int[] r3 = r18.h()
            java.lang.Object[] r5 = r18.i()
            java.lang.Object[] r6 = r18.j()
            int r7 = r0.f5391i
            int r8 = r7 + 1
            int r9 = Z1.AbstractC0374y.q(r19)
            int r10 = r18.c()
            r11 = r9 & r10
            java.lang.Object r12 = r0.f5386d
            java.util.Objects.requireNonNull(r12)
            int r12 = Z1.AbstractC0374y.r(r11, r12)
            if (r12 != 0) goto L85
            if (r8 <= r10) goto L7b
            int r3 = Z1.AbstractC0374y.l(r10)
            int r10 = r0.k(r10, r3, r9, r7)
            goto Lfd
        L7b:
            java.lang.Object r3 = r0.f5386d
            java.util.Objects.requireNonNull(r3)
            Z1.AbstractC0374y.s(r11, r8, r3)
            goto Lfd
        L85:
            int r11 = ~r10
            r15 = r9 & r11
            r16 = 0
        L8a:
            int r12 = r12 - r4
            r13 = r3[r12]
            r14 = r13 & r11
            if (r14 != r15) goto L9e
            r14 = r5[r12]
            boolean r14 = p000a.a.f0(r1, r14)
            if (r14 == 0) goto L9e
            r1 = r6[r12]
            r6[r12] = r2
            return r1
        L9e:
            r14 = r13 & r10
            r17 = r5
            int r5 = r16 + 1
            if (r14 != 0) goto L154
            r6 = 9
            if (r5 < r6) goto Lec
            int r3 = r18.c()
            int r3 = r3 + r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r3, r5)
            boolean r3 = r18.isEmpty()
            r5 = -1
            if (r3 == 0) goto Lbf
        Lbd:
            r13 = r5
            goto Lc0
        Lbf:
            r13 = 0
        Lc0:
            if (r13 < 0) goto Ld8
            java.lang.Object[] r3 = r18.i()
            r3 = r3[r13]
            java.lang.Object[] r6 = r18.j()
            r6 = r6[r13]
            r4.put(r3, r6)
            int r13 = r13 + 1
            int r3 = r0.f5391i
            if (r13 >= r3) goto Lbd
            goto Lc0
        Ld8:
            r0.f5386d = r4
            r3 = 0
            r0.f5387e = r3
            r0.f5388f = r3
            r0.f5389g = r3
            int r3 = r0.f5390h
            int r3 = r3 + 32
            r0.f5390h = r3
            java.lang.Object r1 = r4.put(r1, r2)
            return r1
        Lec:
            if (r8 <= r10) goto Lf7
            int r3 = Z1.AbstractC0374y.l(r10)
            int r10 = r0.k(r10, r3, r9, r7)
            goto Lfd
        Lf7:
            int r5 = Z1.AbstractC0374y.k(r13, r8, r10)
            r3[r12] = r5
        Lfd:
            int[] r3 = r18.h()
            int r3 = r3.length
            if (r8 <= r3) goto L133
            int r5 = r3 >>> 1
            int r5 = java.lang.Math.max(r4, r5)
            int r5 = r5 + r3
            r4 = r4 | r5
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            int r4 = java.lang.Math.min(r5, r4)
            if (r4 == r3) goto L133
            int[] r3 = r18.h()
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f5387e = r3
            java.lang.Object[] r3 = r18.i()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f5388f = r3
            java.lang.Object[] r3 = r18.j()
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            r0.f5389g = r3
        L133:
            r12 = 0
            int r3 = Z1.AbstractC0374y.k(r9, r12, r10)
            int[] r4 = r18.h()
            r4[r7] = r3
            java.lang.Object[] r3 = r18.i()
            r3[r7] = r1
            java.lang.Object[] r1 = r18.j()
            r1[r7] = r2
            r0.f5391i = r8
            int r1 = r0.f5390h
            int r1 = r1 + 32
            r0.f5390h = r1
            r13 = 0
            return r13
        L154:
            r16 = r5
            r12 = r14
            r5 = r17
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.D.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objG = g(obj);
        if (objG == f5385m) {
            return null;
        }
        return objG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.f5391i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C c4 = this.f5394l;
        if (c4 != null) {
            return c4;
        }
        C c5 = new C(this);
        this.f5394l = c5;
        return c5;
    }
}
