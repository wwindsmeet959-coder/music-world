package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.datasource.DataSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6586f;

    public /* synthetic */ f(Object obj, Object obj2, int i4) {
        this.f6584d = i4;
        this.f6585e = obj;
        this.f6586f = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ProgressiveMediaSource.Factory.b(Y1.j, androidx.media3.common.util.Consumer):androidx.media3.exoplayer.util.ReleasableExecutor */
    @Override // Y1.j
    public final Object get() {
        switch (this.f6584d) {
            case 0:
                return ((DefaultMediaSourceFactory.DelegateFactoryLoader) this.f6585e).lambda$loadSupplier$4((DataSource.Factory) this.f6586f);
            default:
                return ProgressiveMediaSource.Factory.lambda$setDownloadExecutor$1((Y1.j) this.f6585e, (Consumer) this.f6586f);
        }
    }
}
