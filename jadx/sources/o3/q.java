package o3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static int a(int i4, int i5, int i6) throws IOException {
        if ((i5 & 8) != 0) {
            i4--;
        }
        if (i6 <= i4) {
            return i4 - i6;
        }
        throw new IOException(p046m0.a.d(i6, i4, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
