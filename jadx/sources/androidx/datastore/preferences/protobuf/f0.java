package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6068d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f6070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0382a0 f6071g;

    public f0(C0382a0 c0382a0) {
        this.f6071g = c0382a0;
    }

    public final Iterator a() {
        if (this.f6070f == null) {
            this.f6070f = this.f6071g.f6050f.entrySet().iterator();
        }
        return this.f6070f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f6068d + 1;
        C0382a0 c0382a0 = this.f6071g;
        if (i4 >= c0382a0.f6049e.size()) {
            return !c0382a0.f6050f.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f6069e = true;
        int i4 = this.f6068d + 1;
        this.f6068d = i4;
        C0382a0 c0382a0 = this.f6071g;
        return i4 < c0382a0.f6049e.size() ? (Map.Entry) c0382a0.f6049e.get(this.f6068d) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6069e) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f6069e = false;
        int i4 = C0382a0.f6047j;
        C0382a0 c0382a0 = this.f6071g;
        c0382a0.b();
        if (this.f6068d >= c0382a0.f6049e.size()) {
            a().remove();
            return;
        }
        int i5 = this.f6068d;
        this.f6068d = i5 - 1;
        c0382a0.g(i5);
    }
}
