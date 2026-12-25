package p037k;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f8637h = new HashMap();

    @Override // p037k.f
    public final c a(Object obj) {
        return (c) this.f8637h.get(obj);
    }

    @Override // p037k.f
    public final Object g(Object obj) {
        Object objG = super.g(obj);
        this.f8637h.remove(obj);
        return objG;
    }
}
