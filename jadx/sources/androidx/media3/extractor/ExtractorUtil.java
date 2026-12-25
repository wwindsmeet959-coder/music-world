package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import java.io.EOFException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class ExtractorUtil {
    private ExtractorUtil() {
    }

    @Pure
    public static void checkContainerInput(boolean z3, String str) throws ParserException {
        if (!z3) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static boolean peekFullyQuietly(ExtractorInput extractorInput, byte[] bArr, int i4, int i5, boolean z3) throws EOFException {
        try {
            return extractorInput.peekFully(bArr, i4, i5, z3);
        } catch (EOFException e4) {
            if (z3) {
                return false;
            }
            throw e4;
        }
    }

    public static int peekToLength(ExtractorInput extractorInput, byte[] bArr, int i4, int i5) {
        int i6 = 0;
        while (i6 < i5) {
            int iPeek = extractorInput.peek(bArr, i4 + i6, i5 - i6);
            if (iPeek == -1) {
                break;
            }
            i6 += iPeek;
        }
        return i6;
    }

    public static boolean readFullyQuietly(ExtractorInput extractorInput, byte[] bArr, int i4, int i5) {
        try {
            extractorInput.readFully(bArr, i4, i5);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean skipFullyQuietly(ExtractorInput extractorInput, int i4) {
        try {
            extractorInput.skipFully(i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
