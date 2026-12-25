package h3;

import androidx.media3.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import p013d1.L;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8253a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f8256d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f8259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8260h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8254b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8255c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8257e = -1;

    public n() {
        ArrayList arrayList = new ArrayList();
        this.f8258f = arrayList;
        arrayList.add("");
    }

    public final o a() {
        ArrayList arrayList;
        String str = this.f8253a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strE = b.e(this.f8254b, 0, 0, false, 7);
        String strE2 = b.e(this.f8255c, 0, 0, false, 7);
        String str2 = this.f8256d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iB = b();
        ArrayList arrayList2 = this.f8258f;
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(b.e((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.f8259g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(p067r2.n.y(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? b.e(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f8260h;
        return new o(str, strE, strE2, str2, iB, arrayList3, arrayList, str4 != null ? b.e(str4, 0, 0, false, 7) : null, toString());
    }

    public final int b() {
        int i4 = this.f8257e;
        if (i4 != -1) {
            return i4;
        }
        String str = this.f8253a;
        E2.l.b(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0221  */
    /* JADX WARN: Code duplicated, block: B:102:0x0229 A[LOOP:4: B:102:0x0229->B:229:?, LOOP_START, PHI: r4
      0x0229: PHI (r4v19 int) = (r4v12 int), (r4v20 int) binds: [B:101:0x0227, B:229:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x022d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0247  */
    /* JADX WARN: Code duplicated, block: B:123:0x0278  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0284  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:195:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:225:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0235 A[EDGE_INSN: B:227:0x0235->B:106:0x0235 BREAK  A[LOOP:4: B:102:0x0229->B:229:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0025  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:76:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(o oVar, String str) throws EOFException {
        int i4;
        byte b4;
        byte b5;
        int i5;
        int iF;
        byte bCharAt;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        int i6;
        int i7;
        int i8;
        boolean z3;
        String str5;
        int i9;
        int i10;
        int i11;
        char cCharAt;
        int i12;
        ArrayList arrayList2;
        char cCharAt2;
        byte[] bArr = i3.b.f8574a;
        int iN = i3.b.n(0, str.length(), str);
        int iO = i3.b.o(iN, str.length(), str);
        byte b6 = -1;
        if (iO - iN >= 2) {
            char cCharAt3 = str.charAt(iN);
            char c4 = 'a';
            if ((E2.l.f(cCharAt3, 97) >= 0 && E2.l.f(cCharAt3, 122) <= 0) || (E2.l.f(cCharAt3, 65) >= 0 && E2.l.f(cCharAt3, 90) <= 0)) {
                i4 = iN + 1;
                while (true) {
                    if (i4 < iO) {
                        char cCharAt4 = str.charAt(i4);
                        if ((c4 > cCharAt4 || cCharAt4 >= '{') && (('A' > cCharAt4 || cCharAt4 >= '[') && !(('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 == '+' || cCharAt4 == '-' || cCharAt4 == '.'))) {
                            if (cCharAt4 == ':') {
                                break;
                            } else {
                                break;
                            }
                        } else {
                            i4++;
                            c4 = 'a';
                        }
                    }
                    i4 = -1;
                    break;
                }
            } else {
                i4 = -1;
                break;
            }
        } else {
            i4 = -1;
            break;
        }
        String str6 = "http";
        String str7 = "https";
        String str8 = "this as java.lang.String…ing(startIndex, endIndex)";
        if (i4 != -1) {
            if (N2.v.r0(str, "https:", iN, true)) {
                this.f8253a = "https";
                iN += 6;
            } else {
                if (!N2.v.r0(str, "http:", iN, true)) {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = str.substring(0, i4);
                    E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                    sb.append(strSubstring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
                this.f8253a = "http";
                iN += 5;
            }
        } else {
            if (oVar == null) {
                throw new IllegalArgumentException(B.j.y("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? N2.o.a1(6, str).concat("...") : str));
            }
            this.f8253a = oVar.f8262a;
        }
        int i13 = iN;
        int i14 = 0;
        while (true) {
            b4 = 47;
            b5 = 92;
            if (i13 >= iO || !((cCharAt2 = str.charAt(i13)) == '\\' || cCharAt2 == '/')) {
                break;
            }
            i14++;
            i13++;
        }
        ArrayList arrayList3 = this.f8258f;
        byte b7 = 35;
        if (i14 >= 2 || oVar == null) {
            i5 = iN + i14;
            boolean z4 = false;
            boolean z5 = false;
            while (true) {
                iF = i3.b.f(i5, iO, str, "@/\\?#");
                if (iF != iO) {
                    bCharAt = str.charAt(iF);
                } else {
                    bCharAt = b6;
                }
                if (bCharAt == b6 || bCharAt == b7 || bCharAt == b4 || bCharAt == b5 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z4) {
                        i12 = iF;
                        this.f8255c += "%40" + b.b(str, i5, i12, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                    } else {
                        int iG = i3.b.g(str, ':', i5, iF);
                        i12 = iF;
                        String strB = b.b(str, i5, iG, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                        if (z5) {
                            strB = this.f8254b + "%40" + strB;
                        }
                        this.f8254b = strB;
                        if (iG != i12) {
                            this.f8255c = b.b(str, iG + 1, i12, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                            z4 = true;
                        }
                        z5 = true;
                    }
                    i5 = i12 + 1;
                    arrayList3 = arrayList3;
                    str8 = str8;
                    str7 = str7;
                    str6 = str6;
                    b7 = 35;
                    b5 = 92;
                    b6 = -1;
                    b4 = 47;
                }
            }
            str2 = str8;
            str3 = str7;
            str4 = str6;
            arrayList = arrayList3;
            i6 = i5;
            while (true) {
                if (i6 >= iF) {
                    i7 = iF;
                    break;
                }
                cCharAt = str.charAt(i6);
                if (cCharAt == '[') {
                    if (cCharAt == ':') {
                        i7 = i6;
                        break;
                    }
                } else {
                    do {
                        i6++;
                        if (i6 < iF) {
                            break;
                        }
                    } while (str.charAt(i6) != ']');
                }
                i6++;
            }
            i8 = i7 + 1;
            if (i8 < iF) {
                this.f8256d = L.u(b.e(str, i5, i7, false, 4));
                i10 = i5;
                try {
                    i11 = Integer.parseInt(b.b(str, i8, iF, "", false, false, false, false, 248));
                    if (1 <= i11 || i11 >= 65536) {
                        i11 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f8257e = i11;
                if (i11 != -1) {
                    StringBuilder sb2 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = str.substring(i8, iF);
                    E2.l.d(str2, strSubstring2);
                    sb2.append(strSubstring2);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                i5 = i10;
                z3 = false;
            } else {
                z3 = false;
                this.f8256d = L.u(b.e(str, i5, i7, false, 4));
                str5 = this.f8253a;
                E2.l.b(str5);
                if (str5.equals(str4)) {
                    i9 = 80;
                } else if (str5.equals(str3)) {
                    i9 = 443;
                } else {
                    i9 = -1;
                }
                this.f8257e = i9;
            }
            if (this.f8256d != null) {
                StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = str.substring(i5, i7);
                E2.l.d(str2, strSubstring3);
                sb3.append(strSubstring3);
                sb3.append('\"');
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            iN = iF;
        } else if (E2.l.a(oVar.f8262a, this.f8253a)) {
            this.f8254b = oVar.e();
            this.f8255c = oVar.a();
            this.f8256d = oVar.f8265d;
            this.f8257e = oVar.f8266e;
            arrayList3.clear();
            arrayList3.addAll(oVar.c());
            if (iN == iO || str.charAt(iN) == '#') {
                String strD = oVar.d();
                this.f8259g = strD != null ? b.f(b.b(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
            }
            arrayList = arrayList3;
            z3 = false;
        } else {
            i5 = iN + i14;
            boolean z6 = false;
            boolean z7 = false;
            while (true) {
                iF = i3.b.f(i5, iO, str, "@/\\?#");
                if (iF != iO) {
                    bCharAt = str.charAt(iF);
                } else {
                    bCharAt = b6;
                }
                if (bCharAt == b6) {
                    break;
                } else {
                    break;
                }
            }
            str2 = str8;
            str3 = str7;
            str4 = str6;
            arrayList = arrayList3;
            i6 = i5;
            while (true) {
                if (i6 >= iF) {
                    i7 = iF;
                    break;
                }
                cCharAt = str.charAt(i6);
                if (cCharAt == '[') {
                    if (cCharAt == ':') {
                        i7 = i6;
                        break;
                    }
                } else {
                    do {
                        i6++;
                        if (i6 < iF) {
                            break;
                            break;
                        }
                    } while (str.charAt(i6) != ']');
                }
                i6++;
            }
            i8 = i7 + 1;
            if (i8 < iF) {
                this.f8256d = L.u(b.e(str, i5, i7, false, 4));
                i10 = i5;
                i11 = Integer.parseInt(b.b(str, i8, iF, "", false, false, false, false, 248));
                if (1 <= i11) {
                    i11 = -1;
                } else {
                    i11 = -1;
                }
                this.f8257e = i11;
                if (i11 != -1) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring4 = str.substring(i8, iF);
                    E2.l.d(str2, strSubstring4);
                    sb4.append(strSubstring4);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                i5 = i10;
                z3 = false;
            } else {
                z3 = false;
                this.f8256d = L.u(b.e(str, i5, i7, false, 4));
                str5 = this.f8253a;
                E2.l.b(str5);
                if (str5.equals(str4)) {
                    i9 = 80;
                } else if (str5.equals(str3)) {
                    i9 = 443;
                } else {
                    i9 = -1;
                }
                this.f8257e = i9;
            }
            if (this.f8256d != null) {
                StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                String strSubstring5 = str.substring(i5, i7);
                E2.l.d(str2, strSubstring5);
                sb5.append(strSubstring5);
                sb5.append('\"');
                throw new IllegalArgumentException(sb5.toString().toString());
            }
            iN = iF;
        }
        int iF2 = i3.b.f(iN, iO, str, "?#");
        if (iN != iF2) {
            char cCharAt5 = str.charAt(iN);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList2 = arrayList;
                arrayList2.clear();
                arrayList2.add("");
                iN++;
            } else {
                arrayList2 = arrayList;
                arrayList2.set(arrayList.size() - 1, "");
            }
            int i15 = iN;
            while (i15 < iF2) {
                int iF3 = i3.b.f(i15, iF2, str, "/\\");
                boolean z8 = iF3 < iF2 ? true : z3;
                String strB2 = b.b(str, i15, iF3, " \"<>^`{}|/\\?#", true, false, false, false, PsExtractor.VIDEO_STREAM_MASK);
                if (!strB2.equals(".") && !strB2.equalsIgnoreCase("%2e")) {
                    if (!strB2.equals("..") && !strB2.equalsIgnoreCase("%2e.") && !strB2.equalsIgnoreCase(".%2e") && !strB2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) arrayList2.get(arrayList2.size() - 1)).length() == 0) {
                            arrayList2.set(arrayList2.size() - 1, strB2);
                        } else {
                            arrayList2.add(strB2);
                        }
                        if (z8) {
                            arrayList2.add("");
                        }
                    } else if (((String) arrayList2.remove(arrayList2.size() - 1)).length() != 0 || arrayList2.isEmpty()) {
                        arrayList2.add("");
                    } else {
                        arrayList2.set(arrayList2.size() - 1, "");
                    }
                }
                i15 = z8 ? iF3 + 1 : iF3;
            }
        }
        if (iF2 < iO && str.charAt(iF2) == '?') {
            int iG2 = i3.b.g(str, '#', iF2, iO);
            this.f8259g = b.f(b.b(str, iF2 + 1, iG2, " \"'<>#", true, false, true, false, 208));
            iF2 = iG2;
        }
        if (iF2 >= iO || str.charAt(iF2) != '#') {
            return;
        }
        this.f8260h = b.b(str, iF2 + 1, iO, "", true, false, false, true, 176);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f8253a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.f8254b.length() > 0 || this.f8255c.length() > 0) {
            sb.append(this.f8254b);
            if (this.f8255c.length() > 0) {
                sb.append(':');
                sb.append(this.f8255c);
            }
            sb.append('@');
        }
        String str2 = this.f8256d;
        if (str2 != null) {
            if (N2.o.w0(str2, ':')) {
                sb.append('[');
                sb.append(this.f8256d);
                sb.append(']');
            } else {
                sb.append(this.f8256d);
            }
        }
        int i4 = -1;
        if (this.f8257e != -1 || this.f8253a != null) {
            int iB = b();
            String str3 = this.f8253a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                if (str3.equals("http")) {
                    i4 = 80;
                } else if (str3.equals("https")) {
                    i4 = 443;
                }
                if (iB != i4) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f8258f;
        E2.l.e("<this>", arrayList);
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            sb.append('/');
            sb.append((String) arrayList.get(i5));
        }
        if (this.f8259g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f8259g;
            E2.l.b(arrayList2);
            b.g(arrayList2, sb);
        }
        if (this.f8260h != null) {
            sb.append('#');
            sb.append(this.f8260h);
        }
        String string = sb.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }
}
