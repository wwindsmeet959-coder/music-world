package p037k;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f8644g;

    public c(Object obj, Object obj2) {
        this.f8641d = obj;
        this.f8642e = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f8641d.equals(cVar.f8641d) && this.f8642e.equals(cVar.f8642e);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8641d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8642e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f8641d.hashCode() ^ this.f8642e.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f8641d + "=" + this.f8642e;
    }
}
