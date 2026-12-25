package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DataSourceUtil {
    private DataSourceUtil() {
    }

    public static void closeQuietly(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] readExactly(DataSource dataSource, int i4) {
        byte[] bArr = new byte[i4];
        int i5 = 0;
        while (i5 < i4) {
            int i6 = dataSource.read(bArr, i5, i4 - i5);
            if (i6 == -1) {
                throw new IllegalStateException(p046m0.a.d(i5, i4, "Not enough data could be read: ", " < "));
            }
            i5 += i6;
        }
        return bArr;
    }

    public static byte[] readToEnd(DataSource dataSource) {
        byte[] bArrCopyOf = new byte[1024];
        int i4 = 0;
        int i5 = 0;
        while (i4 != -1) {
            if (i5 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            i4 = dataSource.read(bArrCopyOf, i5, bArrCopyOf.length - i5);
            if (i4 != -1) {
                i5 += i4;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i5);
    }
}
