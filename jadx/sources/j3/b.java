package j3;

import A.A;
import E2.l;
import H1.n;
import N2.o;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import h3.m;
import h3.p;
import h3.t;
import h3.u;
import h3.v;
import h3.w;
import java.util.ArrayList;
import l3.h;
import m3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {
    @Override // h3.p
    public final w a(f fVar) {
        String str;
        String str2;
        System.currentTimeMillis();
        u uVar = fVar.f9015e;
        l.e("request", uVar);
        Object obj = null;
        A a3 = new A(uVar, obj, 16);
        if (uVar.a().f8194j) {
            a3 = new A(obj, obj, 16);
        }
        h hVar = fVar.f9011a;
        u uVar2 = (u) a3.f1e;
        w wVar = (w) a3.f2f;
        if (uVar2 == null && wVar == null) {
            w wVar2 = new w(uVar, t.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new m((String[]) new ArrayList(20).toArray(new String[0])), i3.b.f8576c, null, null, null, -1L, System.currentTimeMillis(), null);
            l.e("call", hVar);
            return wVar2;
        }
        if (uVar2 == null) {
            l.b(wVar);
            v vVarF = wVar.f();
            w wVarA = a.a(wVar);
            v.b(wVarA, "cacheResponse");
            vVarF.f8344i = wVarA;
            w wVarA2 = vVarF.a();
            l.e("call", hVar);
            return wVarA2;
        }
        if (wVar != null) {
            l.e("call", hVar);
        }
        w wVarB = fVar.b(uVar2);
        String str3 = "networkResponse";
        if (wVar == null) {
            str = "networkResponse";
        } else {
            if (wVarB.f8352g == 304) {
                v vVarF2 = wVar.f();
                m mVar = wVarB.f8354i;
                ArrayList arrayList = new ArrayList(20);
                m mVar2 = wVar.f8354i;
                int size = mVar2.size();
                int i4 = 0;
                while (i4 < size) {
                    String strG = mVar2.g(i4);
                    int i5 = size;
                    String strI = mVar2.i(i4);
                    m mVar3 = mVar2;
                    if ("Warning".equalsIgnoreCase(strG)) {
                        str2 = str3;
                        if (N2.v.s0(strI, false, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                        }
                        i4++;
                        size = i5;
                        mVar2 = mVar3;
                        str3 = str2;
                    } else {
                        str2 = str3;
                    }
                    if ("Content-Length".equalsIgnoreCase(strG) || "Content-Encoding".equalsIgnoreCase(strG) || "Content-Type".equalsIgnoreCase(strG) || !a.b(strG) || mVar.a(strG) == null) {
                        l.e("name", strG);
                        l.e("value", strI);
                        arrayList.add(strG);
                        arrayList.add(o.b1(strI).toString());
                    }
                    i4++;
                    size = i5;
                    mVar2 = mVar3;
                    str3 = str2;
                }
                String str4 = str3;
                int size2 = mVar.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    String strG2 = mVar.g(i6);
                    if (!"Content-Length".equalsIgnoreCase(strG2) && !"Content-Encoding".equalsIgnoreCase(strG2) && !"Content-Type".equalsIgnoreCase(strG2) && a.b(strG2)) {
                        String strI2 = mVar.i(i6);
                        l.e("name", strG2);
                        l.e("value", strI2);
                        arrayList.add(strG2);
                        arrayList.add(o.b1(strI2).toString());
                    }
                }
                vVarF2.f8341f = new m((String[]) arrayList.toArray(new String[0])).h();
                vVarF2.f8346k = wVarB.f8359n;
                vVarF2.f8347l = wVarB.f8360o;
                w wVarA3 = a.a(wVar);
                v.b(wVarA3, "cacheResponse");
                vVarF2.f8344i = wVarA3;
                w wVarA4 = a.a(wVarB);
                v.b(wVarA4, str4);
                vVarF2.f8343h = wVarA4;
                vVarF2.a();
                n nVar = wVarB.f8355j;
                l.b(nVar);
                nVar.close();
                l.b(null);
                throw null;
            }
            str = "networkResponse";
            n nVar2 = wVar.f8355j;
            if (nVar2 != null) {
                i3.b.d(nVar2);
            }
        }
        v vVarF3 = wVarB.f();
        w wVarA5 = a.a(wVar);
        v.b(wVarA5, "cacheResponse");
        vVarF3.f8344i = wVarA5;
        w wVarA6 = a.a(wVarB);
        v.b(wVarA6, str);
        vVarF3.f8343h = wVarA6;
        return vVarF3.a();
    }
}
