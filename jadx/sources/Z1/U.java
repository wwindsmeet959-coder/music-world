package Z1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class U extends r implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5439e;

    public U(Object obj, Object obj2) {
        this.f5438d = obj;
        this.f5439e = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f5438d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f5439e;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
