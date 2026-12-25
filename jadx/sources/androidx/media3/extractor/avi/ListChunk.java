package androidx.media3.extractor.avi;

import Z1.AbstractC0374y;
import Z1.S;
import Z1.W;
import Z1.Y;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class ListChunk implements AviChunk {
    public final Y children;
    private final int type;

    private ListChunk(int i4, Y y3) {
        this.type = i4;
        this.children = y3;
    }

    private static AviChunk createBox(int i4, int i5, ParsableByteArray parsableByteArray) {
        switch (i4) {
            case AviExtractor.FOURCC_strf /* 1718776947 */:
                return StreamFormatChunk.parseFrom(i5, parsableByteArray);
            case AviExtractor.FOURCC_avih /* 1751742049 */:
                return AviMainHeaderChunk.parseFrom(parsableByteArray);
            case AviExtractor.FOURCC_strh /* 1752331379 */:
                return AviStreamHeaderChunk.parseFrom(parsableByteArray);
            case AviExtractor.FOURCC_strn /* 1852994675 */:
                return StreamNameChunk.parseFrom(parsableByteArray);
            default:
                return null;
        }
    }

    public static ListChunk parseFrom(int i4, ParsableByteArray parsableByteArray) {
        AbstractC0374y.b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int iLimit = parsableByteArray.limit();
        int i5 = 0;
        int trackType = -2;
        while (parsableByteArray.bytesLeft() > 8) {
            int littleEndianInt = parsableByteArray.readLittleEndianInt();
            int position = parsableByteArray.getPosition() + parsableByteArray.readLittleEndianInt();
            parsableByteArray.setLimit(position);
            AviChunk from = littleEndianInt == 1414744396 ? parseFrom(parsableByteArray.readLittleEndianInt(), parsableByteArray) : createBox(littleEndianInt, trackType, parsableByteArray);
            if (from != null) {
                if (from.getType() == 1752331379) {
                    trackType = ((AviStreamHeaderChunk) from).getTrackType();
                }
                int i6 = i5 + 1;
                int iG = S.g(objArrCopyOf.length, i6);
                if (iG > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iG);
                }
                objArrCopyOf[i5] = from;
                i5 = i6;
            }
            parsableByteArray.setPosition(position);
            parsableByteArray.setLimit(iLimit);
        }
        return new ListChunk(i4, Y.m(objArrCopyOf, i5));
    }

    public <T extends AviChunk> T getChild(Class<T> cls) {
        W wListIterator = this.children.listIterator(0);
        while (wListIterator.hasNext()) {
            T t4 = (T) wListIterator.next();
            if (t4.getClass() == cls) {
                return t4;
            }
        }
        return null;
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return this.type;
    }
}
