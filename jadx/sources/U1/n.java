package U1;

import androidx.media3.extractor.text.ttml.TtmlNode;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f3589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f3591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3592e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(String str, o oVar, int i4, a aVar, String str2) {
        E2.l.e("requestedMode", str);
        E2.l.e("tier", oVar);
        E2.l.e("device", aVar);
        E2.l.e("reason", str2);
        this.f3588a = str;
        this.f3589b = oVar;
        this.f3590c = i4;
        this.f3591d = aVar;
        this.f3592e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return E2.l.a(this.f3588a, nVar.f3588a) && this.f3589b == nVar.f3589b && this.f3590c == nVar.f3590c && E2.l.a(this.f3591d, nVar.f3591d) && E2.l.a(this.f3592e, nVar.f3592e);
    }

    public final int hashCode() {
        return this.f3592e.hashCode() + ((this.f3591d.hashCode() + AbstractC0649j.a(this.f3590c, (this.f3589b.hashCode() + (this.f3588a.hashCode() * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PerformanceProfile(requestedMode=");
        sb.append(this.f3588a);
        sb.append(", tier=");
        sb.append(this.f3589b);
        sb.append(", targetRefreshRate=");
        sb.append(this.f3590c);
        sb.append(", device=");
        sb.append(this.f3591d);
        sb.append(", reason=");
        return B.j.n(sb, this.f3592e, ")");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0021: CONSTRUCTOR 
      (wrap java.lang.String:SGET  A[WRAPPED] androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO java.lang.String)
      (wrap U1.o:0x0000: SGET  A[WRAPPED] (LINE:7) U1.o.e U1.o)
      (60 int)
      (wrap U1.a:0x0016: CONSTRUCTOR 
      (60.0f float)
      (60.0f float)
      (wrap java.util.List:0x000a: INVOKE (60 int) STATIC call: e1.f.l(java.lang.Object):java.util.List A[MD:(java.lang.Object):java.util.List (m), WRAPPED] (LINE:9))
      (0 int)
      false
      false
     A[MD:(float, float, java.util.List, int, boolean, boolean):void (m), WRAPPED] (LINE:10) call: U1.a.<init>(float, float, java.util.List, int, boolean, boolean):void type: CONSTRUCTOR)
      ("Auto · detecting display")
     A[MD:(java.lang.String, U1.o, int, U1.a, java.lang.String):void (m)] (LINE:11) call: U1.n.<init>(java.lang.String, U1.o, int, U1.a, java.lang.String):void type: THIS */
    public /* synthetic */ n() {
        this(TtmlNode.TEXT_EMPHASIS_AUTO, o.HIGH, 60, new a(60.0f, 60.0f, p016e1.f.l(60), 0, false, false), "Auto · detecting display");
    }
}
