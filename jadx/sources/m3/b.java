package m3;

import E2.l;
import F.F;
import H1.n;
import h3.p;
import h3.u;
import h3.v;
import h3.w;
import java.io.IOException;
import java.net.ProtocolException;
import l3.h;
import l3.j;
import o3.C0668a;
import p013d1.r;
import p067r2.x;
import u3.C;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {
    /* JADX WARN: Code duplicated, block: B:101:0x0186 A[Catch: IOException -> 0x015b, TRY_LEAVE, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0191  */
    /* JADX WARN: Code duplicated, block: B:106:0x0195  */
    /* JADX WARN: Code duplicated, block: B:108:0x0199 A[Catch: IOException -> 0x015b, TRY_ENTER, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:109:0x019e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a6 A[Catch: IOException -> 0x015b, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7 A[Catch: IOException -> 0x015b, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d6 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107 A[Catch: IOException -> 0x0114, TryCatch #2 {IOException -> 0x0114, blocks: (B:74:0x00fe, B:76:0x0107, B:81:0x0116), top: B:128:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0111 A[PHI: r16
      0x0111: PHI (r16v3 h3.v) = (r16v2 h3.v), (r16v4 h3.v) binds: [B:72:0x00fb, B:75:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0131  */
    /* JADX WARN: Code duplicated, block: B:93:0x0143 A[Catch: IOException -> 0x015b, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:99:0x017c A[Catch: IOException -> 0x015b, TryCatch #11 {IOException -> 0x015b, blocks: (B:83:0x011f, B:91:0x013a, B:93:0x0143, B:94:0x0146, B:97:0x015d, B:99:0x017c, B:108:0x0199, B:112:0x01a6, B:114:0x01b7, B:116:0x01c1, B:117:0x01cb, B:101:0x0186), top: B:143:0x011f }] */
    @Override // h3.p
    public final w a(f fVar) throws Throwable {
        v vVarG;
        IOException iOException;
        v vVar;
        w wVarA;
        int i4;
        w wVarA2;
        n nVar;
        long jB;
        Long lValueOf;
        IOException iOException2;
        v vVarG2;
        boolean z3;
        boolean z4;
        F f4 = fVar.f9014d;
        l.b(f4);
        h hVar = (h) f4.f897b;
        d dVar = (d) f4.f899d;
        j jVar = (j) f4.f900e;
        u uVar = fVar.f9015e;
        F0.f fVar2 = uVar.f8333d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z5 = true;
        try {
            try {
                l.e("call", hVar);
                dVar.e(uVar);
                try {
                    if (!x.p(uVar.f8331b) || fVar2 == null) {
                        iOException2 = null;
                        hVar.h(f4, true, false, null);
                        vVarG = null;
                    } else {
                        try {
                            if ("100-continue".equalsIgnoreCase(uVar.f8332c.a("Expect"))) {
                                try {
                                    dVar.c();
                                    vVarG2 = f4.g(true);
                                    try {
                                        l.e("call", hVar);
                                        z3 = false;
                                    } catch (IOException e4) {
                                        e = e4;
                                        vVarG = vVarG2;
                                        if (!(e instanceof C0668a) || !f4.f896a) {
                                            throw e;
                                        }
                                        iOException = e;
                                        if (vVarG != null) {
                                            vVar = vVarG;
                                            vVar.f8336a = uVar;
                                            vVar.f8340e = jVar.f8900e;
                                            vVar.f8346k = jCurrentTimeMillis;
                                            vVar.f8347l = System.currentTimeMillis();
                                            wVarA = vVar.a();
                                            i4 = wVarA.f8352g;
                                            if (i4 != 100) {
                                                v vVarG3 = f4.g(false);
                                                l.b(vVarG3);
                                                if (z5) {
                                                    l.e("call", hVar);
                                                }
                                                vVarG3.f8336a = uVar;
                                                vVarG3.f8340e = jVar.f8900e;
                                                vVarG3.f8346k = jCurrentTimeMillis;
                                                vVarG3.f8347l = System.currentTimeMillis();
                                                wVarA = vVarG3.a();
                                                i4 = wVarA.f8352g;
                                            } else {
                                                v vVarG4 = f4.g(false);
                                                l.b(vVarG4);
                                                if (z5) {
                                                    l.e("call", hVar);
                                                }
                                                vVarG4.f8336a = uVar;
                                                vVarG4.f8340e = jVar.f8900e;
                                                vVarG4.f8346k = jCurrentTimeMillis;
                                                vVarG4.f8347l = System.currentTimeMillis();
                                                wVarA = vVarG4.a();
                                                i4 = wVarA.f8352g;
                                            }
                                            l.e("call", hVar);
                                            v vVarF = wVarA.f();
                                            vVarF.f8342g = f4.d(wVarA);
                                            wVarA2 = vVarF.a();
                                            if ("close".equalsIgnoreCase(wVarA2.f8349d.f8332c.a("Connection"))) {
                                                dVar.h().k();
                                            } else {
                                                dVar.h().k();
                                            }
                                            if (i4 != 204) {
                                                nVar = wVarA2.f8355j;
                                                if (nVar != null) {
                                                    jB = nVar.b();
                                                } else {
                                                    jB = -1;
                                                }
                                                if (jB > 0) {
                                                    StringBuilder sb = new StringBuilder("HTTP ");
                                                    sb.append(i4);
                                                    sb.append(" had non-zero Content-Length: ");
                                                    if (nVar != null) {
                                                        lValueOf = Long.valueOf(nVar.b());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb.append(lValueOf);
                                                    throw new ProtocolException(sb.toString());
                                                }
                                            } else {
                                                nVar = wVarA2.f8355j;
                                                if (nVar != null) {
                                                    jB = nVar.b();
                                                } else {
                                                    jB = -1;
                                                }
                                                if (jB > 0) {
                                                    StringBuilder sb2 = new StringBuilder("HTTP ");
                                                    sb2.append(i4);
                                                    sb2.append(" had non-zero Content-Length: ");
                                                    if (nVar != null) {
                                                        lValueOf = Long.valueOf(nVar.b());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb2.append(lValueOf);
                                                    throw new ProtocolException(sb2.toString());
                                                }
                                            }
                                            return wVarA2;
                                        }
                                        try {
                                            vVarG = f4.g(false);
                                            l.b(vVarG);
                                            if (z5) {
                                                l.e("call", hVar);
                                                vVar = vVarG;
                                                z5 = false;
                                            } else {
                                                vVar = vVarG;
                                            }
                                            vVar.f8336a = uVar;
                                            vVar.f8340e = jVar.f8900e;
                                            vVar.f8346k = jCurrentTimeMillis;
                                            try {
                                                vVar.f8347l = System.currentTimeMillis();
                                                wVarA = vVar.a();
                                                i4 = wVarA.f8352g;
                                                if (i4 != 100) {
                                                    v vVarG5 = f4.g(false);
                                                    l.b(vVarG5);
                                                    if (z5) {
                                                        l.e("call", hVar);
                                                    }
                                                    vVarG5.f8336a = uVar;
                                                    vVarG5.f8340e = jVar.f8900e;
                                                    vVarG5.f8346k = jCurrentTimeMillis;
                                                    vVarG5.f8347l = System.currentTimeMillis();
                                                    wVarA = vVarG5.a();
                                                    i4 = wVarA.f8352g;
                                                } else {
                                                    v vVarG6 = f4.g(false);
                                                    l.b(vVarG6);
                                                    if (z5) {
                                                        l.e("call", hVar);
                                                    }
                                                    vVarG6.f8336a = uVar;
                                                    vVarG6.f8340e = jVar.f8900e;
                                                    vVarG6.f8346k = jCurrentTimeMillis;
                                                    vVarG6.f8347l = System.currentTimeMillis();
                                                    wVarA = vVarG6.a();
                                                    i4 = wVarA.f8352g;
                                                }
                                                l.e("call", hVar);
                                                v vVarF2 = wVarA.f();
                                                vVarF2.f8342g = f4.d(wVarA);
                                                wVarA2 = vVarF2.a();
                                                if ("close".equalsIgnoreCase(wVarA2.f8349d.f8332c.a("Connection"))) {
                                                    dVar.h().k();
                                                } else {
                                                    dVar.h().k();
                                                }
                                                if (i4 != 204) {
                                                    nVar = wVarA2.f8355j;
                                                    if (nVar != null) {
                                                        jB = nVar.b();
                                                    } else {
                                                        jB = -1;
                                                    }
                                                    if (jB > 0) {
                                                        StringBuilder sb3 = new StringBuilder("HTTP ");
                                                        sb3.append(i4);
                                                        sb3.append(" had non-zero Content-Length: ");
                                                        if (nVar != null) {
                                                            lValueOf = Long.valueOf(nVar.b());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb3.append(lValueOf);
                                                        throw new ProtocolException(sb3.toString());
                                                    }
                                                } else {
                                                    nVar = wVarA2.f8355j;
                                                    if (nVar != null) {
                                                        jB = nVar.b();
                                                    } else {
                                                        jB = -1;
                                                    }
                                                    if (jB > 0) {
                                                        StringBuilder sb4 = new StringBuilder("HTTP ");
                                                        sb4.append(i4);
                                                        sb4.append(" had non-zero Content-Length: ");
                                                        if (nVar != null) {
                                                            lValueOf = Long.valueOf(nVar.b());
                                                        } else {
                                                            lValueOf = null;
                                                        }
                                                        sb4.append(lValueOf);
                                                        throw new ProtocolException(sb4.toString());
                                                    }
                                                }
                                                return wVarA2;
                                            } catch (IOException e5) {
                                                e = e5;
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                        }
                                        if (iOException != 0) {
                                            throw e;
                                        }
                                        IOException iOException3 = iOException;
                                        p064q2.a.a(iOException3, e);
                                        throw iOException3;
                                    }
                                } catch (IOException e7) {
                                    l.e("call", hVar);
                                    f4.h(e7);
                                    throw e7;
                                }
                            } else {
                                z3 = true;
                                vVarG2 = null;
                            }
                            try {
                                if (vVarG2 == null) {
                                    try {
                                        F0.f fVar3 = uVar.f8333d;
                                        l.b(fVar3);
                                        long j4 = fVar3.f1002b;
                                        l.e("call", hVar);
                                        vVarG = vVarG2;
                                        try {
                                            z4 = z3;
                                            C c4 = r.c(new l3.b(f4, dVar.f(uVar, j4), j4));
                                            byte[] bArr = (byte[]) fVar2.f1005e;
                                            if (c4.f11446f) {
                                                throw new IllegalStateException("closed");
                                            }
                                            c4.f11445e.W(bArr, fVar2.f1003c, fVar2.f1002b);
                                            c4.b();
                                            c4.close();
                                        } catch (IOException e8) {
                                            e = e8;
                                            boolean z6 = z3;
                                            z5 = z6;
                                            if (!(e instanceof C0668a)) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e9) {
                                        e = e9;
                                        vVarG = vVarG2;
                                    }
                                } else {
                                    vVarG = vVarG2;
                                    z4 = z3;
                                    hVar.h(f4, true, false, null);
                                    if (jVar.f8902g == null) {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        dVar.h().k();
                                    }
                                }
                                z5 = z4;
                                iOException2 = null;
                            } catch (IOException e10) {
                                e = e10;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            vVarG = null;
                        }
                    }
                    try {
                        dVar.b();
                        iOException = iOException2;
                    } catch (IOException e12) {
                        try {
                            f4.h(e12);
                            throw e12;
                        } catch (IOException e13) {
                            e = e13;
                            if (!(e instanceof C0668a)) {
                                throw e;
                            }
                            throw e;
                        }
                    }
                } catch (IOException e14) {
                    e = e14;
                    vVarG = null;
                    if (!(e instanceof C0668a)) {
                        throw e;
                    }
                    throw e;
                }
            } catch (IOException e15) {
                l.e("call", hVar);
                f4.h(e15);
                throw e15;
            }
        } catch (IOException e16) {
            e = e16;
        }
        if (vVarG != null) {
            vVarG = f4.g(false);
            l.b(vVarG);
            if (z5) {
                l.e("call", hVar);
                vVar = vVarG;
                z5 = false;
            } else {
                vVar = vVarG;
            }
            vVar.f8336a = uVar;
            vVar.f8340e = jVar.f8900e;
            vVar.f8346k = jCurrentTimeMillis;
            vVar.f8347l = System.currentTimeMillis();
            wVarA = vVar.a();
            i4 = wVarA.f8352g;
            if (i4 != 100 || (102 <= i4 && i4 < 200)) {
                v vVarG7 = f4.g(false);
                l.b(vVarG7);
                if (z5) {
                    l.e("call", hVar);
                }
                vVarG7.f8336a = uVar;
                vVarG7.f8340e = jVar.f8900e;
                vVarG7.f8346k = jCurrentTimeMillis;
                vVarG7.f8347l = System.currentTimeMillis();
                wVarA = vVarG7.a();
                i4 = wVarA.f8352g;
            }
            l.e("call", hVar);
            v vVarF3 = wVarA.f();
            vVarF3.f8342g = f4.d(wVarA);
            wVarA2 = vVarF3.a();
            if ("close".equalsIgnoreCase(wVarA2.f8349d.f8332c.a("Connection")) || "close".equalsIgnoreCase(w.b(wVarA2, "Connection"))) {
                dVar.h().k();
            }
            if (i4 != 204 || i4 == 205) {
                nVar = wVarA2.f8355j;
                if (nVar != null) {
                    jB = nVar.b();
                } else {
                    jB = -1;
                }
                if (jB > 0) {
                    StringBuilder sb5 = new StringBuilder("HTTP ");
                    sb5.append(i4);
                    sb5.append(" had non-zero Content-Length: ");
                    if (nVar != null) {
                        lValueOf = Long.valueOf(nVar.b());
                    } else {
                        lValueOf = null;
                    }
                    sb5.append(lValueOf);
                    throw new ProtocolException(sb5.toString());
                }
            }
            return wVarA2;
        }
        vVar = vVarG;
        vVar.f8336a = uVar;
        vVar.f8340e = jVar.f8900e;
        vVar.f8346k = jCurrentTimeMillis;
        vVar.f8347l = System.currentTimeMillis();
        wVarA = vVar.a();
        i4 = wVarA.f8352g;
        if (i4 != 100) {
            v vVarG8 = f4.g(false);
            l.b(vVarG8);
            if (z5) {
                l.e("call", hVar);
            }
            vVarG8.f8336a = uVar;
            vVarG8.f8340e = jVar.f8900e;
            vVarG8.f8346k = jCurrentTimeMillis;
            vVarG8.f8347l = System.currentTimeMillis();
            wVarA = vVarG8.a();
            i4 = wVarA.f8352g;
        } else {
            v vVarG9 = f4.g(false);
            l.b(vVarG9);
            if (z5) {
                l.e("call", hVar);
            }
            vVarG9.f8336a = uVar;
            vVarG9.f8340e = jVar.f8900e;
            vVarG9.f8346k = jCurrentTimeMillis;
            vVarG9.f8347l = System.currentTimeMillis();
            wVarA = vVarG9.a();
            i4 = wVarA.f8352g;
        }
        l.e("call", hVar);
        v vVarF4 = wVarA.f();
        vVarF4.f8342g = f4.d(wVarA);
        wVarA2 = vVarF4.a();
        if ("close".equalsIgnoreCase(wVarA2.f8349d.f8332c.a("Connection"))) {
            dVar.h().k();
        } else {
            dVar.h().k();
        }
        if (i4 != 204) {
            nVar = wVarA2.f8355j;
            if (nVar != null) {
                jB = nVar.b();
            } else {
                jB = -1;
            }
            if (jB > 0) {
                StringBuilder sb6 = new StringBuilder("HTTP ");
                sb6.append(i4);
                sb6.append(" had non-zero Content-Length: ");
                if (nVar != null) {
                    lValueOf = Long.valueOf(nVar.b());
                } else {
                    lValueOf = null;
                }
                sb6.append(lValueOf);
                throw new ProtocolException(sb6.toString());
            }
        } else {
            nVar = wVarA2.f8355j;
            if (nVar != null) {
                jB = nVar.b();
            } else {
                jB = -1;
            }
            if (jB > 0) {
                StringBuilder sb7 = new StringBuilder("HTTP ");
                sb7.append(i4);
                sb7.append(" had non-zero Content-Length: ");
                if (nVar != null) {
                    lValueOf = Long.valueOf(nVar.b());
                } else {
                    lValueOf = null;
                }
                sb7.append(lValueOf);
                throw new ProtocolException(sb7.toString());
            }
        }
        return wVarA2;
        if (iOException != 0) {
            throw e;
        }
        IOException iOException4 = iOException;
        p064q2.a.a(iOException4, e);
        throw iOException4;
    }
}
