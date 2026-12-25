package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class DataChunk extends Chunk {
    private static final int READ_GRANULARITY = 16384;
    private byte[] data;
    private volatile boolean loadCanceled;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, int i4, Format format, int i5, Object obj, byte[] bArr) {
        super(dataSource, dataSpec, i4, format, i5, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.data = bArr == null ? Util.EMPTY_BYTE_ARRAY : bArr;
    }

    private void maybeExpandData(int i4) {
        byte[] bArr = this.data;
        if (bArr.length < i4 + 16384) {
            this.data = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    public abstract void consume(byte[] bArr, int i4);

    public byte[] getDataHolder() {
        return this.data;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        try {
            this.dataSource.open(this.dataSpec);
            int i4 = 0;
            int i5 = 0;
            while (i4 != -1 && !this.loadCanceled) {
                maybeExpandData(i5);
                i4 = this.dataSource.read(this.data, i5, 16384);
                if (i4 != -1) {
                    i5 += i4;
                }
            }
            if (!this.loadCanceled) {
                consume(this.data, i5);
            }
        } finally {
            DataSourceUtil.closeQuietly(this.dataSource);
        }
    }
}
