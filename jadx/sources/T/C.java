package T;

import J.C0103d;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class C implements List, F2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f3238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3241g;

    public C(t tVar, int i4, int i5) {
        this.f3238d = tVar;
        this.f3239e = i4;
        this.f3240f = tVar.j();
        this.f3241g = i5 - i4;
    }

    public final void a() {
        if (this.f3238d.j() != this.f3240f) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i4 = this.f3239e + this.f3241g;
        t tVar = this.f3238d;
        tVar.add(i4, obj);
        this.f3241g++;
        this.f3240f = tVar.j();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f3241g, collection);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0070 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clear() {
        /*
            r11 = this;
            int r0 = r11.f3241g
            if (r0 <= 0) goto L84
            r11.a()
            T.t r0 = r11.f3238d
            int r1 = r11.f3239e
            int r2 = r11.f3241g
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = T.u.f3317a
            monitor-enter(r3)
            T.r r4 = r0.f3316d     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r5, r4)     // Catch: java.lang.Throwable -> L81
            T.A r4 = T.p.i(r4)     // Catch: java.lang.Throwable -> L81
            T.r r4 = (T.r) r4     // Catch: java.lang.Throwable -> L81
            int r5 = r4.f3311d     // Catch: java.lang.Throwable -> L81
            N.c r4 = r4.f3310c     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)
            E2.l.b(r4)
            N.f r6 = r4.j()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            N.c r6 = r6.h()
            boolean r4 = E2.l.a(r6, r4)
            r7 = 0
            if (r4 != 0) goto L76
            T.r r4 = r0.f3316d
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r8, r4)
            java.lang.Object r8 = T.p.f3300b
            monitor-enter(r8)
            T.i r9 = T.p.k()     // Catch: java.lang.Throwable -> L70
            T.A r4 = T.p.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L70
            T.r r4 = (T.r) r4     // Catch: java.lang.Throwable -> L70
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L70
            int r10 = r4.f3311d     // Catch: java.lang.Throwable -> L65
            if (r10 != r5) goto L67
            r4.f3310c = r6     // Catch: java.lang.Throwable -> L65
            int r10 = r10 + 1
            r4.f3311d = r10     // Catch: java.lang.Throwable -> L65
            int r5 = r4.f3312e     // Catch: java.lang.Throwable -> L65
            r6 = 1
            int r5 = r5 + r6
            r4.f3312e = r5     // Catch: java.lang.Throwable -> L65
            goto L68
        L65:
            r0 = move-exception
            goto L72
        L67:
            r6 = r7
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r8)
            T.p.n(r9, r0)
            if (r6 == 0) goto L11
            goto L76
        L70:
            r0 = move-exception
            goto L74
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L70
        L74:
            monitor-exit(r8)
            throw r0
        L76:
            r11.f3241g = r7
            T.t r0 = r11.f3238d
            int r0 = r0.j()
            r11.f3240f = r0
            goto L84
        L81:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C.clear():void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a();
        u.a(i4, this.f3241g);
        return this.f3238d.get(this.f3239e + i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i4 = this.f3241g;
        int i5 = this.f3239e;
        Iterator it = E1.b.h0(i5, i4 + i5).iterator();
        while (it.hasNext()) {
            int iA = ((K2.c) it).a();
            if (E2.l.a(obj, this.f3238d.get(iA))) {
                return iA - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3241g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i4 = this.f3241g;
        int i5 = this.f3239e;
        for (int i6 = (i4 + i5) - 1; i6 >= i5; i6--) {
            if (E2.l.a(obj, this.f3238d.get(i6))) {
                return i6 - i5;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z3 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z3) {
                    z3 = true;
                }
            }
            return z3;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.a()
            T.t r0 = r13.f3238d
            int r1 = r13.f3239e
            int r2 = r13.f3241g
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = T.u.f3317a
            monitor-enter(r4)
            T.r r5 = r0.f3316d     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r6, r5)     // Catch: java.lang.Throwable -> L8d
            T.A r5 = T.p.i(r5)     // Catch: java.lang.Throwable -> L8d
            T.r r5 = (T.r) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.f3311d     // Catch: java.lang.Throwable -> L8d
            N.c r5 = r5.f3310c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            E2.l.b(r5)
            N.f r7 = r5.j()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            N.c r7 = r7.h()
            boolean r5 = E2.l.a(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            T.r r5 = r0.f3316d
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r10, r5)
            java.lang.Object r10 = T.p.f3300b
            monitor-enter(r10)
            T.i r11 = T.p.k()     // Catch: java.lang.Throwable -> L6e
            T.A r5 = T.p.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            T.r r5 = (T.r) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.f3311d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.f3310c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.f3311d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.f3312e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.f3312e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r14 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            T.p.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r14 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r14     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r14
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            T.t r14 = r13.f3238d
            int r14 = r14.j()
            r13.f3240f = r14
            int r14 = r13.f3241g
            int r14 = r14 - r3
            r13.f3241g = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: T.C.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        u.a(i4, this.f3241g);
        a();
        int i5 = i4 + this.f3239e;
        t tVar = this.f3238d;
        Object obj2 = tVar.set(i5, obj);
        this.f3240f = tVar.j();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3241g;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (!(i4 >= 0 && i4 <= i5 && i5 <= this.f3241g)) {
            C0103d.X("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i6 = this.f3239e;
        return new C(this.f3238d, i4 + i6, i5 + i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return E2.k.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        a();
        E2.u uVar = new E2.u();
        uVar.f879d = i4 - 1;
        return new B(uVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return E2.k.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        a();
        int i5 = i4 + this.f3239e;
        t tVar = this.f3238d;
        boolean zAddAll = tVar.addAll(i5, collection);
        if (zAddAll) {
            this.f3241g = collection.size() + this.f3241g;
            this.f3240f = tVar.j();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        a();
        int i5 = this.f3239e + i4;
        t tVar = this.f3238d;
        Object objRemove = tVar.remove(i5);
        this.f3241g--;
        this.f3240f = tVar.j();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        a();
        int i5 = this.f3239e + i4;
        t tVar = this.f3238d;
        tVar.add(i5, obj);
        this.f3241g++;
        this.f3240f = tVar.j();
    }
}
