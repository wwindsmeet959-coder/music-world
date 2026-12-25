package Z1;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: Z1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0364o extends AbstractC0360m implements List {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractC0367q f5505i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0364o(AbstractC0367q abstractC0367q, Object obj, List list, AbstractC0360m abstractC0360m) {
        super(abstractC0367q, obj, list, abstractC0360m);
        this.f5505i = abstractC0367q;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        g();
        boolean zIsEmpty = this.f5498e.isEmpty();
        ((List) this.f5498e).add(i4, obj);
        this.f5505i.f5512i++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f5498e).addAll(i4, collection);
        if (zAddAll) {
            this.f5505i.f5512i += this.f5498e.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        g();
        return ((List) this.f5498e).get(i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        g();
        return ((List) this.f5498e).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        g();
        return ((List) this.f5498e).lastIndexOf(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        g();
        return new C0362n(this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        g();
        Object objRemove = ((List) this.f5498e).remove(i4);
        this.f5505i.f5512i--;
        h();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        g();
        return ((List) this.f5498e).set(i4, obj);
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        g();
        List listSubList = ((List) this.f5498e).subList(i4, i5);
        AbstractC0360m abstractC0360m = this.f5499f;
        if (abstractC0360m == null) {
            abstractC0360m = this;
        }
        AbstractC0367q abstractC0367q = this.f5505i;
        abstractC0367q.getClass();
        boolean z3 = listSubList instanceof RandomAccess;
        Object obj = this.f5497d;
        return z3 ? new C0354j(abstractC0367q, obj, listSubList, abstractC0360m) : new C0364o(abstractC0367q, obj, listSubList, abstractC0360m);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        g();
        return new C0362n(this, i4);
    }
}
