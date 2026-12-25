package androidx.media3.common.util;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class GlRect {
    public int bottom;
    public int left;
    public int right;
    public int top;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GlRect(int i4, int i5) {
        this(0, 0, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GlRect(int i4, int i5, int i6, int i7) {
        Assertions.checkArgument(i4 <= i6 && i5 <= i7);
        this.left = i4;
        this.bottom = i5;
        this.right = i6;
        this.top = i7;
    }
}
