package p054o0;

import java.util.ArrayList;
import p005b0.c;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f9499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0667c f9500m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(long j4, long j5, long j6, boolean z3, float f4, long j7, long j8, boolean z4, boolean z5, int i4, long j9) {
        this.f9488a = j4;
        this.f9489b = j5;
        this.f9490c = j6;
        this.f9491d = z3;
        this.f9492e = f4;
        this.f9493f = j7;
        this.f9494g = j8;
        this.f9495h = z4;
        this.f9496i = i4;
        this.f9497j = j9;
        this.f9499l = 0L;
        C0667c c0667c = new C0667c();
        c0667c.f9449a = z5;
        c0667c.f9450b = z5;
        this.f9500m = c0667c;
    }

    public final void a() {
        C0667c c0667c = this.f9500m;
        c0667c.f9450b = true;
        c0667c.f9449a = true;
    }

    public final boolean b() {
        C0667c c0667c = this.f9500m;
        return c0667c.f9450b || c0667c.f9449a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) r.b(this.f9488a));
        sb.append(", uptimeMillis=");
        sb.append(this.f9489b);
        sb.append(", position=");
        sb.append((Object) c.j(this.f9490c));
        sb.append(", pressed=");
        sb.append(this.f9491d);
        sb.append(", pressure=");
        sb.append(this.f9492e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f9493f);
        sb.append(", previousPosition=");
        sb.append((Object) c.j(this.f9494g));
        sb.append(", previousPressed=");
        sb.append(this.f9495h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i4 = this.f9496i;
        if (i4 == 1) {
            str = "Touch";
        } else if (i4 == 2) {
            str = "Mouse";
        } else if (i4 != 3) {
            str = i4 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", historical=");
        Object obj = this.f9498k;
        if (obj == null) {
            obj = t.f10570d;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) c.j(this.f9497j));
        sb.append(')');
        return sb.toString();
    }

    public s(long j4, long j5, long j6, boolean z3, float f4, long j7, long j8, boolean z4, int i4, ArrayList arrayList, long j9, long j10) {
        this(j4, j5, j6, z3, f4, j7, j8, z4, false, i4, j9);
        this.f9498k = arrayList;
        this.f9499l = j10;
    }
}
