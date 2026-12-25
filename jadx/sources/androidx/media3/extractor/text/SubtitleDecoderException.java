package androidx.media3.extractor.text;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class SubtitleDecoderException extends DecoderException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SubtitleDecoderException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SubtitleDecoderException(Throwable th) {
        super(th);
    }

    public SubtitleDecoderException(String str, Throwable th) {
        super(str, th);
    }
}
