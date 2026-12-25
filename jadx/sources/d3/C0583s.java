package d3;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: renamed from: d3.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0583s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f7659e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f7660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f3.j f7661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f7663d;

    public C0583s(SerialDescriptor serialDescriptor, f3.j jVar) {
        E2.l.e("descriptor", serialDescriptor);
        this.f7660a = serialDescriptor;
        this.f7661b = jVar;
        int iE = serialDescriptor.e();
        if (iE <= 64) {
            this.f7662c = iE != 64 ? (-1) << iE : 0L;
            this.f7663d = f7659e;
            return;
        }
        this.f7662c = 0L;
        int i4 = (iE - 1) >>> 6;
        long[] jArr = new long[i4];
        if ((iE & 63) != 0) {
            jArr[i4 - 1] = (-1) << iE;
        }
        this.f7663d = jArr;
    }
}
