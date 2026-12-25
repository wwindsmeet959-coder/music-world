package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0403w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f6139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6140b;

    static {
        Charset.forName("US-ASCII");
        f6139a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f6140b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0389h(bArr, 0, 0, false).e(0);
        } catch (C0405y e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public static void a(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j4) {
        return (int) (j4 ^ (j4 >>> 32));
    }
}
