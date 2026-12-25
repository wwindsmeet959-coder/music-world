package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Handler.Callback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CompositeMediaSource f6577e;

    public /* synthetic */ b(CompositeMediaSource compositeMediaSource, int i4) {
        this.f6576d = i4;
        this.f6577e = compositeMediaSource;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ConcatenatingMediaSource.b(androidx.media3.exoplayer.source.ConcatenatingMediaSource, android.os.Message):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ConcatenatingMediaSource2.b(androidx.media3.exoplayer.source.ConcatenatingMediaSource2, android.os.Message):boolean */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6576d) {
            case 0:
                return ((ConcatenatingMediaSource) this.f6577e).handleMessage(message);
            default:
                return ((ConcatenatingMediaSource2) this.f6577e).handleMessage(message);
        }
    }
}
