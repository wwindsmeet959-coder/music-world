package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter.OnFrameRenderedListener f6535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter f6536c;

    public /* synthetic */ a(MediaCodecAdapter mediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, int i4) {
        this.f6534a = i4;
        this.f6536c = mediaCodecAdapter;
        this.f6535b = onFrameRenderedListener;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter.a(androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter, androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$OnFrameRenderedListener, android.media.MediaCodec, long, long):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter.a(androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter, androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$OnFrameRenderedListener, android.media.MediaCodec, long, long):void */
    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j4, long j5) {
        switch (this.f6534a) {
            case 0:
                ((AsynchronousMediaCodecAdapter) this.f6536c).lambda$setOnFrameRenderedListener$0(this.f6535b, mediaCodec, j4, j5);
                break;
            default:
                ((SynchronousMediaCodecAdapter) this.f6536c).lambda$setOnFrameRenderedListener$0(this.f6535b, mediaCodec, j4, j5);
                break;
        }
    }
}
