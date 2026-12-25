package androidx.media3.session;

import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6805b;

    public /* synthetic */ W0(int i4, Object obj) {
        this.f6804a = i4;
        this.f6805b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.SimpleBitmapLoader.b(byte[]):android.graphics.Bitmap */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6804a) {
            case 0:
                return SimpleBitmapLoader.load((Uri) this.f6805b);
            default:
                return SimpleBitmapLoader.decode((byte[]) this.f6805b);
        }
    }
}
