package N2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2616d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K2.d f2619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f2621i;

    public b(c cVar) {
        this.f2621i = cVar;
        int iC = E1.b.C(cVar.f2623b, 0, cVar.f2622a.length());
        this.f2617e = iC;
        this.f2618f = iC;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [D2.e, E2.m] */
    public final void a() {
        p064q2.i iVar;
        int i4 = this.f2618f;
        if (i4 < 0) {
            this.f2616d = 0;
            this.f2619g = null;
            return;
        }
        c cVar = this.f2621i;
        int i5 = cVar.f2624c;
        CharSequence charSequence = cVar.f2622a;
        if (i5 > 0) {
            int i6 = this.f2620h + 1;
            this.f2620h = i6;
            if (i6 >= i5) {
                this.f2619g = new K2.d(this.f2617e, o.A0(charSequence), 1);
                this.f2618f = -1;
            } else if (i4 > charSequence.length() && (iVar = (p064q2.i) cVar.f2625d.invoke(charSequence, Integer.valueOf(this.f2618f))) != null) {
                int iIntValue = ((Number) iVar.f10128d).intValue();
                int iIntValue2 = ((Number) iVar.f10129e).intValue();
                this.f2619g = E1.b.h0(this.f2617e, iIntValue);
                int i7 = iIntValue + iIntValue2;
                this.f2617e = i7;
                this.f2618f = i7 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f2619g = new K2.d(this.f2617e, o.A0(charSequence), 1);
                this.f2618f = -1;
            }
        } else if (i4 > charSequence.length()) {
            this.f2619g = new K2.d(this.f2617e, o.A0(charSequence), 1);
            this.f2618f = -1;
        } else {
            int iIntValue3 = ((Number) iVar.f10128d).intValue();
            int iIntValue4 = ((Number) iVar.f10129e).intValue();
            this.f2619g = E1.b.h0(this.f2617e, iIntValue3);
            int i8 = iIntValue3 + iIntValue4;
            this.f2617e = i8;
            this.f2618f = i8 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f2616d = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2616d == -1) {
            a();
        }
        return this.f2616d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2616d == -1) {
            a();
        }
        if (this.f2616d == 0) {
            throw new NoSuchElementException();
        }
        K2.d dVar = this.f2619g;
        E2.l.c("null cannot be cast to non-null type kotlin.ranges.IntRange", dVar);
        this.f2619g = null;
        this.f2616d = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
