package N2;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p067r2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f2635d;

    public h(i iVar) {
        this.f2635d = iVar;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f2635d.f2636a.groupCount() + 1;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        String strGroup = this.f2635d.f2636a.group(i4);
        return strGroup == null ? "" : strGroup;
    }

    @Override // p067r2.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // p067r2.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
