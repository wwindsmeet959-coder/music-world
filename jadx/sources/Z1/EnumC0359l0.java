package Z1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Z1.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0359l0 implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0359l0 f5495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0359l0[] f5496e;

    static {
        EnumC0359l0 enumC0359l0 = new EnumC0359l0("INSTANCE", 0);
        f5495d = enumC0359l0;
        f5496e = new EnumC0359l0[]{enumC0359l0};
    }

    public static EnumC0359l0 valueOf(String str) {
        return (EnumC0359l0) Enum.valueOf(EnumC0359l0.class, str);
    }

    public static EnumC0359l0[] values() {
        return (EnumC0359l0[]) f5496e.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        android.support.v4.media.session.b.B("no calls to next() since the last call to remove()", false);
    }
}
