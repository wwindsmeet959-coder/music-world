package androidx.media3.common.util;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Size {
    public static final Size UNKNOWN = new Size(-1, -1);
    public static final Size ZERO = new Size(0, 0);
    private final int height;
    private final int width;

    public Size(int i4, int i5) {
        Assertions.checkArgument((i4 == -1 || i4 >= 0) && (i5 == -1 || i5 >= 0));
        this.width = i4;
        this.height = i5;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i4 = this.height;
        int i5 = this.width;
        return i4 ^ ((i5 >>> 16) | (i5 << 16));
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
