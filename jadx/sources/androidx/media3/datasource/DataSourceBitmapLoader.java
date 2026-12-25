package androidx.media3.datasource;

import Y1.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.util.concurrent.A;
import com.google.common.util.concurrent.B;
import com.google.common.util.concurrent.C;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final j DEFAULT_EXECUTOR_SERVICE = p3.d.M(new b());
    private final DataSource.Factory dataSourceFactory;
    private final B listeningExecutorService;
    private final int maximumOutputDimension;
    private final BitmapFactory.Options options;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DataSourceBitmapLoader(Context context) {
        this((B) Assertions.checkStateNotNull((B) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$decodeBitmap$1(byte[] bArr) {
        return BitmapUtil.decode(bArr, bArr.length, this.options, this.maximumOutputDimension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) {
        return load(this.dataSourceFactory.createDataSource(), uri, this.options, this.maximumOutputDimension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ B lambda$static$0() {
        return p046m0.d.b0(Executors.newSingleThreadExecutor());
    }

    private static Bitmap load(DataSource dataSource, Uri uri, BitmapFactory.Options options, int i4) {
        try {
            dataSource.open(new DataSpec(uri));
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            return BitmapUtil.decode(toEnd, toEnd.length, options, i4);
        } finally {
            dataSource.close();
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public A decodeBitmap(byte[] bArr) {
        return ((C) this.listeningExecutorService).a(new c(this, bArr, 0));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public A loadBitmap(Uri uri) {
        return ((C) this.listeningExecutorService).a(new c(this, uri, 1));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DataSourceBitmapLoader(B b4, DataSource.Factory factory) {
        this(b4, factory, null);
    }

    public DataSourceBitmapLoader(B b4, DataSource.Factory factory, BitmapFactory.Options options) {
        this(b4, factory, options, -1);
    }

    public DataSourceBitmapLoader(B b4, DataSource.Factory factory, BitmapFactory.Options options, int i4) {
        this.listeningExecutorService = b4;
        this.dataSourceFactory = factory;
        this.options = options;
        this.maximumOutputDimension = i4;
    }
}
