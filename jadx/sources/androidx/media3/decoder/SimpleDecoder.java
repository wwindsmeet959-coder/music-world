package androidx.media3.decoder;

import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {
    private int availableInputBufferCount;
    private final I[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final O[] availableOutputBuffers;
    private final Thread decodeThread;
    private I dequeuedInputBuffer;
    private E exception;
    private boolean flushed;
    private final Object lock = new Object();
    private long outputStartTimeUs = C.TIME_UNSET;
    private final ArrayDeque<I> queuedInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<O> queuedOutputBuffers = new ArrayDeque<>();
    private boolean released;
    private int skippedOutputBufferCount;

    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.availableInputBuffers = iArr;
        this.availableInputBufferCount = iArr.length;
        for (int i4 = 0; i4 < this.availableInputBufferCount; i4++) {
            ((I[]) this.availableInputBuffers)[i4] = createInputBuffer();
        }
        this.availableOutputBuffers = oArr;
        this.availableOutputBufferCount = oArr.length;
        for (int i5 = 0; i5 < this.availableOutputBufferCount; i5++) {
            ((O[]) this.availableOutputBuffers)[i5] = createOutputBuffer();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: androidx.media3.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.run();
            }
        };
        this.decodeThread = thread;
        thread.start();
    }

    private boolean canDecodeBuffer() {
        return !this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean decode() {
        E e4;
        synchronized (this.lock) {
            while (!this.released && !canDecodeBuffer()) {
                try {
                    this.lock.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.released) {
                return false;
            }
            I iRemoveFirst = this.queuedInputBuffers.removeFirst();
            O[] oArr = this.availableOutputBuffers;
            int i4 = this.availableOutputBufferCount - 1;
            this.availableOutputBufferCount = i4;
            O o4 = oArr[i4];
            boolean z3 = this.flushed;
            this.flushed = false;
            if (iRemoveFirst.isEndOfStream()) {
                o4.addFlag(4);
            } else {
                o4.timeUs = iRemoveFirst.timeUs;
                if (iRemoveFirst.isFirstSample()) {
                    o4.addFlag(C.BUFFER_FLAG_FIRST_SAMPLE);
                }
                if (!isAtLeastOutputStartTimeUs(iRemoveFirst.timeUs)) {
                    o4.shouldBeSkipped = true;
                }
                try {
                    e4 = (E) decode(iRemoveFirst, o4, z3);
                } catch (OutOfMemoryError e5) {
                    e4 = (E) createUnexpectedDecodeException(e5);
                } catch (RuntimeException e6) {
                    e4 = (E) createUnexpectedDecodeException(e6);
                }
                if (e4 != null) {
                    synchronized (this.lock) {
                        this.exception = e4;
                    }
                    return false;
                }
            }
            synchronized (this.lock) {
                try {
                    if (this.flushed) {
                        o4.release();
                    } else if (o4.shouldBeSkipped) {
                        this.skippedOutputBufferCount++;
                        o4.release();
                    } else {
                        o4.skippedOutputBufferCount = this.skippedOutputBufferCount;
                        this.skippedOutputBufferCount = 0;
                        this.queuedOutputBuffers.addLast(o4);
                    }
                    releaseInputBufferInternal(iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void maybeNotifyDecodeLoop() {
        if (canDecodeBuffer()) {
            this.lock.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends androidx.media3.decoder.DecoderException */
    private void maybeThrowException() throws E {
        E e4 = this.exception;
        if (e4 != null) {
            throw e4;
        }
    }

    private void releaseInputBufferInternal(I i4) {
        i4.clear();
        I[] iArr = this.availableInputBuffers;
        int i5 = this.availableInputBufferCount;
        this.availableInputBufferCount = i5 + 1;
        iArr[i5] = i4;
    }

    private void releaseOutputBufferInternal(O o4) {
        o4.clear();
        O[] oArr = this.availableOutputBuffers;
        int i4 = this.availableOutputBufferCount;
        this.availableOutputBufferCount = i4 + 1;
        oArr[i4] = o4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        do {
            try {
            } catch (InterruptedException e4) {
                throw new IllegalStateException(e4);
            }
        } while (decode());
    }

    public abstract I createInputBuffer();

    public abstract O createOutputBuffer();

    public abstract E createUnexpectedDecodeException(Throwable th);

    public abstract E decode(I i4, O o4, boolean z3);

    @Override // androidx.media3.decoder.Decoder
    public final void flush() {
        synchronized (this.lock) {
            try {
                this.flushed = true;
                this.skippedOutputBufferCount = 0;
                I i4 = this.dequeuedInputBuffer;
                if (i4 != null) {
                    releaseInputBufferInternal(i4);
                    this.dequeuedInputBuffer = null;
                }
                while (!this.queuedInputBuffers.isEmpty()) {
                    releaseInputBufferInternal(this.queuedInputBuffers.removeFirst());
                }
                while (!this.queuedOutputBuffers.isEmpty()) {
                    this.queuedOutputBuffers.removeFirst().release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isAtLeastOutputStartTimeUs(long j4) {
        boolean z3;
        synchronized (this.lock) {
            long j5 = this.outputStartTimeUs;
            z3 = j5 == C.TIME_UNSET || j4 >= j5;
        }
        return z3;
    }

    @Override // androidx.media3.decoder.Decoder
    public void release() {
        synchronized (this.lock) {
            this.released = true;
            this.lock.notify();
        }
        try {
            this.decodeThread.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public void releaseOutputBuffer(O o4) {
        synchronized (this.lock) {
            releaseOutputBufferInternal(o4);
            maybeNotifyDecodeLoop();
        }
    }

    public final void setInitialInputBufferSize(int i4) {
        Assertions.checkState(this.availableInputBufferCount == this.availableInputBuffers.length);
        for (I i5 : this.availableInputBuffers) {
            i5.ensureSpaceForWrite(i4);
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final void setOutputStartTimeUs(long j4) {
        synchronized (this.lock) {
            try {
                Assertions.checkState(this.availableInputBufferCount == this.availableInputBuffers.length || this.flushed);
                this.outputStartTimeUs = j4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: dequeueInputBuffer()Ljava/lang/Object; */
    @Override // androidx.media3.decoder.Decoder
    public final I dequeueInputBuffer() {
        I i4;
        synchronized (this.lock) {
            maybeThrowException();
            Assertions.checkState(this.dequeuedInputBuffer == null);
            int i5 = this.availableInputBufferCount;
            if (i5 == 0) {
                i4 = null;
            } else {
                I[] iArr = this.availableInputBuffers;
                int i6 = i5 - 1;
                this.availableInputBufferCount = i6;
                i4 = iArr[i6];
            }
            this.dequeuedInputBuffer = i4;
        }
        return i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: dequeueOutputBuffer()Ljava/lang/Object; */
    @Override // androidx.media3.decoder.Decoder
    public final O dequeueOutputBuffer() {
        synchronized (this.lock) {
            try {
                maybeThrowException();
                if (this.queuedOutputBuffers.isEmpty()) {
                    return null;
                }
                return this.queuedOutputBuffers.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: queueInputBuffer(Ljava/lang/Object;)V */
    @Override // androidx.media3.decoder.Decoder
    public final void queueInputBuffer(I i4) {
        synchronized (this.lock) {
            maybeThrowException();
            Assertions.checkArgument(i4 == this.dequeuedInputBuffer);
            this.queuedInputBuffers.addLast(i4);
            maybeNotifyDecodeLoop();
            this.dequeuedInputBuffer = null;
        }
    }
}
