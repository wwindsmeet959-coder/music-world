package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class VorbisBitArray {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public VorbisBitArray(byte[] bArr) {
        this.data = bArr;
        this.byteLimit = bArr.length;
    }

    private void assertValidOffset() {
        int i4;
        int i5 = this.byteOffset;
        Assertions.checkState(i5 >= 0 && (i5 < (i4 = this.byteLimit) || (i5 == i4 && this.bitOffset == 0)));
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public boolean readBit() {
        boolean z3 = (((this.data[this.byteOffset] & 255) >> this.bitOffset) & 1) == 1;
        skipBits(1);
        return z3;
    }

    public int readBits(int i4) {
        int i5 = this.byteOffset;
        int iMin = Math.min(i4, 8 - this.bitOffset);
        int i6 = i5 + 1;
        int i7 = ((this.data[i5] & 255) >> this.bitOffset) & (255 >> (8 - iMin));
        while (iMin < i4) {
            i7 |= (this.data[i6] & 255) << iMin;
            iMin += 8;
            i6++;
        }
        int i8 = i7 & ((-1) >>> (32 - i4));
        skipBits(i4);
        return i8;
    }

    public void reset() {
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    public void setPosition(int i4) {
        int i5 = i4 / 8;
        this.byteOffset = i5;
        this.bitOffset = i4 - (i5 * 8);
        assertValidOffset();
    }

    public void skipBits(int i4) {
        int i5 = i4 / 8;
        int i6 = this.byteOffset + i5;
        this.byteOffset = i6;
        int i7 = (i4 - (i5 * 8)) + this.bitOffset;
        this.bitOffset = i7;
        if (i7 > 7) {
            this.byteOffset = i6 + 1;
            this.bitOffset = i7 - 8;
        }
        assertValidOffset();
    }
}
