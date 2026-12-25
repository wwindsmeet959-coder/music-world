package N2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends E1.b {
    /* JADX DEBUG: Class process forced to load method for inline: r2.l.L(java.util.List, java.lang.StringBuilder, A.w, int):void */
    public static String i0(String str) {
        int length;
        Comparable comparable;
        E2.l.e("<this>", str);
        List listK0 = o.K0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            if (!o.G0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p067r2.n.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!p3.d.K(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listK0.size();
        int iT = p067r2.m.t(listK0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK0) {
            int i4 = length + 1;
            if (length < 0) {
                p067r2.m.x();
                throw null;
            }
            String str3 = (String) obj2;
            String strX0 = ((length == 0 || length == iT) && o.G0(str3)) ? null : o.x0(iIntValue, str3);
            if (strX0 != null) {
                arrayList3.add(strX0);
            }
            length = i4;
        }
        StringBuilder sb = new StringBuilder(length3);
        p067r2.l.L(arrayList3, sb, null, 124);
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }

    public static String j0(String str) {
        E2.l.e("<this>", str);
        if (o.G0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listK0 = o.K0(str);
        int length = str.length();
        listK0.size();
        int iT = p067r2.m.t(listK0);
        ArrayList arrayList = new ArrayList();
        Iterator it = listK0.iterator();
        int i4 = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                p067r2.l.L(arrayList, sb, null, 124);
                String string = sb.toString();
                E2.l.d("toString(...)", string);
                return string;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                p067r2.m.x();
                throw null;
            }
            String str2 = (String) next;
            if ((i4 != 0 && i4 != iT) || !o.G0(str2)) {
                int length2 = str2.length();
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        i6 = -1;
                        break;
                    }
                    if (!p3.d.K(str2.charAt(i6))) {
                        break;
                    }
                    i6++;
                }
                if (i6 != -1 && v.r0(str2, "|", i6, false)) {
                    strSubstring = str2.substring("|".length() + i6);
                    E2.l.d("substring(...)", strSubstring);
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i4 = i5;
        }
    }
}
