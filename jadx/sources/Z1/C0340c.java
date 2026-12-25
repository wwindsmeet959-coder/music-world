package Z1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: Z1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340c implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f5454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5455e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Collection f5456f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Iterator f5457g = EnumC0359l0.f5495d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0367q f5458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5459i;

    public C0340c(AbstractC0367q abstractC0367q, int i4) {
        this.f5459i = i4;
        this.f5458h = abstractC0367q;
        this.f5454d = abstractC0367q.f5511h.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5454d.hasNext() || this.f5457g.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f5457g.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f5454d.next();
            this.f5455e = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f5456f = collection;
            this.f5457g = collection.iterator();
        }
        Object obj = this.f5455e;
        Object next = this.f5457g.next();
        switch (this.f5459i) {
            case 0:
                return next;
            default:
                return new U(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5457g.remove();
        Collection collection = this.f5456f;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f5454d.remove();
        }
        this.f5458h.f5512i--;
    }
}
