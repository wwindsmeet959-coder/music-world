package p013d1;

import A.w;
import D2.a;
import D2.e;
import E2.A;
import I0.E;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import V.q;
import android.content.Intent;
import android.database.Cursor;
import android.support.v4.media.session.b;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.MainActivity;
import h3.z;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p009c0.AbstractC0514p;
import p049n.h;
import p061q.d;
import p061q.f;
import p061q.g;
import p061q.l;
import p061q.m;
import p061q.n;
import p061q.o;
import p067r2.t;
import p069s0.H;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p079u2.i;
import p079u2.j;
import p080v.C0847h;
import p083v2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {
    public static final void a(n nVar, a aVar, q qVar, w wVar, C0127p c0127p, int i4) {
        int i5;
        q qVar2;
        c0127p.X(645832757);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(nVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i6 = i5 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.i(wVar) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar2 = V.n.f3688a;
            m mVar = (m) nVar.f10100a.getValue();
            if (!(mVar instanceof l)) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new p061q.a(nVar, aVar, nVar2, wVar, i4, 0);
                    return;
                }
                return;
            }
            boolean zG = c0127p.g(mVar);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = new g(b.X(((l) mVar).f10099a));
                c0127p.f0(objL);
            }
            o.c((g) objL, aVar, nVar2, wVar, c0127p, i6 & 8176);
            qVar2 = nVar2;
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new p061q.a(nVar, aVar, qVar2, wVar, i4, 1);
        }
    }

    public static final void b(n nVar, a aVar, w wVar, q qVar, boolean z3, R.a aVar2, C0127p c0127p, int i4) {
        int i5;
        q qVar2;
        c0127p.X(-84584070);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(nVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(wVar) ? 256 : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c0127p.i(aVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i6) == 74898 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar2 = V.n.f3688a;
            q qVarA = z3 ? p054o0.w.a(nVar2, f.f10075a, new d(nVar, null)) : nVar2;
            H hE = AbstractC0790n.e(V.b.f3661d, true);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarA);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            aVar2.invoke(c0127p, Integer.valueOf((i6 >> 15) & 14));
            a(nVar, aVar, null, wVar, c0127p, (i6 & 126) | ((i6 << 3) & 7168));
            c0127p.q(true);
            qVar2 = nVar2;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new h(nVar, aVar, wVar, qVar2, z3, aVar2, i4);
        }
    }

    public static final int c(int i4, L.d dVar) {
        int i5 = dVar.f2478f - 1;
        int i6 = 0;
        while (i6 < i5) {
            int i7 = ((i5 - i6) / 2) + i6;
            Object[] objArr = dVar.f2476d;
            int i8 = ((C0847h) objArr[i7]).f11606a;
            if (i8 != i4) {
                if (i8 < i4) {
                    i6 = i7 + 1;
                    if (i4 < ((C0847h) objArr[i6]).f11606a) {
                    }
                } else {
                    i5 = i7 - 1;
                }
            }
            return i7;
        }
        return i6;
    }

    public static final q d(q qVar, float f4, long j4, p086x.d dVar) {
        return e(qVar, f4, new p009c0.S(j4), dVar);
    }

    public static final q e(q qVar, float f4, AbstractC0514p abstractC0514p, p086x.d dVar) {
        return qVar.c(new BorderModifierNodeElement(f4, abstractC0514p, dVar));
    }

    public static final void g(int i4, int i5) {
        if (i4 <= i5) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i4 + ") is greater than size (" + i5 + ").");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public static p079u2.d h(e eVar, p079u2.d dVar, p079u2.d dVar2) {
        E2.l.e("<this>", eVar);
        if (eVar instanceof w2.a) {
            return ((w2.a) eVar).create(dVar, dVar2);
        }
        i context = dVar2.getContext();
        return context == j.f11434d ? new p083v2.b(eVar, dVar2, dVar) : new c(dVar2, context, eVar, dVar);
    }

    public static h3.l j(SSLSession sSLSession) throws IOException {
        List listL;
        List listL2 = t.f10570d;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        h3.h hVarC = h3.h.f8205b.c(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        z zVarH = r.h(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listL = peerCertificates != null ? i3.b.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listL2;
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listL2 = i3.b.l(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new h3.l(zVarH, hVarC, listL2, new A.z(20, listL));
    }

    public static Set k() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static p079u2.d m(p079u2.d dVar) {
        p079u2.d dVarIntercepted;
        E2.l.e("<this>", dVar);
        w2.c cVar = dVar instanceof w2.c ? (w2.c) dVar : null;
        return (cVar == null || (dVarIntercepted = cVar.intercepted()) == null) ? dVar : dVarIntercepted;
    }

    public static final List o(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(TtmlNode.ATTR_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        p071s2.b bVar = new p071s2.b(10);
        while (cursor.moveToNext()) {
            int i4 = cursor.getInt(columnIndex);
            int i5 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            E2.l.d("cursor.getString(fromColumnIndex)", string);
            String string2 = cursor.getString(columnIndex4);
            E2.l.d("cursor.getString(toColumnIndex)", string2);
            bVar.add(new p085w1.c(i4, i5, string, string2));
        }
        return p067r2.l.S(p016e1.f.f(bVar));
    }

    public static final p085w1.d p(p092y1.a aVar, String str, boolean z3) {
        Cursor cursorN = aVar.N("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorN.getColumnIndex("seqno");
            int columnIndex2 = cursorN.getColumnIndex(CmcdConfiguration.KEY_CONTENT_ID);
            int columnIndex3 = cursorN.getColumnIndex("name");
            int columnIndex4 = cursorN.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorN.moveToNext()) {
                    if (cursorN.getInt(columnIndex2) >= 0) {
                        int i4 = cursorN.getInt(columnIndex);
                        String string = cursorN.getString(columnIndex3);
                        String str2 = cursorN.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i4);
                        E2.l.d("columnName", string);
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i4), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                E2.l.d("columnsMap.values", collectionValues);
                List listY = p067r2.l.Y(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                E2.l.d("ordersMap.values", collectionValues2);
                p085w1.d dVar = new p085w1.d(str, z3, listY, p067r2.l.Y(collectionValues2));
                b.C(cursorN, null);
                return dVar;
            }
            b.C(cursorN, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.C(cursorN, th);
                throw th2;
            }
        }
    }

    public static final long s(float f4, long j4) {
        return p3.l.f(Math.max(0.0f, p005b0.a.b(j4) - f4), Math.max(0.0f, p005b0.a.c(j4) - f4));
    }

    public static Object t(e eVar, Object obj, p079u2.d dVar) {
        E2.l.e("<this>", eVar);
        i context = dVar.getContext();
        Object dVar2 = context == j.f11434d ? new p083v2.d(dVar) : new p083v2.e(dVar, context);
        A.d(2, eVar);
        return eVar.invoke(obj, dVar2);
    }

    public abstract List f(String str, List list);

    public abstract Intent i(MainActivity mainActivity, Object obj);

    public abstract E l(MainActivity mainActivity, Object obj);

    public abstract Object n(Intent intent, int i4);

    public abstract void q(boolean z3);

    public abstract void r(boolean z3);
}
