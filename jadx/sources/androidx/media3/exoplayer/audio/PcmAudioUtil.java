package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class PcmAudioUtil {
    private PcmAudioUtil() {
    }

    public static ByteBuffer rampUpVolume(ByteBuffer byteBuffer, int i4, int i5, int i6, int i7) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && i6 < i7) {
            write32BitIntPcm(byteBufferOrder, (int) ((((long) readAs32BitIntPcm(byteBuffer, i4)) * ((long) i6)) / ((long) i7)), i4);
            if (byteBuffer.position() == iPosition + i5) {
                i6++;
                iPosition = byteBuffer.position();
            }
        }
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    public static int readAs32BitIntPcm(ByteBuffer byteBuffer, int i4) {
        if (i4 == 2) {
            return ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
        }
        if (i4 == 3) {
            return (byteBuffer.get() & 255) << 24;
        }
        if (i4 == 4) {
            float fConstrainValue = Util.constrainValue(byteBuffer.getFloat(), -1.0f, 1.0f);
            return fConstrainValue < 0.0f ? (int) ((-fConstrainValue) * (-2.1474836E9f)) : (int) (fConstrainValue * 2.1474836E9f);
        }
        if (i4 == 21) {
            return ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
        }
        if (i4 == 22) {
            return ((byteBuffer.get() & 255) << 24) | (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
        }
        if (i4 == 268435456) {
            return ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 24);
        }
        if (i4 == 1342177280) {
            return ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
        }
        if (i4 == 1610612736) {
            return (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
        }
        throw new IllegalStateException();
    }

    public static void write32BitIntPcm(ByteBuffer byteBuffer, int i4, int i5) {
        if (i5 == 2) {
            byteBuffer.put((byte) (i4 >> 16));
            byteBuffer.put((byte) (i4 >> 24));
            return;
        }
        if (i5 == 3) {
            byteBuffer.put((byte) (i4 >> 24));
            return;
        }
        if (i5 == 4) {
            if (i4 < 0) {
                byteBuffer.putFloat((-i4) / (-2.1474836E9f));
                return;
            } else {
                byteBuffer.putFloat(i4 / 2.1474836E9f);
                return;
            }
        }
        if (i5 == 21) {
            byteBuffer.put((byte) (i4 >> 8));
            byteBuffer.put((byte) (i4 >> 16));
            byteBuffer.put((byte) (i4 >> 24));
            return;
        }
        if (i5 == 22) {
            byteBuffer.put((byte) i4);
            byteBuffer.put((byte) (i4 >> 8));
            byteBuffer.put((byte) (i4 >> 16));
            byteBuffer.put((byte) (i4 >> 24));
            return;
        }
        if (i5 == 268435456) {
            byteBuffer.put((byte) (i4 >> 24));
            byteBuffer.put((byte) (i4 >> 16));
            return;
        }
        if (i5 == 1342177280) {
            byteBuffer.put((byte) (i4 >> 24));
            byteBuffer.put((byte) (i4 >> 16));
            byteBuffer.put((byte) (i4 >> 8));
        } else {
            if (i5 != 1610612736) {
                throw new IllegalStateException();
            }
            byteBuffer.put((byte) (i4 >> 24));
            byteBuffer.put((byte) (i4 >> 16));
            byteBuffer.put((byte) (i4 >> 8));
            byteBuffer.put((byte) i4);
        }
    }
}
