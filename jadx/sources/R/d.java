package R;

import J.AbstractC0128p0;
import J.InterfaceC0124n0;
import J.a1;
import O.m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends O.c implements InterfaceC0124n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f3025g = new d(m.f2672e, 0);

    @Override // O.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0128p0) {
            return super.containsKey((AbstractC0128p0) obj);
        }
        return false;
    }

    @Override // p067r2.e, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a1) {
            return super.containsValue((a1) obj);
        }
        return false;
    }

    @Override // O.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0128p0) {
            return (a1) super.get((AbstractC0128p0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0128p0) ? obj2 : (a1) super.getOrDefault((AbstractC0128p0) obj, (a1) obj2);
    }
}
