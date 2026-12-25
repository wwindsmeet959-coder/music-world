package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Comparable f6063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0382a0 f6065f;

    public e0(C0382a0 c0382a0, Comparable comparable, Object obj) {
        this.f6065f = c0382a0;
        this.f6063d = comparable;
        this.f6064e = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f6063d.compareTo(((e0) obj).f6063d);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f6063d;
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.f6064e;
            Object value = entry.getValue();
            if (obj2 == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = obj2.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6063d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6064e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f6063d;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f6064e;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6065f.b();
        Object obj2 = this.f6064e;
        this.f6064e = obj;
        return obj2;
    }

    public final String toString() {
        return this.f6063d + "=" + this.f6064e;
    }
}
