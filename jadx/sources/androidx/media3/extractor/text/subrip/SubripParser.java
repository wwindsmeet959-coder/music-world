package androidx.media3.extractor.text.subrip;

import Z1.Y;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SubripParser implements SubtitleParser {
    private static final String ALIGN_BOTTOM_LEFT = "{\\an1}";
    private static final String ALIGN_BOTTOM_MID = "{\\an2}";
    private static final String ALIGN_BOTTOM_RIGHT = "{\\an3}";
    private static final String ALIGN_MID_LEFT = "{\\an4}";
    private static final String ALIGN_MID_MID = "{\\an5}";
    private static final String ALIGN_MID_RIGHT = "{\\an6}";
    private static final String ALIGN_TOP_LEFT = "{\\an7}";
    private static final String ALIGN_TOP_MID = "{\\an8}";
    private static final String ALIGN_TOP_RIGHT = "{\\an9}";
    public static final int CUE_REPLACEMENT_BEHAVIOR = 1;
    private static final float END_FRACTION = 0.92f;
    private static final float MID_FRACTION = 0.5f;
    private static final float START_FRACTION = 0.08f;
    private static final String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?";
    private static final String TAG = "SubripParser";
    private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern SUBRIP_TAG_PATTERN = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder textBuilder = new StringBuilder();
    private final ArrayList<String> tags = new ArrayList<>();
    private final ParsableByteArray parsableByteArray = new ParsableByteArray();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private Cue buildCue(Spanned spanned, String str) {
        byte b4;
        byte b5;
        Cue.Builder text = new Cue.Builder().setText(spanned);
        if (str == null) {
            return text.build();
        }
        switch (str) {
            case "{\an1}":
                b4 = 0;
                break;
            case "{\an2}":
                b4 = 6;
                break;
            case "{\an3}":
                b4 = 3;
                break;
            case "{\an4}":
                b4 = 1;
                break;
            case "{\an5}":
                b4 = 7;
                break;
            case "{\an6}":
                b4 = 4;
                break;
            case "{\an7}":
                b4 = 2;
                break;
            case "{\an8}":
                b4 = 8;
                break;
            case "{\an9}":
                b4 = 5;
                break;
            default:
                b4 = -1;
                break;
        }
        if (b4 == 0 || b4 == 1 || b4 == 2) {
            text.setPositionAnchor(0);
        } else if (b4 == 3 || b4 == 4 || b4 == 5) {
            text.setPositionAnchor(2);
        } else {
            text.setPositionAnchor(1);
        }
        switch (str) {
            case "{\an1}":
                b5 = 0;
                break;
            case "{\an2}":
                b5 = 1;
                break;
            case "{\an3}":
                b5 = 2;
                break;
            case "{\an4}":
                b5 = 6;
                break;
            case "{\an5}":
                b5 = 7;
                break;
            case "{\an6}":
                b5 = 8;
                break;
            case "{\an7}":
                b5 = 3;
                break;
            case "{\an8}":
                b5 = 4;
                break;
            case "{\an9}":
                b5 = 5;
                break;
            default:
                b5 = -1;
                break;
        }
        if (b5 == 0 || b5 == 1 || b5 == 2) {
            text.setLineAnchor(2);
        } else if (b5 == 3 || b5 == 4 || b5 == 5) {
            text.setLineAnchor(0);
        } else {
            text.setLineAnchor(1);
        }
        return text.setPosition(getFractionalPositionForAnchorType(text.getPositionAnchor())).setLine(getFractionalPositionForAnchorType(text.getLineAnchor()), 0).build();
    }

    private Charset detectUtfCharset(ParsableByteArray parsableByteArray) {
        Charset utfCharsetFromBom = parsableByteArray.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    public static float getFractionalPositionForAnchorType(int i4) {
        if (i4 == 0) {
            return START_FRACTION;
        }
        if (i4 == 1) {
            return 0.5f;
        }
        if (i4 == 2) {
            return END_FRACTION;
        }
        throw new IllegalArgumentException();
    }

    private static long parseTimecode(Matcher matcher, int i4) {
        String strGroup = matcher.group(i4 + 1);
        long j4 = (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i4 + 3))) * 1000) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i4 + 2))) * 60000) + (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L);
        String strGroup2 = matcher.group(i4 + 4);
        if (strGroup2 != null) {
            j4 += Long.parseLong(strGroup2);
        }
        return j4 * 1000;
    }

    private String processLine(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = SUBRIP_TAG_PATTERN.matcher(strTrim);
        int i4 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i4;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i4 += length;
        }
        return sb.toString();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i4, int i5, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        String str;
        String str2;
        Consumer<CuesWithTiming> consumer2;
        Consumer<CuesWithTiming> consumer3 = consumer;
        String str3 = TAG;
        this.parsableByteArray.reset(bArr, i4 + i5);
        this.parsableByteArray.setPosition(i4);
        Charset charsetDetectUtfCharset = detectUtfCharset(this.parsableByteArray);
        ArrayList arrayList = (outputOptions.startTimeUs == C.TIME_UNSET || !outputOptions.outputAllCues) ? null : new ArrayList();
        while (true) {
            String line = this.parsableByteArray.readLine(charsetDetectUtfCharset);
            if (line == null) {
                break;
            }
            if (line.length() != 0) {
                try {
                    Integer.parseInt(line);
                    String line2 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                    if (line2 == null) {
                        Log.w(str3, "Unexpected end");
                        break;
                    }
                    Matcher matcher = SUBRIP_TIMING_LINE.matcher(line2);
                    if (matcher.matches()) {
                        long timecode = parseTimecode(matcher, 1);
                        long timecode2 = parseTimecode(matcher, 6);
                        int i6 = 0;
                        this.textBuilder.setLength(0);
                        this.tags.clear();
                        String line3 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                        while (!TextUtils.isEmpty(line3)) {
                            if (this.textBuilder.length() > 0) {
                                this.textBuilder.append("<br>");
                            }
                            this.textBuilder.append(processLine(line3, this.tags));
                            line3 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.textBuilder.toString());
                        while (true) {
                            if (i6 >= this.tags.size()) {
                                str2 = null;
                                break;
                            }
                            str2 = this.tags.get(i6);
                            if (str2.matches(SUBRIP_ALIGNMENT_TAG)) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        long j4 = outputOptions.startTimeUs;
                        if (j4 == C.TIME_UNSET || timecode >= j4) {
                            consumer2 = consumer;
                            consumer2.accept(new CuesWithTiming(Y.t(buildCue(spannedFromHtml, str2)), timecode, timecode2 - timecode));
                        } else {
                            if (arrayList != null) {
                                arrayList.add(new CuesWithTiming(Y.t(buildCue(spannedFromHtml, str2)), timecode, timecode2 - timecode));
                            }
                            consumer2 = consumer;
                        }
                        consumer3 = consumer2;
                        str3 = str3;
                    } else {
                        str = str3;
                        Log.w(str, "Skipping invalid timing: ".concat(line2));
                        consumer3 = consumer3;
                        str3 = str;
                    }
                } catch (NumberFormatException unused) {
                    str = str3;
                    Log.w(str, "Skipping invalid index: ".concat(line));
                }
            }
        }
        Consumer<CuesWithTiming> consumer4 = consumer3;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                consumer4.accept((CuesWithTiming) it.next());
            }
        }
    }
}
