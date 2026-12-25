package p071s2;

import E2.l;
import F2.a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Map.Entry, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10714e;

    public d(e eVar, int i4) {
        l.e("map", eVar);
        this.f10713d = eVar;
        this.f10714e = i4;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (l.a(entry.getKey(), getKey()) && l.a(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10713d.f10716d[this.f10714e];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f10713d.f10717e;
        l.b(objArr);
        return objArr[this.f10714e];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        e eVar = this.f10713d;
        eVar.c();
        Object[] objArr = eVar.f10717e;
        if (objArr == null) {
            int length = eVar.f10716d.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            eVar.f10717e = objArr;
        }
        int i4 = this.f10714e;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap java.lang.Object:INVOKE), 61, (wrap java.lang.Object:INVOKE) */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
