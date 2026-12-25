package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AesFlushingCipher {
    private final int blockSize;
    private final Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AesFlushingCipher(int i4, byte[] bArr, String str, long j4) {
        this(i4, bArr, getFNV64Hash(str), j4);
    }

    private static long getFNV64Hash(String str) {
        long j4 = 0;
        if (str == null) {
            return 0L;
        }
        for (int i4 = 0; i4 < str.length(); i4++) {
            long jCharAt = j4 ^ ((long) str.charAt(i4));
            j4 = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j4;
    }

    private byte[] getInitializationVector(long j4, long j5) {
        return ByteBuffer.allocate(16).putLong(j4).putLong(j5).array();
    }

    private int nonFlushingUpdate(byte[] bArr, int i4, int i5, byte[] bArr2, int i6) {
        try {
            return this.cipher.update(bArr, i4, i5, bArr2, i6);
        } catch (ShortBufferException e4) {
            throw new RuntimeException(e4);
        }
    }

    public void update(byte[] bArr, int i4, int i5, byte[] bArr2, int i6) {
        int i7 = i4;
        do {
            int i8 = this.pendingXorBytes;
            if (i8 <= 0) {
                int iNonFlushingUpdate = nonFlushingUpdate(bArr, i7, i5, bArr2, i6);
                if (i5 == iNonFlushingUpdate) {
                    return;
                }
                int i9 = i5 - iNonFlushingUpdate;
                int i10 = 0;
                Assertions.checkState(i9 < this.blockSize);
                int i11 = i6 + iNonFlushingUpdate;
                int i12 = this.blockSize - i9;
                this.pendingXorBytes = i12;
                Assertions.checkState(nonFlushingUpdate(this.zerosBlock, 0, i12, this.flushedBlock, 0) == this.blockSize);
                while (i10 < i9) {
                    bArr2[i11] = this.flushedBlock[i10];
                    i10++;
                    i11++;
                }
                return;
            }
            bArr2[i6] = (byte) (bArr[i7] ^ this.flushedBlock[this.blockSize - i8]);
            i6++;
            i7++;
            this.pendingXorBytes = i8 - 1;
            i5--;
        } while (i5 != 0);
    }

    public void updateInPlace(byte[] bArr, int i4, int i5) {
        update(bArr, i4, i5, bArr, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AesFlushingCipher(int i4, byte[] bArr, long j4, long j5) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.cipher = cipher;
            int blockSize = cipher.getBlockSize();
            this.blockSize = blockSize;
            this.zerosBlock = new byte[blockSize];
            this.flushedBlock = new byte[blockSize];
            long j6 = j5 / ((long) blockSize);
            int i5 = (int) (j5 % ((long) blockSize));
            cipher.init(i4, new SecretKeySpec(bArr, Util.splitAtFirst(cipher.getAlgorithm(), "/")[0]), new IvParameterSpec(getInitializationVector(j4, j6)));
            if (i5 != 0) {
                updateInPlace(new byte[i5], 0, i5);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e4) {
            throw new RuntimeException(e4);
        }
    }
}
