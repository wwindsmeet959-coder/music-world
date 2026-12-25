package p043l1;

import B1.c;
import E2.l;
import androidx.datastore.preferences.protobuf.AbstractC0401u;
import androidx.datastore.preferences.protobuf.AbstractC0403w;
import androidx.datastore.preferences.protobuf.C0388g;
import androidx.datastore.preferences.protobuf.C0392k;
import androidx.datastore.preferences.protobuf.C0405y;
import androidx.datastore.preferences.protobuf.InterfaceC0402v;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import p028h1.C0592b;
import p039k1.e;
import p039k1.f;
import p039k1.g;
import p039k1.h;
import p053o.AbstractC0649j;
import p067r2.x;
import u3.B;
import u3.C;
import u3.C0833g;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f8834a = new i();

    public final b a(D d4) throws C0592b {
        byte[] bArr;
        try {
            e eVarQ = e.q(new C0833g(d4, 1));
            b bVar = new b(false);
            f[] fVarArr = (f[]) Arrays.copyOf(new f[0], 0);
            l.e("pairs", fVarArr);
            bVar.b();
            if (fVarArr.length > 0) {
                f fVar = fVarArr[0];
                throw null;
            }
            Map mapO = eVarQ.o();
            l.d("preferencesProto.preferencesMap", mapO);
            for (Map.Entry entry : mapO.entrySet()) {
                String str = (String) entry.getKey();
                p039k1.i iVar = (p039k1.i) entry.getValue();
                l.d("name", str);
                l.d("value", iVar);
                int iE = iVar.E();
                switch (iE == 0 ? -1 : h.f8833a[AbstractC0649j.b(iE)]) {
                    case -1:
                        throw new C0592b("Value case is null.", null);
                    case 0:
                    default:
                        throw new c();
                    case 1:
                        bVar.e(new e(str), Boolean.valueOf(iVar.v()));
                        break;
                    case 2:
                        bVar.e(new e(str), Float.valueOf(iVar.z()));
                        break;
                    case 3:
                        bVar.e(new e(str), Double.valueOf(iVar.y()));
                        break;
                    case 4:
                        bVar.e(new e(str), Integer.valueOf(iVar.A()));
                        break;
                    case 5:
                        bVar.e(new e(str), Long.valueOf(iVar.B()));
                        break;
                    case 6:
                        e eVar = new e(str);
                        String strC = iVar.C();
                        l.d("value.string", strC);
                        bVar.e(eVar, strC);
                        break;
                    case 7:
                        e eVar2 = new e(str);
                        InterfaceC0402v interfaceC0402vP = iVar.D().p();
                        l.d("value.stringSet.stringsList", interfaceC0402vP);
                        bVar.e(eVar2, p067r2.l.b0(interfaceC0402vP));
                        break;
                    case 8:
                        e eVar3 = new e(str);
                        C0388g c0388gW = iVar.w();
                        int size = c0388gW.size();
                        if (size == 0) {
                            bArr = AbstractC0403w.f6140b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0388gW.i(size, bArr2);
                            bArr = bArr2;
                        }
                        l.d("value.bytes.toByteArray()", bArr);
                        bVar.e(eVar3, bArr);
                        break;
                    case 9:
                        throw new C0592b("Value not set.", null);
                }
            }
            return new b(x.t(bVar.a()), true);
        } catch (C0405y e4) {
            throw new C0592b("Unable to parse preferences proto.", e4);
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:29:0x013c */
    public final void b(Object obj, C c4) throws IOException {
        AbstractC0401u abstractC0401uA;
        Map mapA = ((b) obj).a();
        p039k1.c cVarP = e.p();
        for (Map.Entry entry : mapA.entrySet()) {
            e eVar = (e) entry.getKey();
            Object value = entry.getValue();
            String str = eVar.f8829a;
            if (value instanceof Boolean) {
                h hVarF = p039k1.i.F();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hVarF.c();
                p039k1.i.s((p039k1.i) hVarF.f6136e, zBooleanValue);
                abstractC0401uA = hVarF.a();
            } else if (value instanceof Float) {
                h hVarF2 = p039k1.i.F();
                float fFloatValue = ((Number) value).floatValue();
                hVarF2.c();
                p039k1.i.t((p039k1.i) hVarF2.f6136e, fFloatValue);
                abstractC0401uA = hVarF2.a();
            } else if (value instanceof Double) {
                h hVarF3 = p039k1.i.F();
                double dDoubleValue = ((Number) value).doubleValue();
                hVarF3.c();
                p039k1.i.q((p039k1.i) hVarF3.f6136e, dDoubleValue);
                abstractC0401uA = hVarF3.a();
            } else if (value instanceof Integer) {
                h hVarF4 = p039k1.i.F();
                int iIntValue = ((Number) value).intValue();
                hVarF4.c();
                p039k1.i.u((p039k1.i) hVarF4.f6136e, iIntValue);
                abstractC0401uA = hVarF4.a();
            } else if (value instanceof Long) {
                h hVarF5 = p039k1.i.F();
                long jLongValue = ((Number) value).longValue();
                hVarF5.c();
                p039k1.i.n((p039k1.i) hVarF5.f6136e, jLongValue);
                abstractC0401uA = hVarF5.a();
            } else if (value instanceof String) {
                h hVarF6 = p039k1.i.F();
                hVarF6.c();
                p039k1.i.o((p039k1.i) hVarF6.f6136e, (String) value);
                abstractC0401uA = hVarF6.a();
            } else if (value instanceof Set) {
                h hVarF7 = p039k1.i.F();
                f fVarQ = g.q();
                l.c("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>", value);
                fVarQ.c();
                g.n((g) fVarQ.f6136e, (Set) value);
                hVarF7.c();
                p039k1.i.p((p039k1.i) hVarF7.f6136e, (g) fVarQ.a());
                abstractC0401uA = hVarF7.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                h hVarF8 = p039k1.i.F();
                byte[] bArr = (byte[]) value;
                C0388g c0388g = C0388g.f6072f;
                C0388g c0388gH = C0388g.h(bArr, 0, bArr.length);
                hVarF8.c();
                p039k1.i.r((p039k1.i) hVarF8.f6136e, c0388gH);
                abstractC0401uA = hVarF8.a();
            }
            cVarP.getClass();
            cVarP.c();
            e.n((e) cVarP.f6136e).put(str, (p039k1.i) abstractC0401uA);
        }
        e eVar2 = (e) cVarP.a();
        B b4 = new B(c4);
        int iA = eVar2.a(null);
        Logger logger = C0392k.f6101h;
        if (iA > 4096) {
            iA = 4096;
        }
        C0392k c0392k = new C0392k(b4, iA);
        eVar2.b(c0392k);
        if (c0392k.f6106f > 0) {
            c0392k.I();
        }
    }
}
