package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class r implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f7657a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7658b = new T("kotlin.time.Duration", b3.d.f7097r);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i4 = O2.a.f2738g;
        String strZ = decoder.z();
        E2.l.e("value", strZ);
        try {
            return new O2.a(android.support.v4.media.session.b.s(strZ));
        } catch (IllegalArgumentException e4) {
            throw new IllegalArgumentException(B.j.k("Invalid ISO duration string format: '", strZ, "'."), e4);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7658b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j4;
        long j5 = ((O2.a) obj).f2739d;
        int i4 = O2.a.f2738g;
        StringBuilder sb = new StringBuilder();
        if (j5 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z3 = true;
        if (j5 < 0) {
            j4 = ((-(j5 >> 1)) << 1) + ((long) (((int) j5) & 1));
            int i5 = O2.b.f2740a;
        } else {
            j4 = j5;
        }
        long jF = O2.a.f(j4, O2.c.HOURS);
        int iF = O2.a.d(j4) ? 0 : (int) (O2.a.f(j4, O2.c.MINUTES) % ((long) 60));
        int iF2 = O2.a.d(j4) ? 0 : (int) (O2.a.f(j4, O2.c.SECONDS) % ((long) 60));
        int iC = O2.a.c(j4);
        if (O2.a.d(j5)) {
            jF = 9999999999999L;
        }
        boolean z4 = jF != 0;
        boolean z5 = (iF2 == 0 && iC == 0) ? false : true;
        if (iF == 0 && (!z5 || !z4)) {
            z3 = false;
        }
        if (z4) {
            sb.append(jF);
            sb.append('H');
        }
        if (z3) {
            sb.append(iF);
            sb.append('M');
        }
        if (z5 || (!z4 && !z3)) {
            O2.a.b(sb, iF2, iC, 9, "S", true);
        }
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        encoder.p(string);
    }
}
