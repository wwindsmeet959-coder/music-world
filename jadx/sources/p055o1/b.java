package p055o1;

import B.j;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DataInputStream f9529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteOrder f9531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f9532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9533h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f9533h = bArr.length;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f9529d.available();
    }

    public final void b(int i4) throws IOException {
        int i5 = 0;
        while (i5 < i4) {
            DataInputStream dataInputStream = this.f9529d;
            int i6 = i4 - i5;
            int iSkip = (int) dataInputStream.skip(i6);
            if (iSkip <= 0) {
                if (this.f9532g == null) {
                    this.f9532g = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f9532g, 0, Math.min(8192, i6));
                if (iSkip == -1) {
                    throw new EOFException(j.j("Reached EOF while skipping ", " bytes.", i4));
                }
            }
            i5 += iSkip;
        }
        this.f9530e += i5;
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public final int read() {
        this.f9530e++;
        return this.f9529d.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f9530e++;
        return this.f9529d.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f9530e++;
        int i4 = this.f9529d.read();
        if (i4 >= 0) {
            return (byte) i4;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f9530e += 2;
        return this.f9529d.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i4, int i5) throws IOException {
        this.f9530e += i5;
        this.f9529d.readFully(bArr, i4, i5);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f9530e += 4;
        DataInputStream dataInputStream = this.f9529d;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9531f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i7 << 24) + (i6 << 16) + (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 24) + (i5 << 16) + (i6 << 8) + i7;
        }
        throw new IOException("Invalid byte order: " + this.f9531f);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.f9530e += 8;
        DataInputStream dataInputStream = this.f9529d;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        int i9 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        if ((i4 | i5 | i6 | i7 | i8 | i9 | i10 | i11) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9531f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (((long) i11) << 56) + (((long) i10) << 48) + (((long) i9) << 40) + (((long) i8) << 32) + (((long) i7) << 24) + (((long) i6) << 16) + (((long) i5) << 8) + ((long) i4);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (((long) i4) << 56) + (((long) i5) << 48) + (((long) i6) << 40) + (((long) i7) << 32) + (((long) i8) << 24) + (((long) i9) << 16) + (((long) i10) << 8) + ((long) i11);
        }
        throw new IOException("Invalid byte order: " + this.f9531f);
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f9530e += 2;
        DataInputStream dataInputStream = this.f9529d;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9531f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i5 << 8) + i4);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i4 << 8) + i5);
        }
        throw new IOException("Invalid byte order: " + this.f9531f);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f9530e += 2;
        return this.f9529d.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f9530e++;
        return this.f9529d.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f9530e += 2;
        DataInputStream dataInputStream = this.f9529d;
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f9531f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i5 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 8) + i5;
        }
        throw new IOException("Invalid byte order: " + this.f9531f);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i4) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f9529d.read(bArr, i4, i5);
        this.f9530e += i6;
        return i6;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f9530e += bArr.length;
        this.f9529d.readFully(bArr);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f9529d = dataInputStream;
        dataInputStream.mark(0);
        this.f9530e = 0;
        this.f9531f = byteOrder;
        this.f9533h = inputStream instanceof b ? ((b) inputStream).f9533h : -1;
    }
}
