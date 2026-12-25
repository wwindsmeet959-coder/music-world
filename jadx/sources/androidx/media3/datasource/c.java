package androidx.media3.datasource;

import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataSourceBitmapLoader f6346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6347c;

    public /* synthetic */ c(DataSourceBitmapLoader dataSourceBitmapLoader, Object obj, int i4) {
        this.f6345a = i4;
        this.f6346b = dataSourceBitmapLoader;
        this.f6347c = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.datasource.DataSourceBitmapLoader.c(androidx.media3.datasource.DataSourceBitmapLoader, android.net.Uri):android.graphics.Bitmap */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6345a) {
            case 0:
                return this.f6346b.lambda$decodeBitmap$1((byte[]) this.f6347c);
            default:
                return this.f6346b.lambda$loadBitmap$2((Uri) this.f6347c);
        }
    }
}
