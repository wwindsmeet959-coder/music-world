package androidx.media3.container;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class ParsableNalUnitBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    private byte[] data;

    public ParsableNalUnitBitArray(byte[] bArr, int i4, int i5) {
        reset(bArr, i4, i5);
    }

    private void assertValidOffset() {
        int i4;
        int i5 = this.byteOffset;
        Assertions.checkState(i5 >= 0 && (i5 < (i4 = this.byteLimit) || (i5 == i4 && this.bitOffset == 0)));
    }

    private int readExpGolombCodeNum() {
        int i4 = 0;
        while (!readBit()) {
            i4++;
        }
        return ((1 << i4) - 1) + (i4 > 0 ? readBits(i4) : 0);
    }

    private boolean shouldSkipByte(int i4) {
        if (2 <= i4 && i4 < this.byteLimit) {
            byte[] bArr = this.data;
            if (bArr[i4] == 3 && bArr[i4 - 2] == 0 && bArr[i4 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void byteAlign() {
        int i4 = this.bitOffset;
        if (i4 > 0) {
            skipBits(8 - i4);
        }
    }

    public boolean canReadBits(int i4) {
        int i5 = this.byteOffset;
        int i6 = i4 / 8;
        int i7 = i5 + i6;
        int i8 = (this.bitOffset + i4) - (i6 * 8);
        if (i8 > 7) {
            i7++;
            i8 -= 8;
        }
        while (true) {
            i5++;
            if (i5 > i7 || i7 >= this.byteLimit) {
                break;
            }
            if (shouldSkipByte(i5)) {
                i7++;
                i5 += 2;
            }
        }
        int i9 = this.byteLimit;
        if (i7 >= i9) {
            return i7 == i9 && i8 == 0;
        }
        return true;
    }

    public boolean canReadExpGolombCodedNum() {
        int i4 = this.byteOffset;
        int i5 = this.bitOffset;
        int i6 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i6++;
        }
        boolean z3 = this.byteOffset == this.byteLimit;
        this.byteOffset = i4;
        this.bitOffset = i5;
        return !z3 && canReadBits((i6 * 2) + 1);
    }

    public boolean readBit() {
        boolean z3 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z3;
    }

    public int readBits(int i4) {
        int i5;
        this.bitOffset += i4;
        int i6 = 0;
        while (true) {
            i5 = this.bitOffset;
            int i7 = 2;
            if (i5 <= 8) {
                break;
            }
            int i8 = i5 - 8;
            this.bitOffset = i8;
            byte[] bArr = this.data;
            int i9 = this.byteOffset;
            i6 |= (bArr[i9] & 255) << i8;
            if (!shouldSkipByte(i9 + 1)) {
                i7 = 1;
            }
            this.byteOffset = i9 + i7;
        }
        byte[] bArr2 = this.data;
        int i10 = this.byteOffset;
        int i11 = ((-1) >>> (32 - i4)) & (i6 | ((bArr2[i10] & 255) >> (8 - i5)));
        if (i5 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i10 + (shouldSkipByte(i10 + 1) ? 2 : 1);
        }
        assertValidOffset();
        return i11;
    }

    public int readSignedExpGolombCodedInt() {
        int expGolombCodeNum = readExpGolombCodeNum();
        return ((expGolombCodeNum + 1) / 2) * (expGolombCodeNum % 2 == 0 ? -1 : 1);
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public void reset(byte[] bArr, int i4, int i5) {
        this.data = bArr;
        this.byteOffset = i4;
        this.byteLimit = i5;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public void skipBit() {
        int i4 = this.bitOffset + 1;
        this.bitOffset = i4;
        if (i4 == 8) {
            this.bitOffset = 0;
            int i5 = this.byteOffset;
            this.byteOffset = i5 + (shouldSkipByte(i5 + 1) ? 2 : 1);
        }
        assertValidOffset();
    }

    public void skipBits(int i4) {
        int i5 = this.byteOffset;
        int i6 = i4 / 8;
        int i7 = i5 + i6;
        this.byteOffset = i7;
        int i8 = (i4 - (i6 * 8)) + this.bitOffset;
        this.bitOffset = i8;
        if (i8 > 7) {
            this.byteOffset = i7 + 1;
            this.bitOffset = i8 - 8;
        }
        while (true) {
            i5++;
            if (i5 > this.byteOffset) {
                assertValidOffset();
                return;
            } else if (shouldSkipByte(i5)) {
                this.byteOffset++;
                i5 += 2;
            }
        }
    }
}
