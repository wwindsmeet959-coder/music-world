package p064q2;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f10148d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E2.b.next():java.lang.Object] */
    public /* synthetic */ w(short s3) {
        this.f10148d = s3;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return l.f(this.f10148d & 65535, ((w) obj).f10148d & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f10148d == ((w) obj).f10148d;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f10148d);
    }

    public final String toString() {
        return String.valueOf(65535 & this.f10148d);
    }
}
