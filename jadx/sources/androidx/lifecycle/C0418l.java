package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0418l {
    public static EnumC0420n a(EnumC0421o enumC0421o) {
        E2.l.e("state", enumC0421o);
        int iOrdinal = enumC0421o.ordinal();
        if (iOrdinal == 2) {
            return EnumC0420n.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return EnumC0420n.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return EnumC0420n.ON_PAUSE;
    }

    public static EnumC0420n b(EnumC0421o enumC0421o) {
        E2.l.e("state", enumC0421o);
        int iOrdinal = enumC0421o.ordinal();
        if (iOrdinal == 1) {
            return EnumC0420n.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC0420n.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC0420n.ON_RESUME;
    }
}
