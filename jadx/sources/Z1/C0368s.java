package Z1;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Z1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0368s extends AbstractCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC0367q f5517e;

    public /* synthetic */ C0368s(AbstractC0367q abstractC0367q, int i4) {
        this.f5516d = i4;
        this.f5517e = abstractC0367q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f5516d) {
            case 0:
                this.f5517e.f();
                break;
            default:
                this.f5517e.f();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f5516d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f5517e.c(entry.getKey(), entry.getValue());
            default:
                return this.f5517e.d(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f5516d) {
            case 0:
                return new C0340c(this.f5517e, 1);
            default:
                return new C0340c(this.f5517e, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f5516d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f5517e.remove(entry.getKey(), entry.getValue());
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f5516d) {
            case 0:
                break;
        }
        return this.f5517e.f5512i;
    }
}
