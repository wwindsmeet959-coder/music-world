package p054o0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9515a;

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f9515a == ((v) obj).f9515a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9515a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f9515a + ')';
    }
}
