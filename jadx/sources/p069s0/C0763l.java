package p069s0;

/* JADX INFO: renamed from: s0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0763l implements InterfaceC0761j {
    @Override // p069s0.InterfaceC0761j
    public final long a(long j4, long j5) {
        return W.a(1.0f, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0763l)) {
            return false;
        }
        ((C0763l) obj).getClass();
        return Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f);
    }

    public final String toString() {
        return "FixedScale(value=1.0)";
    }
}
