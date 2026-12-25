package D0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: D0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0048g implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f658d;

    static {
        A.A a3 = A.f563a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0048g(String str, List list, List list2, List list3) {
        this.f655a = str;
        this.f656b = list;
        this.f657c = list2;
        this.f658d = list3;
        if (list2 != null) {
            List listT = p067r2.l.T(list2, new C0047f());
            int size = listT.size();
            int i4 = -1;
            int i5 = 0;
            while (i5 < size) {
                C0046e c0046e = (C0046e) listT.get(i5);
                if (c0046e.f652b < i4) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                int length = this.f655a.length();
                int i6 = c0046e.f653c;
                if (i6 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c0046e.f652b + ", " + i6 + ") is out of boundary").toString());
                }
                i5++;
                i4 = i6;
            }
        }
    }

    public final List a(int i4) {
        List list = this.f658d;
        if (list == null) {
            return p067r2.t.f10570d;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            C0046e c0046e = (C0046e) obj;
            if ((c0046e.f651a instanceof AbstractC0053l) && AbstractC0049h.c(0, i4, c0046e.f652b, c0046e.f653c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b() {
        List list = this.f656b;
        return list == null ? p067r2.t.f10570d : list;
    }

    /* JADX DEBUG: Method merged with bridge method: subSequence(II)Ljava/lang/CharSequence; */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C0048g subSequence(int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less or equal to end (" + i5 + ')').toString());
        }
        String str = this.f655a;
        if (i4 == 0 && i5 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i4, i5);
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return new C0048g(strSubstring, AbstractC0049h.a(this.f656b, i4, i5), AbstractC0049h.a(this.f657c, i4, i5), AbstractC0049h.a(this.f658d, i4, i5));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f655a.charAt(i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0048g)) {
            return false;
        }
        C0048g c0048g = (C0048g) obj;
        return E2.l.a(this.f655a, c0048g.f655a) && E2.l.a(this.f656b, c0048g.f656b) && E2.l.a(this.f657c, c0048g.f657c) && E2.l.a(this.f658d, c0048g.f658d);
    }

    public final int hashCode() {
        int iHashCode = this.f655a.hashCode() * 31;
        List list = this.f656b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f657c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f658d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f655a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f655a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0048g(String str, ArrayList arrayList, int i4) {
        List list = (i4 & 2) != 0 ? p067r2.t.f10570d : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
