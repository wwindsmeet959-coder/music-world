package androidx.media3.extractor.text.ttml;

/* JADX INFO: loaded from: classes.dex */
final class TtmlRegion {
    public final float height;
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final int verticalType;
    public final float width;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TtmlRegion(String str) {
        this(str, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TtmlRegion(String str, float f4, float f5, int i4, int i5, float f6, float f7, int i6, float f8, int i7) {
        this.id = str;
        this.position = f4;
        this.line = f5;
        this.lineType = i4;
        this.lineAnchor = i5;
        this.width = f6;
        this.height = f7;
        this.textSizeType = i6;
        this.textSize = f8;
        this.verticalType = i7;
    }
}
