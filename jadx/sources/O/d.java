package O;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n[] f2656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2658f = true;

    public d(m mVar, n[] nVarArr) {
        this.f2656d = nVarArr;
        nVarArr[0].a(mVar.f2676d, Integer.bitCount(mVar.f2673a) * 2, 0);
        this.f2657e = 0;
        a();
    }

    public final void a() {
        int i4 = this.f2657e;
        n[] nVarArr = this.f2656d;
        n nVar = nVarArr[i4];
        if (nVar.f2679f < nVar.f2678e) {
            return;
        }
        while (-1 < i4) {
            int iB = b(i4);
            if (iB == -1) {
                n nVar2 = nVarArr[i4];
                int i5 = nVar2.f2679f;
                Object[] objArr = nVar2.f2677d;
                if (i5 < objArr.length) {
                    int length = objArr.length;
                    nVar2.f2679f = i5 + 1;
                    iB = b(i4);
                }
            }
            if (iB != -1) {
                this.f2657e = iB;
                return;
            }
            if (i4 > 0) {
                n nVar3 = nVarArr[i4 - 1];
                int i6 = nVar3.f2679f;
                int length2 = nVar3.f2677d.length;
                nVar3.f2679f = i6 + 1;
            }
            nVarArr[i4].a(m.f2672e.f2676d, 0, 0);
            i4--;
        }
        this.f2658f = false;
    }

    public final int b(int i4) {
        n[] nVarArr = this.f2656d;
        n nVar = nVarArr[i4];
        int i5 = nVar.f2679f;
        if (i5 < nVar.f2678e) {
            return i4;
        }
        Object[] objArr = nVar.f2677d;
        if (i5 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i5];
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>", obj);
        m mVar = (m) obj;
        if (i4 == 6) {
            n nVar2 = nVarArr[i4 + 1];
            Object[] objArr2 = mVar.f2676d;
            nVar2.a(objArr2, objArr2.length, 0);
        } else {
            nVarArr[i4 + 1].a(mVar.f2676d, Integer.bitCount(mVar.f2673a) * 2, 0);
        }
        return b(i4 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2658f;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f2658f) {
            throw new NoSuchElementException();
        }
        Object next = this.f2656d[this.f2657e].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
