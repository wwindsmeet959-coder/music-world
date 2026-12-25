package p011c2;

import android.support.v4.media.session.b;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7309f = new a(new int[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f7310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7311e;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f7310d = iArr;
        this.f7311e = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i4 = aVar.f7311e;
        int i5 = this.f7311e;
        if (i5 != i4) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            b.x(i6, i5);
            int i7 = this.f7310d[i6];
            b.x(i6, aVar.f7311e);
            if (i7 != aVar.f7310d[i6]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i4 = 1;
        for (int i5 = 0; i5 < this.f7311e; i5++) {
            i4 = (i4 * 31) + this.f7310d[i5];
        }
        return i4;
    }

    public final String toString() {
        int i4 = this.f7311e;
        if (i4 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i4 * 5);
        sb.append('[');
        int[] iArr = this.f7310d;
        sb.append(iArr[0]);
        for (int i5 = 1; i5 < i4; i5++) {
            sb.append(", ");
            sb.append(iArr[i5]);
        }
        sb.append(']');
        return sb.toString();
    }
}
