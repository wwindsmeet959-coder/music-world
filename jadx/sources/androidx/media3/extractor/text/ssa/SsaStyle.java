package androidx.media3.extractor.text.ssa;

import B.j;
import E1.b;
import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class SsaStyle {
    public static final int SSA_ALIGNMENT_BOTTOM_CENTER = 2;
    public static final int SSA_ALIGNMENT_BOTTOM_LEFT = 1;
    public static final int SSA_ALIGNMENT_BOTTOM_RIGHT = 3;
    public static final int SSA_ALIGNMENT_MIDDLE_CENTER = 5;
    public static final int SSA_ALIGNMENT_MIDDLE_LEFT = 4;
    public static final int SSA_ALIGNMENT_MIDDLE_RIGHT = 6;
    public static final int SSA_ALIGNMENT_TOP_CENTER = 8;
    public static final int SSA_ALIGNMENT_TOP_LEFT = 7;
    public static final int SSA_ALIGNMENT_TOP_RIGHT = 9;
    public static final int SSA_ALIGNMENT_UNKNOWN = -1;
    public static final int SSA_BORDER_STYLE_BOX = 3;
    public static final int SSA_BORDER_STYLE_OUTLINE = 1;
    public static final int SSA_BORDER_STYLE_UNKNOWN = -1;
    private static final String TAG = "SsaStyle";
    public final int alignment;
    public final boolean bold;
    public final int borderStyle;
    public final float fontSize;
    public final boolean italic;
    public final String name;
    public final Integer outlineColor;
    public final Integer primaryColor;
    public final boolean strikeout;
    public final boolean underline;

    public static final class Format {
        public final int alignmentIndex;
        public final int boldIndex;
        public final int borderStyleIndex;
        public final int fontSizeIndex;
        public final int italicIndex;
        public final int length;
        public final int nameIndex;
        public final int outlineColorIndex;
        public final int primaryColorIndex;
        public final int strikeoutIndex;
        public final int underlineIndex;

        private Format(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.nameIndex = i4;
            this.alignmentIndex = i5;
            this.primaryColorIndex = i6;
            this.outlineColorIndex = i7;
            this.fontSizeIndex = i8;
            this.boldIndex = i9;
            this.italicIndex = i10;
            this.underlineIndex = i11;
            this.strikeoutIndex = i12;
            this.borderStyleIndex = i13;
            this.length = i14;
        }

        public static Format fromFormatLine(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < strArrSplit.length; i14++) {
                String strD0 = b.d0(strArrSplit[i14].trim());
                strD0.getClass();
                switch (strD0) {
                    case "italic":
                        i10 = i14;
                        break;
                    case "underline":
                        i11 = i14;
                        break;
                    case "strikeout":
                        i12 = i14;
                        break;
                    case "primarycolour":
                        i6 = i14;
                        break;
                    case "bold":
                        i9 = i14;
                        break;
                    case "name":
                        i4 = i14;
                        break;
                    case "fontsize":
                        i8 = i14;
                        break;
                    case "borderstyle":
                        i13 = i14;
                        break;
                    case "alignment":
                        i5 = i14;
                        break;
                    case "outlinecolour":
                        i7 = i14;
                        break;
                }
            }
            if (i4 != -1) {
                return new Format(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, strArrSplit.length);
            }
            return null;
        }
    }

    public static final class Overrides {
        private static final String TAG = "SsaStyle.Overrides";
        public final int alignment;
        public final PointF position;
        private static final Pattern BRACES_PATTERN = Pattern.compile("\\{([^}]*)\\}");
        private static final String PADDED_DECIMAL_PATTERN = "\\s*\\d+(?:\\.\\d+)?\\s*";
        private static final Pattern POSITION_PATTERN = Pattern.compile(Util.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", PADDED_DECIMAL_PATTERN));
        private static final Pattern MOVE_PATTERN = Pattern.compile(Util.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", PADDED_DECIMAL_PATTERN));
        private static final Pattern ALIGNMENT_OVERRIDE_PATTERN = Pattern.compile("\\\\an(\\d+)");

        private Overrides(int i4, PointF pointF) {
            this.alignment = i4;
            this.position = pointF;
        }

        private static int parseAlignmentOverride(String str) {
            Matcher matcher = ALIGNMENT_OVERRIDE_PATTERN.matcher(str);
            if (matcher.find()) {
                return SsaStyle.parseAlignment((String) Assertions.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        public static Overrides parseFromDialogue(String str) {
            Matcher matcher = BRACES_PATTERN.matcher(str);
            PointF pointF = null;
            int i4 = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.checkNotNull(matcher.group(1));
                try {
                    PointF position = parsePosition(str2);
                    if (position != null) {
                        pointF = position;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int alignmentOverride = parseAlignmentOverride(str2);
                    if (alignmentOverride != -1) {
                        i4 = alignmentOverride;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i4, pointF);
        }

        private static PointF parsePosition(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = POSITION_PATTERN.matcher(str);
            Matcher matcher2 = MOVE_PATTERN.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.i(TAG, "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) Assertions.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) Assertions.checkNotNull(strGroup2)).trim()));
        }

        public static String stripStyleOverrides(String str) {
            return BRACES_PATTERN.matcher(str).replaceAll("");
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaBorderStyle {
    }

    private SsaStyle(String str, int i4, Integer num, Integer num2, float f4, boolean z3, boolean z4, boolean z5, boolean z6, int i5) {
        this.name = str;
        this.alignment = i4;
        this.primaryColor = num;
        this.outlineColor = num2;
        this.fontSize = f4;
        this.bold = z3;
        this.italic = z4;
        this.underline = z5;
        this.strikeout = z6;
        this.borderStyle = i5;
    }

    public static SsaStyle fromStyleLine(String str, Format format) {
        Assertions.checkArgument(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i4 = format.length;
        if (length != i4) {
            Log.w(TAG, Util.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i4), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.nameIndex].trim();
            int i5 = format.alignmentIndex;
            int alignment = i5 != -1 ? parseAlignment(strArrSplit[i5].trim()) : -1;
            int i6 = format.primaryColorIndex;
            Integer color = i6 != -1 ? parseColor(strArrSplit[i6].trim()) : null;
            int i7 = format.outlineColorIndex;
            Integer color2 = i7 != -1 ? parseColor(strArrSplit[i7].trim()) : null;
            int i8 = format.fontSizeIndex;
            float fontSize = i8 != -1 ? parseFontSize(strArrSplit[i8].trim()) : -3.4028235E38f;
            int i9 = format.boldIndex;
            boolean z3 = i9 != -1 && parseBooleanValue(strArrSplit[i9].trim());
            int i10 = format.italicIndex;
            boolean z4 = i10 != -1 && parseBooleanValue(strArrSplit[i10].trim());
            int i11 = format.underlineIndex;
            boolean z5 = i11 != -1 && parseBooleanValue(strArrSplit[i11].trim());
            int i12 = format.strikeoutIndex;
            boolean z6 = i12 != -1 && parseBooleanValue(strArrSplit[i12].trim());
            int i13 = format.borderStyleIndex;
            return new SsaStyle(strTrim, alignment, color, color2, fontSize, z3, z4, z5, z6, i13 != -1 ? parseBorderStyle(strArrSplit[i13].trim()) : -1);
        } catch (RuntimeException e4) {
            Log.w(TAG, "Skipping malformed 'Style:' line: '" + str + "'", e4);
            return null;
        }
    }

    private static boolean isValidAlignment(int i4) {
        switch (i4) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean isValidBorderStyle(int i4) {
        return i4 == 1 || i4 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseAlignment(String str) {
        try {
            int i4 = Integer.parseInt(str.trim());
            if (isValidAlignment(i4)) {
                return i4;
            }
        } catch (NumberFormatException unused) {
        }
        j.w("Ignoring unknown alignment: ", str, TAG);
        return -1;
    }

    private static boolean parseBooleanValue(String str) {
        try {
            int i4 = Integer.parseInt(str);
            return i4 == 1 || i4 == -1;
        } catch (NumberFormatException e4) {
            Log.w(TAG, "Failed to parse boolean value: '" + str + "'", e4);
            return false;
        }
    }

    private static int parseBorderStyle(String str) {
        try {
            int i4 = Integer.parseInt(str.trim());
            if (isValidBorderStyle(i4)) {
                return i4;
            }
        } catch (NumberFormatException unused) {
        }
        j.w("Ignoring unknown BorderStyle: ", str, TAG);
        return -1;
    }

    public static Integer parseColor(String str) {
        try {
            long j4 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.checkArgument(j4 <= 4294967295L);
            return Integer.valueOf(Color.argb(b.x(((j4 >> 24) & 255) ^ 255), b.x(j4 & 255), b.x((j4 >> 8) & 255), b.x((j4 >> 16) & 255)));
        } catch (IllegalArgumentException e4) {
            Log.w(TAG, "Failed to parse color expression: '" + str + "'", e4);
            return null;
        }
    }

    private static float parseFontSize(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e4) {
            Log.w(TAG, "Failed to parse font size: '" + str + "'", e4);
            return -3.4028235E38f;
        }
    }
}
