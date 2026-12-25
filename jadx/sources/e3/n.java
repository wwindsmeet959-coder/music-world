package e3;

import E2.x;
import N2.u;
import N2.v;
import d3.T;
import d3.U;
import d3.j0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.t;

/* JADX INFO: loaded from: classes.dex */
public final class n implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f7758a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7759b;

    static {
        b3.d dVar = b3.d.f7097r;
        if (N2.o.G0("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((O.i) U.f7600a.values()).iterator();
        while (((p051n1.c) it).hasNext()) {
            KSerializer kSerializer = (KSerializer) ((p071s2.c) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(kSerializer.getDescriptor().b())) {
                throw new IllegalArgumentException(N2.p.i0("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + x.a(kSerializer.getClass()).b() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f7759b = new T("kotlinx.serialization.json.JsonLiteral", dVar);
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        kotlinx.serialization.json.b bVarC0 = p067r2.x.e(decoder).C0();
        if (bVarC0 instanceof m) {
            return (m) bVarC0;
        }
        throw f3.l.b("Unexpected JSON element, expected JsonLiteral, had " + x.a(bVarC0.getClass()), bVarC0.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7759b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Boolean bool;
        m mVar = (m) obj;
        E2.l.e("value", mVar);
        p067r2.x.c(encoder);
        boolean z3 = mVar.f7755d;
        String str = mVar.f7757f;
        if (z3) {
            encoder.p(str);
            return;
        }
        SerialDescriptor serialDescriptor = mVar.f7756e;
        if (serialDescriptor != null) {
            encoder.j(serialDescriptor).p(str);
            return;
        }
        Long lU0 = v.u0(str);
        if (lU0 != null) {
            encoder.m(lU0.longValue());
            return;
        }
        t tVarP = G2.a.P(str);
        if (tVarP != null) {
            encoder.j(j0.f7636b).m(tVarP.f10145d);
            return;
        }
        Double dK0 = u.k0(str);
        if (dK0 != null) {
            encoder.e(dK0.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            encoder.h(bool.booleanValue());
        } else {
            encoder.p(str);
        }
    }
}
