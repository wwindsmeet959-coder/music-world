package androidx.media3.extractor.text.ttml;

import E1.b;
import Z1.AbstractC0353i0;
import Z1.AbstractC0374y;
import Z1.C0355j0;
import Z1.F0;
import Z1.I0;
import Z1.M0;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final AbstractC0353i0 SINGLE_STYLE_VALUES = AbstractC0353i0.n(new Object[]{TtmlNode.TEXT_EMPHASIS_AUTO, "none"}, 2);
    private static final AbstractC0353i0 MARK_SHAPE_VALUES = AbstractC0353i0.n(new Object[]{TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE}, 3);
    private static final AbstractC0353i0 MARK_FILL_VALUES = AbstractC0353i0.n(new Object[]{TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN}, 2);
    private static final AbstractC0353i0 POSITION_VALUES = AbstractC0353i0.n(new Object[]{TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE}, 3);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i4, int i5, int i6) {
        this.markShape = i4;
        this.markFill = i5;
        this.position = i6;
    }

    public static TextEmphasis parse(String str) {
        AbstractC0353i0 m4;
        if (str == null) {
            return null;
        }
        String strD0 = b.d0(str.trim());
        if (strD0.isEmpty()) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(strD0, WHITESPACE_PATTERN);
        int length = strArrSplit.length;
        if (length == 0) {
            m4 = F0.f5412m;
        } else if (length != 1) {
            m4 = AbstractC0353i0.n((Object[]) strArrSplit.clone(), strArrSplit.length);
        } else {
            m4 = new M0(strArrSplit[0]);
        }
        return parseWords(m4);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:81:0x012a  */
    /* JADX WARN: Code duplicated, block: B:83:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x012f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0131  */
    private static TextEmphasis parseWords(AbstractC0353i0 abstractC0353i0) {
        byte b4;
        int i4;
        int i5;
        C0355j0 c0355j0;
        Object next;
        String str;
        int iHashCode;
        C0355j0 c0355j1 = new C0355j0(AbstractC0374y.j(POSITION_VALUES, abstractC0353i0));
        String str2 = (String) (c0355j1.hasNext() ? c0355j1.next() : TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int iHashCode2 = str2.hashCode();
        int i6 = 2;
        byte b5 = 0;
        int i7 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                    b4 = 0;
                } else {
                    b4 = -1;
                }
            } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                b4 = 1;
            } else {
                b4 = -1;
            }
        } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
            b4 = 2;
        } else {
            b4 = -1;
        }
        if (b4 != 0) {
            i4 = b4 != 1 ? 1 : -2;
        } else {
            i4 = 2;
        }
        I0 i0J = AbstractC0374y.j(SINGLE_STYLE_VALUES, abstractC0353i0);
        if (!i0J.isEmpty()) {
            String str3 = (String) new C0355j0(i0J).next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i7 = 0;
            }
            return new TextEmphasis(i7, 0, i4);
        }
        I0 i0J2 = AbstractC0374y.j(MARK_FILL_VALUES, abstractC0353i0);
        I0 i0J3 = AbstractC0374y.j(MARK_SHAPE_VALUES, abstractC0353i0);
        if (i0J2.isEmpty() && i0J3.isEmpty()) {
            return new TextEmphasis(-1, 0, i4);
        }
        C0355j0 c0355j2 = new C0355j0(i0J2);
        String str4 = (String) (c0355j2.hasNext() ? c0355j2.next() : TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                i5 = 2;
            }
            c0355j0 = new C0355j0(i0J3);
            if (c0355j0.hasNext()) {
                next = c0355j0.next();
            } else {
                next = TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE;
            }
            str = (String) next;
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                        b5 = -1;
                    }
                } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                    b5 = 1;
                } else {
                    b5 = -1;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
                b5 = 2;
            } else {
                b5 = -1;
            }
            if (b5 != 0) {
                if (b5 != 1) {
                    i6 = 1;
                } else {
                    i6 = 3;
                }
            }
            return new TextEmphasis(i6, i5, i4);
        }
        str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        i5 = 1;
        c0355j0 = new C0355j0(i0J3);
        if (c0355j0.hasNext()) {
            next = c0355j0.next();
        } else {
            next = TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE;
        }
        str = (String) next;
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b5 = -1;
                } else {
                    b5 = -1;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                b5 = 1;
            } else {
                b5 = -1;
            }
        } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
            b5 = 2;
        } else {
            b5 = -1;
        }
        if (b5 != 0) {
            if (b5 != 1) {
                i6 = 1;
            } else {
                i6 = 3;
            }
        }
        return new TextEmphasis(i6, i5, i4);
    }
}
