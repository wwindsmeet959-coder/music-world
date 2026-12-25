package N2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pattern f2643d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(String str) {
        Pattern patternCompile = Pattern.compile(str);
        E2.l.d("compile(...)", patternCompile);
        this.f2643d = patternCompile;
    }

    public static M2.i c(l lVar, String str) {
        lVar.getClass();
        E2.l.e("input", str);
        if (str.length() >= 0) {
            return new M2.i(new j(lVar, str, 0), k.f2642l);
        }
        StringBuilder sbP = B.j.p("Start index out of bounds: ", ", input length: ", 0);
        sbP.append(str.length());
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public final boolean a(String str) {
        E2.l.e("input", str);
        return this.f2643d.matcher(str).find();
    }

    public final i b(int i4, String str) {
        E2.l.e("input", str);
        Matcher matcher = this.f2643d.matcher(str);
        E2.l.d("matcher(...)", matcher);
        if (matcher.find(i4)) {
            return new i(matcher, str);
        }
        return null;
    }

    public final boolean d(CharSequence charSequence) {
        E2.l.e("input", charSequence);
        return this.f2643d.matcher(charSequence).matches();
    }

    public final String e(String str, String str2) {
        E2.l.e("input", str);
        String strReplaceAll = this.f2643d.matcher(str).replaceAll(str2);
        E2.l.d("replaceAll(...)", strReplaceAll);
        return strReplaceAll;
    }

    public final List f(String str) {
        E2.l.e("input", str);
        int iEnd = 0;
        o.Q0(0);
        Matcher matcher = this.f2643d.matcher(str);
        if (!matcher.find()) {
            return p016e1.f.l(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.f2643d.toString();
        E2.l.d("toString(...)", string);
        return string;
    }

    public l(String str, int i4) {
        Pattern patternCompile = Pattern.compile(str, 66);
        E2.l.d("compile(...)", patternCompile);
        this.f2643d = patternCompile;
    }
}
