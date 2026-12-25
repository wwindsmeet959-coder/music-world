package androidx.media3.extractor.text.webvtt;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6676d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.extractor.text.webvtt.WebvttCueParser.Element.<clinit>():void, androidx.media3.extractor.text.webvtt.WebvttSubtitle.getCues(long):java.util.List<androidx.media3.common.text.Cue>] */
    public /* synthetic */ a(int i4) {
        this.f6676d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.text.webvtt.WebvttCueParser.Element.a(androidx.media3.extractor.text.webvtt.WebvttCueParser$Element, androidx.media3.extractor.text.webvtt.WebvttCueParser$Element):int */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.text.webvtt.WebvttSubtitle.a(androidx.media3.extractor.text.webvtt.WebvttCueInfo, androidx.media3.extractor.text.webvtt.WebvttCueInfo):int */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6676d) {
            case 0:
                return WebvttCueParser.Element.lambda$static$0((WebvttCueParser.Element) obj, (WebvttCueParser.Element) obj2);
            default:
                return WebvttSubtitle.lambda$getCues$0((WebvttCueInfo) obj, (WebvttCueInfo) obj2);
        }
    }
}
