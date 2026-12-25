package f3;

import E2.A;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlinx.serialization.json.JsonNull;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7934d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(e3.h hVar, t tVar) {
        this.f7934d = tVar;
        this.f7932b = hVar.f7737c;
        this.f7933c = hVar.f7748n;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(p pVar, p064q2.b bVar, w2.a aVar) {
        o oVar;
        byte bF;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        p pVar2;
        byte bE;
        t tVar;
        pVar.getClass();
        if (aVar instanceof o) {
            oVar = (o) aVar;
            int i4 = oVar.f7930j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oVar.f7930j = i4 - Integer.MIN_VALUE;
            } else {
                oVar = new o(pVar, aVar);
            }
        } else {
            oVar = new o(pVar, aVar);
        }
        Object obj = oVar.f7928h;
        p083v2.a aVar2 = p083v2.a.f12117d;
        int i5 = oVar.f7930j;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = oVar.f7927g;
            linkedHashMap2 = oVar.f7926f;
            pVar2 = oVar.f7925e;
            p064q2.b bVar2 = oVar.f7924d;
            p064q2.a.e(obj);
            linkedHashMap2.put(str, (kotlinx.serialization.json.b) obj);
            bE = ((t) pVar2.f7934d).e();
            if (bE == 4) {
                linkedHashMap = linkedHashMap2;
                bVar = bVar2;
                bF = bE;
                pVar = pVar2;
            } else if (bE != 7) {
                t.n((t) pVar2.f7934d, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            tVar = (t) pVar2.f7934d;
            if (bE == 6) {
                tVar.f((byte) 7);
            } else if (bE == 4) {
                if (pVar2.f7933c) {
                    l.i(tVar, "object");
                    throw null;
                }
                tVar.f((byte) 7);
            }
            return new kotlinx.serialization.json.c(linkedHashMap2);
        }
        p064q2.a.e(obj);
        t tVar2 = (t) pVar.f7934d;
        bF = tVar2.f((byte) 6);
        if (tVar2.r() == 4) {
            t.n(tVar2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        t tVar3 = (t) pVar.f7934d;
        if (tVar3.b()) {
            String strJ = pVar.f7932b ? tVar3.j() : tVar3.i();
            tVar3.f((byte) 5);
            oVar.f7924d = bVar;
            oVar.f7925e = pVar;
            oVar.f7926f = linkedHashMap;
            oVar.f7927g = strJ;
            oVar.f7930j = 1;
            bVar.getClass();
            bVar.f10121e = oVar;
            return aVar2;
        }
        linkedHashMap2 = linkedHashMap;
        byte b4 = bF;
        pVar2 = pVar;
        bE = b4;
        tVar = (t) pVar2.f7934d;
        if (bE == 6) {
            tVar.f((byte) 7);
        } else if (bE == 4) {
            if (pVar2.f7933c) {
                l.i(tVar, "object");
                throw null;
            }
            tVar.f((byte) 7);
        }
        return new kotlinx.serialization.json.c(linkedHashMap2);
    }

    public h3.j b(SSLSocket sSLSocket) throws UnknownServiceException {
        h3.j jVar;
        int i4;
        boolean z3;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i5 = this.f7931a;
        List list = (List) this.f7934d;
        int size = list.size();
        while (true) {
            if (i5 >= size) {
                jVar = null;
                break;
            }
            jVar = (h3.j) list.get(i5);
            if (jVar.b(sSLSocket)) {
                this.f7931a = i5 + 1;
                break;
            }
            i5++;
        }
        if (jVar == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f7933c);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            E2.l.b(enabledProtocols2);
            String string = Arrays.toString(enabledProtocols2);
            E2.l.d("toString(this)", string);
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        int i6 = this.f7931a;
        int size2 = list.size();
        while (true) {
            i4 = 0;
            if (i6 >= size2) {
                z3 = false;
                break;
            }
            if (((h3.j) list.get(i6)).b(sSLSocket)) {
                z3 = true;
                break;
            }
            i6++;
        }
        this.f7932b = z3;
        boolean z4 = this.f7933c;
        String[] strArr = jVar.f8233c;
        if (strArr != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            E2.l.d("sslSocket.enabledCipherSuites", enabledCipherSuites2);
            enabledCipherSuites = i3.b.p(enabledCipherSuites2, strArr, h3.h.f8206c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = jVar.f8234d;
        if (strArr2 != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            E2.l.d("sslSocket.enabledProtocols", enabledProtocols3);
            enabledProtocols = i3.b.p(enabledProtocols3, strArr2, p075t2.b.f10950e);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        E2.l.d("supportedCipherSuites", supportedCipherSuites);
        h3.g gVar = h3.h.f8206c;
        byte[] bArr = i3.b.f8574a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i4 >= length) {
                i4 = -1;
                break;
            }
            if (gVar.compare(supportedCipherSuites[i4], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i4++;
        }
        if (z4 && i4 != -1) {
            E2.l.d("cipherSuitesIntersection", enabledCipherSuites);
            String str = supportedCipherSuites[i4];
            E2.l.d("supportedCipherSuites[indexOfFallbackScsv]", str);
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            E2.l.d("copyOf(this, newSize)", objArrCopyOf);
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        h3.i iVar = new h3.i();
        iVar.f8225a = jVar.f8231a;
        iVar.f8226b = strArr;
        iVar.f8227c = strArr2;
        iVar.f8228d = jVar.f8232b;
        E2.l.d("cipherSuitesIntersection", enabledCipherSuites);
        iVar.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        E2.l.d("tlsVersionsIntersection", enabledProtocols);
        iVar.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        h3.j jVarA = iVar.a();
        if (jVarA.c() != null) {
            sSLSocket.setEnabledProtocols(jVarA.f8234d);
        }
        if (jVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(jVarA.f8233c);
        }
        return jVar;
    }

    public kotlinx.serialization.json.b c() {
        kotlinx.serialization.json.b cVar;
        Object obj;
        t tVar = (t) this.f7934d;
        byte bR = tVar.r();
        if (bR == 1) {
            return e(true);
        }
        if (bR == 0) {
            return e(false);
        }
        if (bR != 6) {
            if (bR == 8) {
                return d();
            }
            t.n(tVar, "Cannot read Json element because of unexpected ".concat(l.n(bR)), 0, null, 6);
            throw null;
        }
        int i4 = this.f7931a + 1;
        this.f7931a = i4;
        if (i4 == 200) {
            n nVar = new n(this, null);
            p064q2.b bVar = new p064q2.b();
            bVar.f10120d = nVar;
            bVar.f10121e = bVar;
            p083v2.a aVar = p064q2.a.f10119a;
            bVar.f10122f = aVar;
            while (true) {
                obj = bVar.f10122f;
                p079u2.d dVar = bVar.f10121e;
                if (dVar == null) {
                    break;
                }
                if (E2.l.a(aVar, obj)) {
                    try {
                        n nVar2 = bVar.f10120d;
                        y yVar = y.f10150a;
                        A.d(3, nVar2);
                        Object objB = nVar2.b(bVar, yVar, dVar);
                        if (objB != p083v2.a.f12117d) {
                            dVar.resumeWith(objB);
                        }
                    } catch (Throwable th) {
                        dVar.resumeWith(p064q2.a.b(th));
                    }
                } else {
                    bVar.f10122f = aVar;
                    dVar.resumeWith(obj);
                }
            }
            p064q2.a.e(obj);
            cVar = (kotlinx.serialization.json.b) obj;
        } else {
            byte bF = tVar.f((byte) 6);
            if (tVar.r() == 4) {
                t.n(tVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (tVar.b()) {
                String strJ = this.f7932b ? tVar.j() : tVar.i();
                tVar.f((byte) 5);
                linkedHashMap.put(strJ, c());
                bF = tVar.e();
                if (bF != 4) {
                    if (bF == 7) {
                        break;
                    }
                    t.n(tVar, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bF == 6) {
                tVar.f((byte) 7);
            } else if (bF == 4) {
                if (!this.f7933c) {
                    l.i(tVar, "object");
                    throw null;
                }
                tVar.f((byte) 7);
            }
            cVar = new kotlinx.serialization.json.c(linkedHashMap);
        }
        this.f7931a--;
        return cVar;
    }

    public kotlinx.serialization.json.a d() {
        t tVar = (t) this.f7934d;
        byte bE = tVar.e();
        if (tVar.r() == 4) {
            t.n(tVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (tVar.b()) {
            arrayList.add(c());
            bE = tVar.e();
            if (bE != 4) {
                boolean z3 = bE == 9;
                int i4 = tVar.f7952a;
                if (!z3) {
                    t.n(tVar, "Expected end of the array or comma", i4, null, 4);
                    throw null;
                }
            }
        }
        if (bE == 8) {
            tVar.f((byte) 9);
        } else if (bE == 4) {
            if (!this.f7933c) {
                l.i(tVar, "array");
                throw null;
            }
            tVar.f((byte) 9);
        }
        return new kotlinx.serialization.json.a(arrayList);
    }

    public kotlinx.serialization.json.d e(boolean z3) {
        t tVar = (t) this.f7934d;
        String strJ = (this.f7932b || !z3) ? tVar.j() : tVar.i();
        return (z3 || !E2.l.a(strJ, "null")) ? new e3.m(strJ, z3) : JsonNull.INSTANCE;
    }

    public p(List list) {
        E2.l.e("connectionSpecs", list);
        this.f7934d = list;
    }
}
