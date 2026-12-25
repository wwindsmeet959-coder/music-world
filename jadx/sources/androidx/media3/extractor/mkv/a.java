package androidx.media3.extractor.mkv;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SubtitleParser.Factory f6670b;

    public /* synthetic */ a(SubtitleParser.Factory factory, int i4) {
        this.f6669a = i4;
        this.f6670b = factory;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f6669a) {
            case 0:
                return MatroskaExtractor.lambda$newFactory$0(this.f6670b);
            case 1:
                return FragmentedMp4Extractor.lambda$newFactory$0(this.f6670b);
            case 2:
                return Mp4Extractor.lambda$newFactory$0(this.f6670b);
            default:
                return TsExtractor.lambda$newFactory$0(this.f6670b);
        }
    }
}
