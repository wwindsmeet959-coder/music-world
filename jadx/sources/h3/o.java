package h3;

import java.io.EOFException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final char[] f8261j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8270i;

    public o(String str, String str2, String str3, String str4, int i4, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        E2.l.e("scheme", str);
        E2.l.e("host", str4);
        this.f8262a = str;
        this.f8263b = str2;
        this.f8264c = str3;
        this.f8265d = str4;
        this.f8266e = i4;
        this.f8267f = arrayList2;
        this.f8268g = str5;
        this.f8269h = str6;
        this.f8270i = str.equals("https");
    }

    public final String a() {
        if (this.f8264c.length() == 0) {
            return "";
        }
        int length = this.f8262a.length() + 3;
        String str = this.f8269h;
        String strSubstring = str.substring(N2.o.D0(str, ':', length, false, 4) + 1, N2.o.D0(str, '@', 0, false, 6));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final String b() {
        int length = this.f8262a.length() + 3;
        String str = this.f8269h;
        int iD0 = N2.o.D0(str, '/', length, false, 4);
        String strSubstring = str.substring(iD0, i3.b.f(iD0, str.length(), str, "?#"));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f8262a.length() + 3;
        String str = this.f8269h;
        int iD0 = N2.o.D0(str, '/', length, false, 4);
        int iF = i3.b.f(iD0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iD0 < iF) {
            int i4 = iD0 + 1;
            int iG = i3.b.g(str, '/', i4, iF);
            String strSubstring = str.substring(i4, iG);
            E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            arrayList.add(strSubstring);
            iD0 = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f8267f == null) {
            return null;
        }
        String str = this.f8269h;
        int iD0 = N2.o.D0(str, '?', 0, false, 6) + 1;
        String strSubstring = str.substring(iD0, i3.b.g(str, '#', iD0, str.length()));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final String e() {
        if (this.f8263b.length() == 0) {
            return "";
        }
        int length = this.f8262a.length() + 3;
        String str = this.f8269h;
        String strSubstring = str.substring(length, i3.b.f(length, str.length(), str, ":@"));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o) && E2.l.a(((o) obj).f8269h, this.f8269h);
    }

    public final n f() {
        int i4;
        n nVar = new n();
        String str = this.f8262a;
        nVar.f8253a = str;
        nVar.f8254b = e();
        nVar.f8255c = a();
        nVar.f8256d = this.f8265d;
        E2.l.e("scheme", str);
        if (str.equals("http")) {
            i4 = 80;
        } else {
            i4 = str.equals("https") ? 443 : -1;
        }
        int i5 = this.f8266e;
        nVar.f8257e = i5 != i4 ? i5 : -1;
        ArrayList arrayList = nVar.f8258f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        nVar.f8259g = strD != null ? b.f(b.b(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.f8268g != null) {
            String str2 = this.f8269h;
            strSubstring = str2.substring(N2.o.D0(str2, '#', 0, false, 6) + 1);
            E2.l.d("this as java.lang.String).substring(startIndex)", strSubstring);
        }
        nVar.f8260h = strSubstring;
        return nVar;
    }

    public final String g() throws EOFException {
        n nVar;
        try {
            nVar = new n();
            nVar.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            nVar = null;
        }
        E2.l.b(nVar);
        nVar.f8254b = b.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        nVar.f8255c = b.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return nVar.a().f8269h;
    }

    public final URI h() {
        String strReplaceAll;
        n nVarF = f();
        String str = nVarF.f8256d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            E2.l.d("compile(...)", patternCompile);
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            E2.l.d("replaceAll(...)", strReplaceAll);
        } else {
            strReplaceAll = null;
        }
        nVarF.f8256d = strReplaceAll;
        ArrayList arrayList = nVarF.f8258f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.set(i4, b.b((String) arrayList.get(i4), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = nVarF.f8259g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                String str2 = (String) arrayList2.get(i5);
                arrayList2.set(i5, str2 != null ? b.b(str2, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str3 = nVarF.f8260h;
        nVarF.f8260h = str3 != null ? b.b(str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = nVarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e4) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                E2.l.d("compile(...)", patternCompile2);
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                E2.l.d("replaceAll(...)", strReplaceAll2);
                URI uriCreate = URI.create(strReplaceAll2);
                E2.l.d("{\n      // Unlikely edge…Unexpected!\n      }\n    }", uriCreate);
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e4);
            }
        }
    }

    public final int hashCode() {
        return this.f8269h.hashCode();
    }

    public final String toString() {
        return this.f8269h;
    }
}
