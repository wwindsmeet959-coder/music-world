package e3;

import androidx.media3.extractor.text.ttml.TtmlNode;
import f3.v;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlinx.serialization.json.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SerialDescriptor f7756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7757f;

    public m(String str, boolean z3) {
        E2.l.e(TtmlNode.TAG_BODY, str);
        this.f7755d = z3;
        this.f7756e = null;
        this.f7757f = str.toString();
    }

    @Override // kotlinx.serialization.json.d
    public final String a() {
        return this.f7757f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f7755d == mVar.f7755d && E2.l.a(this.f7757f, mVar.f7757f);
    }

    public final int hashCode() {
        return this.f7757f.hashCode() + (Boolean.hashCode(this.f7755d) * 31);
    }

    @Override // kotlinx.serialization.json.d
    public final String toString() {
        boolean z3 = this.f7755d;
        String str = this.f7757f;
        if (!z3) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        v.a(sb, str);
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }
}
