package p055o1;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f9528e;

    public a(f fVar) {
        this.f9528e = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j4, byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (j4 < 0) {
            return -1;
        }
        try {
            long j5 = this.f9527d;
            f fVar = this.f9528e;
            if (j5 != j4) {
                if (j5 >= 0 && j4 >= j5 + ((long) fVar.f9529d.available())) {
                    return -1;
                }
                fVar.c(j4);
                this.f9527d = j4;
            }
            if (i5 > fVar.f9529d.available()) {
                i5 = fVar.f9529d.available();
            }
            int i6 = fVar.read(bArr, i4, i5);
            if (i6 >= 0) {
                this.f9527d += (long) i6;
                return i6;
            }
        } catch (IOException unused) {
        }
        this.f9527d = -1L;
        return -1;
    }
}
