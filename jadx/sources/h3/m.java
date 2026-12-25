package h3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f8252d;

    public m(String[] strArr) {
        this.f8252d = strArr;
    }

    public final String a(String str) {
        E2.l.e("name", str);
        String[] strArr = this.f8252d;
        int length = strArr.length - 2;
        int iK = p067r2.x.k(length, 0, -2);
        if (iK <= length) {
            while (!str.equalsIgnoreCase(strArr[length])) {
                if (length != iK) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            if (Arrays.equals(this.f8252d, ((m) obj).f8252d)) {
                return true;
            }
        }
        return false;
    }

    public final String g(int i4) {
        return this.f8252d[i4 * 2];
    }

    public final E2.z h() {
        E2.z zVar = new E2.z(2, false);
        ArrayList arrayList = zVar.f883d;
        E2.l.e("<this>", arrayList);
        String[] strArr = this.f8252d;
        E2.l.e("elements", strArr);
        arrayList.addAll(p067r2.k.u(strArr));
        return zVar;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8252d);
    }

    public final String i(int i4) {
        return this.f8252d[(i4 * 2) + 1];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        p064q2.i[] iVarArr = new p064q2.i[size];
        for (int i4 = 0; i4 < size; i4++) {
            iVarArr[i4] = new p064q2.i(g(i4), i(i4));
        }
        return E2.l.g(iVarArr);
    }

    public final int size() {
        return this.f8252d.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            String strG = g(i4);
            String strI = i(i4);
            sb.append(strG);
            sb.append(": ");
            if (i3.b.q(strG)) {
                strI = "██";
            }
            sb.append(strI);
            sb.append("\n");
        }
        String string = sb.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }
}
