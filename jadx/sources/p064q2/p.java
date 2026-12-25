package p064q2;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte f10141d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E2.b.next():java.lang.Object] */
    public /* synthetic */ p(byte b4) {
        this.f10141d = b4;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return l.f(this.f10141d & 255, ((p) obj).f10141d & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f10141d == ((p) obj).f10141d;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f10141d);
    }

    public final String toString() {
        return String.valueOf(this.f10141d & 255);
    }
}
