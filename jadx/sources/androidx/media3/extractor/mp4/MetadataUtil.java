package androidx.media3.extractor.mp4;

import B.j;
import Z1.Y;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.Id3Util;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;

/* JADX INFO: loaded from: classes.dex */
final class MetadataUtil {
    private static final int PICTURE_TYPE_FRONT_COVER = 3;
    private static final int SHORT_TYPE_ALBUM = 6384738;
    private static final int SHORT_TYPE_ARTIST = 4280916;
    private static final int SHORT_TYPE_COMMENT = 6516084;
    private static final int SHORT_TYPE_COMPOSER_1 = 6516589;
    private static final int SHORT_TYPE_COMPOSER_2 = 7828084;
    private static final int SHORT_TYPE_ENCODER = 7630703;
    private static final int SHORT_TYPE_GENRE = 6776174;
    private static final int SHORT_TYPE_LYRICS = 7108978;
    private static final int SHORT_TYPE_NAME_1 = 7233901;
    private static final int SHORT_TYPE_NAME_2 = 7631467;
    private static final int SHORT_TYPE_YEAR = 6578553;
    private static final String TAG = "MetadataUtil";
    private static final int TYPE_ALBUM_ARTIST = 1631670868;
    private static final int TYPE_COMPILATION = 1668311404;
    private static final int TYPE_COVER_ART = 1668249202;
    private static final int TYPE_DISK_NUMBER = 1684632427;
    private static final int TYPE_GAPLESS_ALBUM = 1885823344;
    private static final int TYPE_GENRE = 1735291493;
    private static final int TYPE_GROUPING = 6779504;
    private static final int TYPE_INTERNAL = 757935405;
    private static final int TYPE_RATING = 1920233063;
    private static final int TYPE_SORT_ALBUM = 1936679276;
    private static final int TYPE_SORT_ALBUM_ARTIST = 1936679265;
    private static final int TYPE_SORT_ARTIST = 1936679282;
    private static final int TYPE_SORT_COMPOSER = 1936679791;
    private static final int TYPE_SORT_TRACK_NAME = 1936682605;
    private static final int TYPE_TEMPO = 1953329263;
    private static final int TYPE_TOP_BYTE_COPYRIGHT = 169;
    private static final int TYPE_TOP_BYTE_REPLACEMENT = 253;
    private static final int TYPE_TRACK_NUMBER = 1953655662;
    private static final int TYPE_TV_SHOW = 1953919848;
    private static final int TYPE_TV_SORT_SHOW = 1936683886;

    private MetadataUtil() {
    }

    public static MdtaMetadataEntry findMdtaMetadataEntryWithKey(Metadata metadata, String str) {
        for (int i4 = 0; i4 < metadata.length(); i4++) {
            Metadata.Entry entry = metadata.get(i4);
            if (entry instanceof MdtaMetadataEntry) {
                MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entry;
                if (mdtaMetadataEntry.key.equals(str)) {
                    return mdtaMetadataEntry;
                }
            }
        }
        return null;
    }

    private static CommentFrame parseCommentAttribute(int i4, ParsableByteArray parsableByteArray) {
        int i5 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            String nullTerminatedString = parsableByteArray.readNullTerminatedString(i5 - 16);
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, nullTerminatedString, nullTerminatedString);
        }
        Log.w(TAG, "Failed to parse comment attribute: " + Mp4Box.getBoxTypeString(i4));
        return null;
    }

    private static ApicFrame parseCoverArt(ParsableByteArray parsableByteArray) {
        String str;
        int i4 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() != 1684108385) {
            Log.w(TAG, "Failed to parse cover art attribute");
            return null;
        }
        int fullBoxFlags = BoxParser.parseFullBoxFlags(parsableByteArray.readInt());
        if (fullBoxFlags == 13) {
            str = MimeTypes.IMAGE_JPEG;
        } else {
            str = fullBoxFlags == 14 ? MimeTypes.IMAGE_PNG : null;
        }
        if (str == null) {
            j.v("Unrecognized cover art flags: ", TAG, fullBoxFlags);
            return null;
        }
        parsableByteArray.skipBytes(4);
        int i5 = i4 - 16;
        byte[] bArr = new byte[i5];
        parsableByteArray.readBytes(bArr, 0, i5);
        return new ApicFrame(str, null, 3, bArr);
    }

    public static Metadata.Entry parseIlstElement(ParsableByteArray parsableByteArray) {
        int i4 = parsableByteArray.readInt() + parsableByteArray.getPosition();
        int i5 = parsableByteArray.readInt();
        int i6 = (i5 >> 24) & 255;
        try {
            if (i6 == TYPE_TOP_BYTE_COPYRIGHT || i6 == TYPE_TOP_BYTE_REPLACEMENT) {
                int i7 = 16777215 & i5;
                if (i7 == SHORT_TYPE_COMMENT) {
                    CommentFrame commentAttribute = parseCommentAttribute(i5, parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return commentAttribute;
                }
                if (i7 == SHORT_TYPE_NAME_1 || i7 == SHORT_TYPE_NAME_2) {
                    TextInformationFrame textAttribute = parseTextAttribute(i5, "TIT2", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute;
                }
                if (i7 == SHORT_TYPE_COMPOSER_1 || i7 == SHORT_TYPE_COMPOSER_2) {
                    TextInformationFrame textAttribute2 = parseTextAttribute(i5, "TCOM", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute2;
                }
                if (i7 == SHORT_TYPE_YEAR) {
                    TextInformationFrame textAttribute3 = parseTextAttribute(i5, "TDRC", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute3;
                }
                if (i7 == SHORT_TYPE_ARTIST) {
                    TextInformationFrame textAttribute4 = parseTextAttribute(i5, "TPE1", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute4;
                }
                if (i7 == SHORT_TYPE_ENCODER) {
                    TextInformationFrame textAttribute5 = parseTextAttribute(i5, "TSSE", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute5;
                }
                if (i7 == SHORT_TYPE_ALBUM) {
                    TextInformationFrame textAttribute6 = parseTextAttribute(i5, "TALB", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute6;
                }
                if (i7 == SHORT_TYPE_LYRICS) {
                    TextInformationFrame textAttribute7 = parseTextAttribute(i5, "USLT", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute7;
                }
                if (i7 == SHORT_TYPE_GENRE) {
                    TextInformationFrame textAttribute8 = parseTextAttribute(i5, "TCON", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute8;
                }
                if (i7 == TYPE_GROUPING) {
                    TextInformationFrame textAttribute9 = parseTextAttribute(i5, "TIT1", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute9;
                }
            } else {
                if (i5 == TYPE_GENRE) {
                    TextInformationFrame standardGenreAttribute = parseStandardGenreAttribute(parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return standardGenreAttribute;
                }
                if (i5 == TYPE_DISK_NUMBER) {
                    TextInformationFrame indexAndCountAttribute = parseIndexAndCountAttribute(i5, "TPOS", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return indexAndCountAttribute;
                }
                if (i5 == TYPE_TRACK_NUMBER) {
                    TextInformationFrame indexAndCountAttribute2 = parseIndexAndCountAttribute(i5, "TRCK", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return indexAndCountAttribute2;
                }
                if (i5 == TYPE_TEMPO) {
                    Id3Frame integerAttribute = parseIntegerAttribute(i5, "TBPM", parsableByteArray, true, false);
                    parsableByteArray.setPosition(i4);
                    return integerAttribute;
                }
                if (i5 == TYPE_COMPILATION) {
                    Id3Frame integerAttribute2 = parseIntegerAttribute(i5, "TCMP", parsableByteArray, true, true);
                    parsableByteArray.setPosition(i4);
                    return integerAttribute2;
                }
                if (i5 == TYPE_COVER_ART) {
                    ApicFrame coverArt = parseCoverArt(parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return coverArt;
                }
                if (i5 == TYPE_ALBUM_ARTIST) {
                    TextInformationFrame textAttribute10 = parseTextAttribute(i5, "TPE2", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute10;
                }
                if (i5 == TYPE_SORT_TRACK_NAME) {
                    TextInformationFrame textAttribute11 = parseTextAttribute(i5, "TSOT", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute11;
                }
                if (i5 == TYPE_SORT_ALBUM) {
                    TextInformationFrame textAttribute12 = parseTextAttribute(i5, "TSOA", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute12;
                }
                if (i5 == TYPE_SORT_ARTIST) {
                    TextInformationFrame textAttribute13 = parseTextAttribute(i5, "TSOP", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute13;
                }
                if (i5 == TYPE_SORT_ALBUM_ARTIST) {
                    TextInformationFrame textAttribute14 = parseTextAttribute(i5, "TSO2", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute14;
                }
                if (i5 == TYPE_SORT_COMPOSER) {
                    TextInformationFrame textAttribute15 = parseTextAttribute(i5, "TSOC", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute15;
                }
                if (i5 == TYPE_RATING) {
                    Id3Frame integerAttribute3 = parseIntegerAttribute(i5, "ITUNESADVISORY", parsableByteArray, false, false);
                    parsableByteArray.setPosition(i4);
                    return integerAttribute3;
                }
                if (i5 == TYPE_GAPLESS_ALBUM) {
                    Id3Frame integerAttribute4 = parseIntegerAttribute(i5, "ITUNESGAPLESS", parsableByteArray, false, true);
                    parsableByteArray.setPosition(i4);
                    return integerAttribute4;
                }
                if (i5 == TYPE_TV_SORT_SHOW) {
                    TextInformationFrame textAttribute16 = parseTextAttribute(i5, "TVSHOWSORT", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute16;
                }
                if (i5 == TYPE_TV_SHOW) {
                    TextInformationFrame textAttribute17 = parseTextAttribute(i5, "TVSHOW", parsableByteArray);
                    parsableByteArray.setPosition(i4);
                    return textAttribute17;
                }
                if (i5 == TYPE_INTERNAL) {
                    Id3Frame internalAttribute = parseInternalAttribute(parsableByteArray, i4);
                    parsableByteArray.setPosition(i4);
                    return internalAttribute;
                }
            }
            Log.d(TAG, "Skipped unknown metadata entry: " + Mp4Box.getBoxTypeString(i5));
            parsableByteArray.setPosition(i4);
            return null;
        } catch (Throwable th) {
            parsableByteArray.setPosition(i4);
            throw th;
        }
    }

    private static TextInformationFrame parseIndexAndCountAttribute(int i4, String str, ParsableByteArray parsableByteArray) {
        int i5 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385 && i5 >= 22) {
            parsableByteArray.skipBytes(10);
            int unsignedShort = parsableByteArray.readUnsignedShort();
            if (unsignedShort > 0) {
                String strG = j.g(unsignedShort, "");
                int unsignedShort2 = parsableByteArray.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    strG = strG + "/" + unsignedShort2;
                }
                return new TextInformationFrame(str, (String) null, Y.t(strG));
            }
        }
        Log.w(TAG, "Failed to parse index/count attribute: " + Mp4Box.getBoxTypeString(i4));
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Id3Frame parseIntegerAttribute(int i4, String str, ParsableByteArray parsableByteArray, boolean z3, boolean z4) {
        int integerAttribute = parseIntegerAttribute(parsableByteArray);
        if (z4) {
            integerAttribute = Math.min(1, integerAttribute);
        }
        if (integerAttribute >= 0) {
            return z3 ? new TextInformationFrame(str, (String) null, Y.t(Integer.toString(integerAttribute))) : new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(integerAttribute));
        }
        Log.w(TAG, "Failed to parse uint8 attribute: " + Mp4Box.getBoxTypeString(i4));
        return null;
    }

    private static Id3Frame parseInternalAttribute(ParsableByteArray parsableByteArray, int i4) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i5 = -1;
        int i6 = -1;
        while (parsableByteArray.getPosition() < i4) {
            int position = parsableByteArray.getPosition();
            int i7 = parsableByteArray.readInt();
            int i8 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            if (i8 == 1835360622) {
                nullTerminatedString = parsableByteArray.readNullTerminatedString(i7 - 12);
            } else if (i8 == 1851878757) {
                nullTerminatedString2 = parsableByteArray.readNullTerminatedString(i7 - 12);
            } else {
                if (i8 == 1684108385) {
                    i5 = position;
                    i6 = i7;
                }
                parsableByteArray.skipBytes(i7 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i5 == -1) {
            return null;
        }
        parsableByteArray.setPosition(i5);
        parsableByteArray.skipBytes(16);
        return new InternalFrame(nullTerminatedString, nullTerminatedString2, parsableByteArray.readNullTerminatedString(i6 - 16));
    }

    public static MdtaMetadataEntry parseMdtaMetadataEntryFromIlst(ParsableByteArray parsableByteArray, int i4, String str) {
        while (true) {
            int position = parsableByteArray.getPosition();
            if (position >= i4) {
                return null;
            }
            int i5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1684108385) {
                int i6 = parsableByteArray.readInt();
                int i7 = parsableByteArray.readInt();
                int i8 = i5 - 16;
                byte[] bArr = new byte[i8];
                parsableByteArray.readBytes(bArr, 0, i8);
                return new MdtaMetadataEntry(str, bArr, i7, i6);
            }
            parsableByteArray.setPosition(position + i5);
        }
    }

    private static TextInformationFrame parseStandardGenreAttribute(ParsableByteArray parsableByteArray) {
        String strResolveV1Genre = Id3Util.resolveV1Genre(parseIntegerAttribute(parsableByteArray) - 1);
        if (strResolveV1Genre != null) {
            return new TextInformationFrame("TCON", (String) null, Y.t(strResolveV1Genre));
        }
        Log.w(TAG, "Failed to parse standard genre code");
        return null;
    }

    private static TextInformationFrame parseTextAttribute(int i4, String str, ParsableByteArray parsableByteArray) {
        int i5 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            return new TextInformationFrame(str, (String) null, Y.t(parsableByteArray.readNullTerminatedString(i5 - 16)));
        }
        Log.w(TAG, "Failed to parse text attribute: " + Mp4Box.getBoxTypeString(i4));
        return null;
    }

    public static void setFormatGaplessInfo(int i4, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i4 == 1 && gaplessInfoHolder.hasGaplessInfo()) {
            builder.setEncoderDelay(gaplessInfoHolder.encoderDelay).setEncoderPadding(gaplessInfoHolder.encoderPadding);
        }
    }

    public static void setFormatMetadata(int i4, Metadata metadata, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i5 = 0; i5 < metadata.length(); i5++) {
                Metadata.Entry entry = metadata.get(i5);
                if (entry instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entry;
                    if (!mdtaMetadataEntry.key.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                        metadata2 = metadata2.copyWithAppendedEntries(mdtaMetadataEntry);
                    } else if (i4 == 2) {
                        metadata2 = metadata2.copyWithAppendedEntries(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata3 : metadataArr) {
            metadata2 = metadata2.copyWithAppendedEntriesFrom(metadata3);
        }
        if (metadata2.length() > 0) {
            builder.setMetadata(metadata2);
        }
    }

    private static int parseIntegerAttribute(ParsableByteArray parsableByteArray) {
        int i4 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            int i5 = i4 - 16;
            if (i5 == 1) {
                return parsableByteArray.readUnsignedByte();
            }
            if (i5 == 2) {
                return parsableByteArray.readUnsignedShort();
            }
            if (i5 != 3) {
                if (i5 == 4 && (parsableByteArray.peekUnsignedByte() & 128) == 0) {
                    return parsableByteArray.readUnsignedIntToInt();
                }
            } else {
                return parsableByteArray.readUnsignedInt24();
            }
        }
        Log.w(TAG, "Failed to parse data atom to int");
        return -1;
    }
}
