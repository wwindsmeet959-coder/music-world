package androidx.media3.extractor.metadata.id3;

import Y1.d;
import androidx.media3.common.text.Cue;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.mp4.Track;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.CuesWithTimingSubtitle;
import p012d0.i;
import p053o.InterfaceC0662x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Id3Decoder.FramePredicate, d, i, InterfaceC0662x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6668d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.extractor.metadata.id3.Id3Decoder.<clinit>():void, androidx.media3.extractor.mp3.Mp3Extractor.<clinit>():void, androidx.media3.extractor.mp4.Mp4Extractor.processMoovAtom(androidx.media3.container.Mp4Box$ContainerBox):void, androidx.media3.extractor.text.CuesWithTimingSubtitle.<clinit>():void, d0.d.<clinit>():void, d0.q.<clinit>():void] */
    public /* synthetic */ a(int i4) {
        this.f6668d = i4;
    }

    @Override // p053o.InterfaceC0662x
    public float a(float f4) {
        return f4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.text.CuesWithTimingSubtitle.a(androidx.media3.extractor.text.CuesWithTiming):java.lang.Comparable */
    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f6668d) {
            case 2:
                return Mp4Extractor.lambda$processMoovAtom$2((Track) obj);
            case 3:
                return ((Cue) obj).toSerializableBundle();
            default:
                return CuesWithTimingSubtitle.lambda$static$0((CuesWithTiming) obj);
        }
    }

    @Override // p012d0.i
    public double b(double d4) {
        double d5;
        switch (this.f6668d) {
            case 5:
                double dPow = d4 < 0.0d ? -d4 : d4;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d5 = 0.9478672985781991d;
                } else {
                    d5 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d5, d4);
            case 6:
                double d6 = d4 < 0.0d ? -d4 : d4;
                return Math.copySign(d6 >= 0.04045d ? Math.pow((0.9478672985781991d * d6) + 0.05213270142180095d, 2.4d) : d6 * 0.07739938080495357d, d4);
            default:
                return d4;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.metadata.id3.Id3Decoder.a(int, int, int, int, int):boolean */
    @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i4, int i5, int i6, int i7, int i8) {
        switch (this.f6668d) {
            case 0:
                return Id3Decoder.lambda$static$0(i4, i5, i6, i7, i8);
            default:
                return Mp3Extractor.lambda$static$1(i4, i5, i6, i7, i8);
        }
    }
}
