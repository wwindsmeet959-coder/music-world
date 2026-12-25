package Z1;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: Z1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0362n extends C0344e implements ListIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0364o f5504h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0362n(C0364o c0364o) {
        super(c0364o);
        this.f5504h = c0364o;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C0364o c0364o = this.f5504h;
        boolean zIsEmpty = c0364o.isEmpty();
        b().add(obj);
        c0364o.f5505i.f5512i++;
        if (zIsEmpty) {
            c0364o.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f5468e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0362n(C0364o c0364o, int i4) {
        super(c0364o, ((List) c0364o.f5498e).listIterator(i4));
        this.f5504h = c0364o;
    }
}
