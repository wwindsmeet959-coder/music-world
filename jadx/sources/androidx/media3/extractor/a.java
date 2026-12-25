package androidx.media3.extractor;

import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.wav.WavExtractor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6667a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.extractor.ExtractorsFactory.<clinit>():void, androidx.media3.extractor.amr.AmrExtractor.<clinit>():void, androidx.media3.extractor.flac.FlacExtractor.<clinit>():void, androidx.media3.extractor.flv.FlvExtractor.<clinit>():void, androidx.media3.extractor.mkv.MatroskaExtractor.<clinit>():void, androidx.media3.extractor.mp3.Mp3Extractor.<clinit>():void, androidx.media3.extractor.mp4.FragmentedMp4Extractor.<clinit>():void, androidx.media3.extractor.mp4.Mp4Extractor.<clinit>():void, androidx.media3.extractor.ogg.OggExtractor.<clinit>():void, androidx.media3.extractor.ts.Ac3Extractor.<clinit>():void, androidx.media3.extractor.ts.Ac4Extractor.<clinit>():void, androidx.media3.extractor.ts.AdtsExtractor.<clinit>():void, androidx.media3.extractor.ts.PsExtractor.<clinit>():void, androidx.media3.extractor.ts.TsExtractor.<clinit>():void, androidx.media3.extractor.wav.WavExtractor.<clinit>():void] */
    public /* synthetic */ a(int i4) {
        this.f6667a = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ExtractorsFactory.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.amr.AmrExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.flac.FlacExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.flv.FlvExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.mkv.MatroskaExtractor.b():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.mp3.Mp3Extractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.mp4.FragmentedMp4Extractor.c():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.mp4.Mp4Extractor.c():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ogg.OggExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.Ac3Extractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.Ac4Extractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.AdtsExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.PsExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.TsExtractor.a():androidx.media3.extractor.Extractor[] */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.wav.WavExtractor.a():androidx.media3.extractor.Extractor[] */
    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f6667a) {
            case 0:
                return ExtractorsFactory.lambda$static$0();
            case 1:
                return AmrExtractor.lambda$static$0();
            case 2:
                return FlacExtractor.lambda$static$0();
            case 3:
                return FlvExtractor.lambda$static$0();
            case 4:
                return MatroskaExtractor.lambda$static$1();
            case 5:
                return Mp3Extractor.lambda$static$0();
            case 6:
                return FragmentedMp4Extractor.lambda$static$1();
            case 7:
                return Mp4Extractor.lambda$static$1();
            case 8:
                return OggExtractor.lambda$static$0();
            case 9:
                return Ac3Extractor.lambda$static$0();
            case 10:
                return Ac4Extractor.lambda$static$0();
            case 11:
                return AdtsExtractor.lambda$static$0();
            case 12:
                return PsExtractor.lambda$static$0();
            case 13:
                return TsExtractor.lambda$static$1();
            default:
                return WavExtractor.lambda$static$0();
        }
    }
}
