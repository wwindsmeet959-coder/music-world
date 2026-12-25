package N2;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Charset f2614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Charset f2615c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        E2.l.d("forName(...)", charsetForName);
        f2613a = charsetForName;
        E2.l.d("forName(...)", Charset.forName("UTF-16"));
        E2.l.d("forName(...)", Charset.forName("UTF-16BE"));
        E2.l.d("forName(...)", Charset.forName("UTF-16LE"));
        E2.l.d("forName(...)", Charset.forName("US-ASCII"));
        E2.l.d("forName(...)", Charset.forName("ISO-8859-1"));
    }
}
