package Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p053o.AbstractC0649j;

/* JADX INFO: renamed from: Z1.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355j0 extends O0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Iterator f5488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5489h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0355j0() {
        this.f5485d = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i4 = this.f5485d;
        if (i4 == 4) {
            throw new IllegalStateException();
        }
        int iB = AbstractC0649j.b(i4);
        if (iB == 0) {
            return true;
        }
        if (iB == 2) {
            return false;
        }
        this.f5485d = 4;
        switch (this.f5487f) {
            case 0:
                do {
                    Iterator it = this.f5488g;
                    if (!it.hasNext()) {
                        this.f5485d = 3;
                        next = null;
                    } else {
                        next = it.next();
                    }
                    break;
                } while (!((Y1.f) this.f5489h).apply(next));
                break;
            default:
                do {
                    Iterator it2 = this.f5488g;
                    if (!it2.hasNext()) {
                        this.f5485d = 3;
                        next = null;
                    } else {
                        next = it2.next();
                    }
                    break;
                } while (!((I0) this.f5489h).f5423e.contains(next));
                break;
        }
        this.f5486e = next;
        if (this.f5485d == 3) {
            return false;
        }
        this.f5485d = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5485d = 2;
        Object obj = this.f5486e;
        this.f5486e = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0355j0(Iterator it, Y1.f fVar) {
        this();
        this.f5487f = 0;
        this.f5488g = it;
        this.f5489h = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0355j0(I0 i1) {
        this();
        this.f5487f = 1;
        this.f5489h = i1;
        this.f5488g = i1.f5422d.iterator();
    }
}
