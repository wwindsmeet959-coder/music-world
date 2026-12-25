package u3;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f11502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f11503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f11504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f11505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f11506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f11507h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(boolean z3, boolean z4, z zVar, Long l4, Long l5, Long l6, Long l7, Map map) {
        E2.l.e("extras", map);
        this.f11500a = z3;
        this.f11501b = z4;
        this.f11502c = zVar;
        this.f11503d = l4;
        this.f11504e = l5;
        this.f11505f = l6;
        this.f11506g = l7;
        this.f11507h = p067r2.x.s(map);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f11500a) {
            arrayList.add("isRegularFile");
        }
        if (this.f11501b) {
            arrayList.add("isDirectory");
        }
        Long l4 = this.f11503d;
        if (l4 != null) {
            arrayList.add("byteCount=" + l4);
        }
        Long l5 = this.f11504e;
        if (l5 != null) {
            arrayList.add("createdAt=" + l5);
        }
        Long l6 = this.f11505f;
        if (l6 != null) {
            arrayList.add("lastModifiedAt=" + l6);
        }
        Long l7 = this.f11506g;
        if (l7 != null) {
            arrayList.add("lastAccessedAt=" + l7);
        }
        Map map = this.f11507h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return p067r2.l.M(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r10v0 boolean)
      (r11v0 boolean)
      (r12v0 u3.z)
      (r13v0 java.lang.Long)
      (r14v0 java.lang.Long)
      (r15v0 java.lang.Long)
      (r16v0 java.lang.Long)
      (wrap r2.u:0x0000: SGET  A[WRAPPED] (LINE:10) r2.u.d r2.u)
     A[MD:(boolean, boolean, u3.z, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.util.Map):void (m)] (LINE:11) call: u3.n.<init>(boolean, boolean, u3.z, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.util.Map):void type: THIS */
    public /* synthetic */ n(boolean z3, boolean z4, z zVar, Long l4, Long l5, Long l6, Long l7) {
        this(z3, z4, zVar, l4, l5, l6, l7, p067r2.u.f10571d);
    }
}
