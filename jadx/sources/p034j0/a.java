package p034j0;

import A.G;
import B.j;
import E2.l;
import W0.b;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlResourceParser f8587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8588b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f8589c;

    public a(XmlResourceParser xmlResourceParser) {
        this.f8587a = xmlResourceParser;
        G g4 = new G(29, false);
        g4.f30e = new float[64];
        this.f8589c = g4;
    }

    public final float a(TypedArray typedArray, String str, int i4, float f4) {
        if (b.b(this.f8587a, str)) {
            f4 = typedArray.getFloat(i4, f4);
        }
        b(typedArray.getChangingConfigurations());
        return f4;
    }

    public final void b(int i4) {
        this.f8588b = i4 | this.f8588b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f8587a, aVar.f8587a) && this.f8588b == aVar.f8588b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8588b) + (this.f8587a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f8587a);
        sb.append(", config=");
        return j.l(sb, this.f8588b, ')');
    }
}
