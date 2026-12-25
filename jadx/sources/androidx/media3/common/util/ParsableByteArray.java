package androidx.media3.common.util;

import B.j;
import Z1.AbstractC0353i0;
import com.google.errorprone.annotations.CheckReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
@UnstableApi
public final class ParsableByteArray {
    private static final char[] CR_AND_LF = {'\r', '\n'};
    private static final char[] LF = {'\n'};
    private static final AbstractC0353i0 SUPPORTED_CHARSETS_FOR_READLINE = AbstractC0353i0.n(new Object[]{StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE}, 5);
    private byte[] data;
    private int limit;
    private int position;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ParsableByteArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    private int findNextLineTerminator(Charset charset) {
        int i4;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i4 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i4 = 2;
        }
        int i5 = this.position;
        while (true) {
            int i6 = this.limit;
            if (i5 >= i6 - (i4 - 1)) {
                return i6;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && Util.isLinebreak(this.data[i5])) {
                return i5;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.data;
                if (bArr[i5] == 0 && Util.isLinebreak(bArr[i5 + 1])) {
                    return i5;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.data;
                if (bArr2[i5 + 1] == 0 && Util.isLinebreak(bArr2[i5])) {
                    return i5;
                }
            }
            i5 += i4;
        }
    }

    private int peekCharacterAndSize(Charset charset) {
        byte b4;
        int i4;
        byte b5;
        byte b6;
        if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && bytesLeft() >= 1) {
            long j4 = this.data[this.position] & 255;
            char c4 = (char) j4;
            android.support.v4.media.session.b.w(((long) c4) == j4, "Out of range: %s", j4);
            b4 = (byte) c4;
            i4 = 1;
        } else {
            i4 = 2;
            if ((charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) && bytesLeft() >= 2) {
                byte[] bArr = this.data;
                int i5 = this.position;
                b5 = bArr[i5];
                b6 = bArr[i5 + 1];
            } else {
                if (!charset.equals(StandardCharsets.UTF_16LE) || bytesLeft() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.data;
                int i6 = this.position;
                b5 = bArr2[i6 + 1];
                b6 = bArr2[i6];
            }
            b4 = (byte) ((char) ((b6 & 255) | (b5 << 8)));
        }
        long j5 = b4;
        char c5 = (char) j5;
        android.support.v4.media.session.b.w(((long) c5) == j5, "Out of range: %s", j5);
        return (c5 << 16) + i4;
    }

    private char readCharacterIfInList(Charset charset, char[] cArr) {
        int iPeekCharacterAndSize = peekCharacterAndSize(charset);
        if (iPeekCharacterAndSize != 0) {
            char c4 = (char) (iPeekCharacterAndSize >> 16);
            for (char c5 : cArr) {
                if (c5 == c4) {
                    this.position += iPeekCharacterAndSize & 65535;
                    return c4;
                }
            }
        }
        return (char) 0;
    }

    private void skipLineTerminator(Charset charset) {
        if (readCharacterIfInList(charset, CR_AND_LF) == '\r') {
            readCharacterIfInList(charset, LF);
        }
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        return this.data.length;
    }

    public void ensureCapacity(int i4) {
        if (i4 > capacity()) {
            this.data = Arrays.copyOf(this.data, i4);
        }
    }

    public byte[] getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public char peekChar() {
        byte[] bArr = this.data;
        int i4 = this.position;
        return (char) ((bArr[i4 + 1] & 255) | ((bArr[i4] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void readBytes(ParsableBitArray parsableBitArray, int i4) {
        readBytes(parsableBitArray.data, 0, i4);
        parsableBitArray.setPosition(0);
    }

    public String readDelimiterTerminatedString(char c4) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i4 = this.position;
        while (i4 < this.limit && this.data[i4] != c4) {
            i4++;
        }
        byte[] bArr = this.data;
        int i5 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i5, i4 - i5);
        this.position = i4;
        if (i4 < this.limit) {
            this.position = i4 + 1;
        }
        return strFromUtf8Bytes;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = (bArr[i4] & 255) << 24;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 16) | i6;
        int i9 = i4 + 3;
        this.position = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 8);
        this.position = i4 + 4;
        return (bArr[i9] & 255) | i10;
    }

    public int readInt24() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = ((bArr[i4] & 255) << 24) >> 8;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.position = i4 + 3;
        return (bArr[i7] & 255) | i8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String readLine() {
        return readLine(StandardCharsets.UTF_8);
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = bArr[i4] & 255;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        int i9 = i4 + 3;
        this.position = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 16);
        this.position = i4 + 4;
        return ((bArr[i9] & 255) << 24) | i10;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = bArr[i4] & 255;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.position = i4 + 3;
        return ((bArr[i7] & 255) << 16) | i8;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        long j4 = ((long) bArr[i4]) & 255;
        int i6 = i4 + 2;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        int i7 = i4 + 3;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i4 + 4;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 24);
        int i9 = i4 + 5;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 32);
        int i10 = i4 + 6;
        this.position = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 40);
        int i11 = i4 + 7;
        this.position = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 48);
        this.position = i4 + 8;
        return ((((long) bArr[i11]) & 255) << 56) | j10;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = bArr[i4] & 255;
        this.position = i4 + 2;
        return (short) (((bArr[i5] & 255) << 8) | i6);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        long j4 = ((long) bArr[i4]) & 255;
        int i6 = i4 + 2;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        int i7 = i4 + 3;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        this.position = i4 + 4;
        return ((((long) bArr[i7]) & 255) << 24) | j6;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = bArr[i4] & 255;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.position = i4 + 3;
        return ((bArr[i7] & 255) << 16) | i8;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException(j.g(littleEndianInt, "Top bit not zero: "));
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = bArr[i4] & 255;
        this.position = i4 + 2;
        return ((bArr[i5] & 255) << 8) | i6;
    }

    public long readLong() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        long j4 = (((long) bArr[i4]) & 255) << 56;
        int i6 = i4 + 2;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 48);
        int i7 = i4 + 3;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 40);
        int i8 = i4 + 4;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 32);
        int i9 = i4 + 5;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 24);
        int i10 = i4 + 6;
        this.position = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 16);
        int i11 = i4 + 7;
        this.position = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 8);
        this.position = i4 + 8;
        return (((long) bArr[i11]) & 255) | j10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String readNullTerminatedString(int i4) {
        if (i4 == 0) {
            return "";
        }
        int i5 = this.position;
        int i6 = (i5 + i4) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i5, (i6 >= this.limit || this.data[i6] != 0) ? i4 : i4 - 1);
        this.position += i4;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.position = i4 + 2;
        return (short) ((bArr[i5] & 255) | i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String readString(int i4) {
        return readString(i4, StandardCharsets.UTF_8);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.data;
        int i4 = this.position;
        this.position = i4 + 1;
        return bArr[i4] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.position = i4 + 2;
        int i7 = (bArr[i5] & 255) | i6;
        this.position = i4 + 4;
        return i7;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        long j4 = (((long) bArr[i4]) & 255) << 24;
        int i6 = i4 + 2;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        int i7 = i4 + 3;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 8);
        this.position = i4 + 4;
        return (((long) bArr[i7]) & 255) | j6;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = (bArr[i4] & 255) << 16;
        int i7 = i4 + 2;
        this.position = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.position = i4 + 3;
        return (bArr[i7] & 255) | i8;
    }

    public int readUnsignedIntToInt() {
        int i4 = readInt();
        if (i4 >= 0) {
            return i4;
        }
        throw new IllegalStateException(j.g(i4, "Top bit not zero: "));
    }

    public int readUnsignedLeb128ToInt() {
        return E1.b.x(readUnsignedLeb128ToLong());
    }

    public long readUnsignedLeb128ToLong() {
        long j4 = 0;
        for (int i4 = 0; i4 < 9; i4++) {
            if (this.position == this.limit) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long unsignedByte = readUnsignedByte();
            j4 |= (127 & unsignedByte) << (i4 * 7);
            if ((unsignedByte & 128) == 0) {
                break;
            }
        }
        return j4;
    }

    public long readUnsignedLongToLong() {
        long j4 = readLong();
        if (j4 >= 0) {
            return j4;
        }
        throw new IllegalStateException(p046m0.a.e("Top bit not zero: ", j4));
    }

    public int readUnsignedShort() {
        byte[] bArr = this.data;
        int i4 = this.position;
        int i5 = i4 + 1;
        this.position = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.position = i4 + 2;
        return (bArr[i5] & 255) | i6;
    }

    public long readUtf8EncodedLong() {
        int i4;
        int i5;
        long j4 = this.data[this.position];
        int i6 = 7;
        while (true) {
            if (i6 >= 0) {
                int i7 = 1 << i6;
                if ((((long) i7) & j4) == 0) {
                    if (i6 < 6) {
                        j4 &= (long) (i7 - 1);
                        i5 = 7 - i6;
                        break;
                    }
                    if (i6 == 7) {
                        i5 = 1;
                        break;
                    }
                } else {
                    i6--;
                }
            }
            i5 = 0;
            break;
        }
        if (i5 == 0) {
            throw new NumberFormatException(p046m0.a.e("Invalid UTF-8 sequence first byte: ", j4));
        }
        for (i4 = 1; i4 < i5; i4++) {
            byte b4 = this.data[this.position + i4];
            if ((b4 & 192) != 128) {
                throw new NumberFormatException(p046m0.a.e("Invalid UTF-8 sequence continuation byte: ", j4));
            }
            j4 = (j4 << 6) | ((long) (b4 & 63));
        }
        this.position += i5;
        return j4;
    }

    public Charset readUtfCharsetFromBom() {
        if (bytesLeft() >= 3) {
            byte[] bArr = this.data;
            int i4 = this.position;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.position = i4 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (bytesLeft() < 2) {
            return null;
        }
        byte[] bArr2 = this.data;
        int i5 = this.position;
        byte b4 = bArr2[i5];
        if (b4 == -2 && bArr2[i5 + 1] == -1) {
            this.position = i5 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b4 != -1 || bArr2[i5 + 1] != -2) {
            return null;
        }
        this.position = i5 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void reset(int i4) {
        reset(capacity() < i4 ? new byte[i4] : this.data, i4);
    }

    public void setLimit(int i4) {
        Assertions.checkArgument(i4 >= 0 && i4 <= this.data.length);
        this.limit = i4;
    }

    public void setPosition(int i4) {
        Assertions.checkArgument(i4 >= 0 && i4 <= this.limit);
        this.position = i4;
    }

    public void skipBytes(int i4) {
        setPosition(this.position + i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public char peekChar(Charset charset) {
        Assertions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: " + charset);
        return (char) (peekCharacterAndSize(charset) >> 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String readLine(Charset charset) {
        Assertions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: " + charset);
        if (bytesLeft() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            readUtfCharsetFromBom();
        }
        String string = readString(findNextLineTerminator(charset) - this.position, charset);
        if (this.position == this.limit) {
            return string;
        }
        skipLineTerminator(charset);
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String readString(int i4, Charset charset) {
        String str = new String(this.data, this.position, i4, charset);
        this.position += i4;
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public ParsableByteArray(int i4) {
        this.data = new byte[i4];
        this.limit = i4;
    }

    public void readBytes(byte[] bArr, int i4, int i5) {
        System.arraycopy(this.data, this.position, bArr, i4, i5);
        this.position += i5;
    }

    public void reset(byte[] bArr, int i4) {
        this.data = bArr;
        this.limit = i4;
        this.position = 0;
    }

    public void readBytes(ByteBuffer byteBuffer, int i4) {
        byteBuffer.put(this.data, this.position, i4);
        this.position += i4;
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public ParsableByteArray(byte[] bArr, int i4) {
        this.data = bArr;
        this.limit = i4;
    }
}
