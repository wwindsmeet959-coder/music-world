package h3;

/* JADX INFO: loaded from: classes.dex */
public enum t {
    HTTP_1_0(0),
    HTTP_1_1(1),
    SPDY_3(2),
    HTTP_2(3),
    H2_PRIOR_KNOWLEDGE(4),
    QUIC(5);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8329d;

    t(int i4) {
        this.f8329d = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8329d;
    }
}
