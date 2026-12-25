package T;

import J.C0103d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class t implements y, List, RandomAccess, F2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f3316d;

    public t() {
        N.i iVar = N.i.f2582e;
        r rVar = new r(iVar);
        if (p.f3299a.i() != null) {
            r rVar2 = new r(iVar);
            rVar2.f3234a = 1;
            rVar.f3235b = rVar2;
        }
        this.f3316d = rVar;
    }

    @Override // T.y
    public final A a() {
        return this.f3316d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.u.f3317a
            monitor-enter(r0)
            T.r r1 = r9.f3316d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r2, r1)     // Catch: java.lang.Throwable -> L5c
            T.A r1 = T.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f3311d     // Catch: java.lang.Throwable -> L5c
            N.c r1 = r1.f3310c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            E2.l.b(r1)
            N.c r3 = r1.h(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            T.r r1 = r9.f3316d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r5, r1)
            java.lang.Object r5 = T.p.f3300b
            monitor-enter(r5)
            T.i r6 = T.p.k()     // Catch: java.lang.Throwable -> L56
            T.A r1 = T.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f3311d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f3310c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f3312e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f3312e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f3311d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            T.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: T.t.add(java.lang.Object):boolean");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return k(new s(i4, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        i iVarK;
        r rVar = this.f3316d;
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
        synchronized (p.f3300b) {
            iVarK = p.k();
            r rVar2 = (r) p.w(rVar, this, iVarK);
            synchronized (u.f3317a) {
                rVar2.f3310c = N.i.f2582e;
                rVar2.f3311d++;
                rVar2.f3312e++;
            }
        }
        p.n(iVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return i().f3310c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return i().f3310c.containsAll(collection);
    }

    @Override // T.y
    public final void g(A a3) {
        a3.f3235b = this.f3316d;
        this.f3316d = (r) a3;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return i().f3310c.get(i4);
    }

    public final r i() {
        r rVar = this.f3316d;
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
        return (r) p.t(rVar, this);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return i().f3310c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return i().f3310c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    public final int j() {
        r rVar = this.f3316d;
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
        return ((r) p.i(rVar)).f3312e;
    }

    public final boolean k(D2.c cVar) {
        int i4;
        N.c cVar2;
        Object objInvoke;
        i iVarK;
        boolean z3;
        do {
            Object obj = u.f3317a;
            synchronized (obj) {
                r rVar = this.f3316d;
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
                r rVar2 = (r) p.i(rVar);
                i4 = rVar2.f3311d;
                cVar2 = rVar2.f3310c;
            }
            E2.l.b(cVar2);
            N.f fVarJ = cVar2.j();
            objInvoke = cVar.invoke(fVarJ);
            N.c cVarH = fVarJ.h();
            if (E2.l.a(cVarH, cVar2)) {
                break;
            }
            r rVar3 = this.f3316d;
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar3);
            synchronized (p.f3300b) {
                iVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, iVarK);
                synchronized (obj) {
                    int i5 = rVar4.f3311d;
                    if (i5 == i4) {
                        rVar4.f3310c = cVarH;
                        rVar4.f3311d = i5 + 1;
                        z3 = true;
                        rVar4.f3312e++;
                    } else {
                        z3 = false;
                    }
                }
            }
            p.n(iVarK, this);
        } while (!z3);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return i().f3310c.lastIndexOf(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        return new x(this, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final Object remove(int i4) {
        int i5;
        N.c cVar;
        i iVarK;
        boolean z3;
        Object obj = get(i4);
        do {
            Object obj2 = u.f3317a;
            synchronized (obj2) {
                r rVar = this.f3316d;
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
                r rVar2 = (r) p.i(rVar);
                i5 = rVar2.f3311d;
                cVar = rVar2.f3310c;
            }
            E2.l.b(cVar);
            N.c cVarL = cVar.l(i4);
            if (E2.l.a(cVarL, cVar)) {
                break;
            }
            r rVar3 = this.f3316d;
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar3);
            synchronized (p.f3300b) {
                iVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, iVarK);
                synchronized (obj2) {
                    int i6 = rVar4.f3311d;
                    if (i6 == i5) {
                        rVar4.f3310c = cVarL;
                        z3 = true;
                        rVar4.f3312e++;
                        rVar4.f3311d = i6 + 1;
                    } else {
                        z3 = false;
                    }
                }
            }
            p.n(iVarK, this);
        } while (!z3);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005c */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.u.f3317a
            monitor-enter(r0)
            T.r r1 = r9.f3316d     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r2, r1)     // Catch: java.lang.Throwable -> L62
            T.A r1 = T.p.i(r1)     // Catch: java.lang.Throwable -> L62
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.f3311d     // Catch: java.lang.Throwable -> L62
            N.c r1 = r1.f3310c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            E2.l.b(r1)
            N.b r3 = new N.b
            r4 = 0
            r3.<init>(r4, r10)
            N.c r3 = r1.k(r3)
            boolean r1 = E2.l.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            T.r r1 = r9.f3316d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r5, r1)
            java.lang.Object r5 = T.p.f3300b
            monitor-enter(r5)
            T.i r6 = T.p.k()     // Catch: java.lang.Throwable -> L5c
            T.A r1 = T.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.f3311d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.f3310c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.f3312e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.f3312e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.f3311d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r10 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            T.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r10 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r10     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r10
        L62:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: T.t.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return k(new N.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        int i5;
        N.c cVar;
        i iVarK;
        boolean z3;
        Object obj2 = get(i4);
        do {
            Object obj3 = u.f3317a;
            synchronized (obj3) {
                r rVar = this.f3316d;
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
                r rVar2 = (r) p.i(rVar);
                i5 = rVar2.f3311d;
                cVar = rVar2.f3310c;
            }
            E2.l.b(cVar);
            N.c cVarM = cVar.m(i4, obj);
            if (cVarM.equals(cVar)) {
                break;
            }
            r rVar3 = this.f3316d;
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar3);
            synchronized (p.f3300b) {
                iVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, iVarK);
                synchronized (obj3) {
                    int i6 = rVar4.f3311d;
                    if (i6 == i5) {
                        rVar4.f3310c = cVarM;
                        rVar4.f3311d = i6 + 1;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
            p.n(iVarK, this);
        } while (!z3);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return i().f3310c.a();
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (i4 >= 0 && i4 <= i5 && i5 <= size()) {
            return new C(this, i4, i5);
        }
        C0103d.X("fromIndex or toIndex are out of bounds");
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return E2.k.a(this);
    }

    public final String toString() {
        r rVar = this.f3316d;
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", rVar);
        return "SnapshotStateList(value=" + ((r) p.i(rVar)).f3310c + ")@" + hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.u.f3317a
            monitor-enter(r0)
            T.r r1 = r9.f3316d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r2, r1)     // Catch: java.lang.Throwable -> L5c
            T.A r1 = T.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f3311d     // Catch: java.lang.Throwable -> L5c
            N.c r1 = r1.f3310c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            E2.l.b(r1)
            N.c r3 = r1.i(r10)
            boolean r1 = E2.l.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            T.r r1 = r9.f3316d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r5, r1)
            java.lang.Object r5 = T.p.f3300b
            monitor-enter(r5)
            T.i r6 = T.p.k()     // Catch: java.lang.Throwable -> L56
            T.A r1 = T.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f3311d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f3310c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f3312e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f3312e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f3311d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            T.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: T.t.addAll(java.util.Collection):boolean");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new x(this, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return E2.k.b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = T.u.f3317a
            monitor-enter(r0)
            T.r r1 = r7.f3316d     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r2, r1)     // Catch: java.lang.Throwable -> L5a
            T.A r1 = T.p.i(r1)     // Catch: java.lang.Throwable -> L5a
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f3311d     // Catch: java.lang.Throwable -> L5a
            N.c r1 = r1.f3310c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            E2.l.b(r1)
            N.c r3 = r1.g(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            T.r r1 = r7.f3316d
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r4, r1)
            java.lang.Object r4 = T.p.f3300b
            monitor-enter(r4)
            T.i r5 = T.p.k()     // Catch: java.lang.Throwable -> L54
            T.A r1 = T.p.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f3311d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f3310c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f3312e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f3312e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f3311d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            T.p.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: T.t.add(int, java.lang.Object):void");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005f */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remove(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.u.f3317a
            monitor-enter(r0)
            T.r r1 = r9.f3316d     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r2, r1)     // Catch: java.lang.Throwable -> L65
            T.A r1 = T.p.i(r1)     // Catch: java.lang.Throwable -> L65
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.f3311d     // Catch: java.lang.Throwable -> L65
            N.c r1 = r1.f3310c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            E2.l.b(r1)
            int r3 = r1.indexOf(r10)
            r4 = -1
            if (r3 == r4) goto L24
            N.c r3 = r1.l(r3)
            goto L25
        L24:
            r3 = r1
        L25:
            boolean r1 = E2.l.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2d
            goto L5e
        L2d:
            T.r r1 = r9.f3316d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            E2.l.c(r5, r1)
            java.lang.Object r5 = T.p.f3300b
            monitor-enter(r5)
            T.i r6 = T.p.k()     // Catch: java.lang.Throwable -> L5f
            T.A r1 = T.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5f
            T.r r1 = (T.r) r1     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5f
            int r7 = r1.f3311d     // Catch: java.lang.Throwable -> L54
            r8 = 1
            if (r7 != r2) goto L56
            r1.f3310c = r3     // Catch: java.lang.Throwable -> L54
            int r2 = r1.f3312e     // Catch: java.lang.Throwable -> L54
            int r2 = r2 + r8
            r1.f3312e = r2     // Catch: java.lang.Throwable -> L54
            int r7 = r7 + 1
            r1.f3311d = r7     // Catch: java.lang.Throwable -> L54
            r4 = r8
            goto L56
        L54:
            r10 = move-exception
            goto L61
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)
            T.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5e:
            return r4
        L5f:
            r10 = move-exception
            goto L63
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r10     // Catch: java.lang.Throwable -> L5f
        L63:
            monitor-exit(r5)
            throw r10
        L65:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: T.t.remove(java.lang.Object):boolean");
    }
}
