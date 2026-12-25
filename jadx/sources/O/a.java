package O;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2650e;

    public a(Object obj, Object obj2) {
        this.f2649d = obj;
        this.f2650e = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && E2.l.a(entry.getKey(), this.f2649d) && E2.l.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2649d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f2650e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f2649d;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap java.lang.Object:IGET), 61, (wrap java.lang.Object:INVOKE) */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2649d);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
