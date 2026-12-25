package androidx.media3.exoplayer.mediacodec;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements MediaCodecSelector {
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
    public final List getDecoderInfos(String str, boolean z3, boolean z4) {
        return MediaCodecUtil.getDecoderInfos(str, z3, z4);
    }
}
