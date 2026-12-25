package p021f2;

import p052n2.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static <T> T a(Object obj, Class<T> cls) {
        if (obj instanceof p052n2.a) {
            return cls.cast(obj);
        }
        if (obj instanceof b) {
            return (T) a(((b) obj).generatedComponent(), cls);
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + p052n2.a.class + " or " + b.class);
    }
}
