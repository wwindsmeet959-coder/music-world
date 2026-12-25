package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class r implements M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f6126b = new r(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6127a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.datastore.preferences.protobuf.G.<clinit>():void, androidx.datastore.preferences.protobuf.r.<clinit>():void] */
    public /* synthetic */ r(int i4) {
        this.f6127a = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final X a(Class cls) {
        switch (this.f6127a) {
            case 0:
                if (!AbstractC0401u.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (X) AbstractC0401u.f(cls.asSubclass(AbstractC0401u.class)).e(3);
                } catch (Exception e4) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e4);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final boolean b(Class cls) {
        switch (this.f6127a) {
            case 0:
                return AbstractC0401u.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
