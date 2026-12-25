package p054o0;

import java.util.ArrayList;
import p005b0.c;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f9512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9514k;

    public u(long j4, long j5, long j6, long j7, boolean z3, float f4, int i4, boolean z4, ArrayList arrayList, long j8, long j9) {
        this.f9504a = j4;
        this.f9505b = j5;
        this.f9506c = j6;
        this.f9507d = j7;
        this.f9508e = z3;
        this.f9509f = f4;
        this.f9510g = i4;
        this.f9511h = z4;
        this.f9512i = arrayList;
        this.f9513j = j8;
        this.f9514k = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return r.a(this.f9504a, uVar.f9504a) && this.f9505b == uVar.f9505b && c.b(this.f9506c, uVar.f9506c) && c.b(this.f9507d, uVar.f9507d) && this.f9508e == uVar.f9508e && Float.compare(this.f9509f, uVar.f9509f) == 0 && q.e(this.f9510g, uVar.f9510g) && this.f9511h == uVar.f9511h && this.f9512i.equals(uVar.f9512i) && c.b(this.f9513j, uVar.f9513j) && c.b(this.f9514k, uVar.f9514k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9514k) + a.c((this.f9512i.hashCode() + a.b(AbstractC0649j.a(this.f9510g, a.a(this.f9509f, a.b(a.c(a.c(a.c(Long.hashCode(this.f9504a) * 31, this.f9505b, 31), this.f9506c, 31), this.f9507d, 31), 31, this.f9508e), 31), 31), 31, this.f9511h)) * 31, this.f9513j, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) r.b(this.f9504a));
        sb.append(", uptime=");
        sb.append(this.f9505b);
        sb.append(", positionOnScreen=");
        sb.append((Object) c.j(this.f9506c));
        sb.append(", position=");
        sb.append((Object) c.j(this.f9507d));
        sb.append(", down=");
        sb.append(this.f9508e);
        sb.append(", pressure=");
        sb.append(this.f9509f);
        sb.append(", type=");
        int i4 = this.f9510g;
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
        sb.append(", activeHover=");
        sb.append(this.f9511h);
        sb.append(", historical=");
        sb.append(this.f9512i);
        sb.append(", scrollDelta=");
        sb.append((Object) c.j(this.f9513j));
        sb.append(", originalEventPosition=");
        sb.append((Object) c.j(this.f9514k));
        sb.append(')');
        return sb.toString();
    }
}
