package p065r;

import D2.c;
import D2.e;
import D2.f;
import E2.w;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p054o0.A;
import p054o0.j;
import p054o0.k;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f10308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f10311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f10312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f10313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f10314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f10315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f10316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W f10317p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(InterfaceC0178w interfaceC0178w, f fVar, c cVar, c cVar2, c cVar3, W w3, d dVar) {
        super(2, dVar);
        this.f10312k = interfaceC0178w;
        this.f10313l = fVar;
        this.f10314m = cVar;
        this.f10315n = cVar2;
        this.f10316o = cVar3;
        this.f10317p = w3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        S0 s3 = new S0(this.f10312k, this.f10313l, this.f10314m, this.f10315n, this.f10316o, this.f10317p, dVar);
        s3.f10311j = obj;
        return s3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[Catch: k -> 0x00f7, TryCatch #4 {k -> 0x00f7, blocks: (B:34:0x00e8, B:36:0x00ee, B:38:0x00fb), top: B:91:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[Catch: k -> 0x00f7, TRY_LEAVE, TryCatch #4 {k -> 0x00f7, blocks: (B:34:0x00e8, B:36:0x00ee, B:38:0x00fb), top: B:91:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x018b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v43, types: [Q2.x, u2.a, u2.d] */
    /* JADX WARN: Type inference failed for: r2v44 */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        A a3;
        Object objB;
        A a4;
        s sVar;
        long jC;
        w wVar;
        Object objK;
        A a5;
        s sVar2;
        w wVar2;
        A a6;
        Object obj2;
        Object obj3;
        long j4;
        Object objL;
        A a7;
        w wVar3;
        long j5;
        s sVar3;
        A a8;
        w wVar4;
        w wVar5;
        A a9;
        R0 r0;
        long j6;
        ?? r4;
        a aVar = a.f12117d;
        int i4 = this.f10310i;
        W w3 = this.f10317p;
        InterfaceC0178w interfaceC0178w = this.f10312k;
        f fVar = this.f10313l;
        c cVar = this.f10316o;
        c cVar2 = this.f10314m;
        switch (i4) {
            case 0:
                p064q2.a.e(obj);
                a3 = (A) this.f10311j;
                this.f10311j = a3;
                this.f10310i = 1;
                objB = V0.b(a3, (3 & 1) != 0, j.f9474e, this);
                if (objB == aVar) {
                    return aVar;
                }
                a4 = a3;
                sVar = (s) objB;
                sVar.a();
                AbstractC0180y.q(interfaceC0178w, null, null, new H0(w3, null), 3);
                if (fVar != V0.f10340a) {
                    AbstractC0180y.q(interfaceC0178w, null, null, new I0(fVar, w3, sVar, null), 3);
                }
                if (cVar2 != null) {
                    jC = a4.j().c();
                } else {
                    jC = 4611686018427387903L;
                }
                wVar = new w();
                try {
                    J0 j7 = new J0(2, null);
                    this.f10311j = a4;
                    this.f10306e = sVar;
                    this.f10307f = wVar;
                    this.f10308g = wVar;
                    this.f10309h = jC;
                    this.f10310i = 2;
                    objK = a4.k(jC, j7, this);
                    if (objK == aVar) {
                        return aVar;
                    }
                    a5 = a4;
                    sVar2 = sVar;
                    wVar2 = wVar;
                    try {
                        wVar.f881d = objK;
                        obj2 = wVar2.f881d;
                        if (obj2 == null) {
                            AbstractC0180y.q(interfaceC0178w, null, null, new K0(w3, null), 3);
                        } else {
                            ((s) obj2).a();
                            AbstractC0180y.q(interfaceC0178w, null, null, new L0(w3, null), 3);
                        }
                        break;
                    } catch (k unused) {
                        wVar = wVar2;
                        sVar = sVar2;
                        a6 = a5;
                        if (cVar2 != null) {
                            cVar2.invoke(new p005b0.c(sVar.f9490c));
                        }
                        this.f10311j = a6;
                        this.f10306e = wVar;
                        this.f10307f = null;
                        this.f10308g = null;
                        this.f10309h = jC;
                        this.f10310i = 3;
                        if (V0.a(a6, this) == aVar) {
                            return aVar;
                        }
                        AbstractC0180y.q(interfaceC0178w, null, null, new M0(w3, null), 3);
                        wVar2 = wVar;
                        a5 = a6;
                    }
                    obj3 = wVar2.f881d;
                    if (obj3 != null) {
                        if (this.f10315n == null) {
                            this.f10311j = a5;
                            this.f10306e = wVar2;
                            this.f10307f = null;
                            this.f10308g = null;
                            this.f10309h = jC;
                            this.f10310i = 4;
                            O o4 = V0.f10340a;
                            j4 = jC;
                            objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                            if (objL == aVar) {
                                return aVar;
                            }
                            a7 = a5;
                            wVar3 = wVar2;
                            j5 = j4;
                            sVar3 = (s) objL;
                            if (sVar3 != null) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                                if (fVar != V0.f10340a) {
                                    AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                                }
                                try {
                                    j6 = j5;
                                    a8 = a7;
                                    wVar4 = wVar3;
                                    try {
                                        r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                                        this.f10311j = a8;
                                        this.f10306e = wVar4;
                                        this.f10307f = sVar3;
                                        this.f10310i = 5;
                                        if (a8.k(j6, r0, this) == aVar) {
                                            return aVar;
                                        }
                                    } catch (k unused2) {
                                        wVar5 = wVar4;
                                        a9 = a8;
                                        if (cVar != null) {
                                            cVar.invoke(new p005b0.c(((s) wVar5.f881d).f9490c));
                                        }
                                        if (cVar2 != null) {
                                            cVar2.invoke(new p005b0.c(sVar3.f9490c));
                                        }
                                        r4 = 0;
                                        this.f10311j = null;
                                        this.f10306e = null;
                                        this.f10307f = null;
                                        this.f10310i = 6;
                                        if (V0.a(a9, this) == aVar) {
                                            return aVar;
                                        }
                                        AbstractC0180y.q(interfaceC0178w, r4, r4, new G0(w3, r4), 3);
                                    }
                                } catch (k unused3) {
                                    a8 = a7;
                                    wVar4 = wVar3;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                        }
                    }
                    return y.f10150a;
                } catch (k unused4) {
                    a6 = a4;
                    if (cVar2 != null) {
                        cVar2.invoke(new p005b0.c(sVar.f9490c));
                    }
                    this.f10311j = a6;
                    this.f10306e = wVar;
                    this.f10307f = null;
                    this.f10308g = null;
                    this.f10309h = jC;
                    this.f10310i = 3;
                    if (V0.a(a6, this) == aVar) {
                        return aVar;
                    }
                    AbstractC0180y.q(interfaceC0178w, null, null, new M0(w3, null), 3);
                    wVar2 = wVar;
                    a5 = a6;
                    obj3 = wVar2.f881d;
                    if (obj3 != null) {
                        if (this.f10315n == null) {
                            this.f10311j = a5;
                            this.f10306e = wVar2;
                            this.f10307f = null;
                            this.f10308g = null;
                            this.f10309h = jC;
                            this.f10310i = 4;
                            O o5 = V0.f10340a;
                            j4 = jC;
                            objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                            if (objL == aVar) {
                                return aVar;
                            }
                            a7 = a5;
                            wVar3 = wVar2;
                            j5 = j4;
                            sVar3 = (s) objL;
                            if (sVar3 != null) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                                if (fVar != V0.f10340a) {
                                    AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                                }
                                j6 = j5;
                                a8 = a7;
                                wVar4 = wVar3;
                                r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                                this.f10311j = a8;
                                this.f10306e = wVar4;
                                this.f10307f = sVar3;
                                this.f10310i = 5;
                                if (a8.k(j6, r0, this) == aVar) {
                                    return aVar;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                        }
                    }
                    return y.f10150a;
                }
            case 1:
                a3 = (A) this.f10311j;
                p064q2.a.e(obj);
                objB = obj;
                a4 = a3;
                sVar = (s) objB;
                sVar.a();
                AbstractC0180y.q(interfaceC0178w, null, null, new H0(w3, null), 3);
                if (fVar != V0.f10340a) {
                    AbstractC0180y.q(interfaceC0178w, null, null, new I0(fVar, w3, sVar, null), 3);
                }
                if (cVar2 != null) {
                    jC = a4.j().c();
                } else {
                    jC = 4611686018427387903L;
                }
                wVar = new w();
                J0 j8 = new J0(2, null);
                this.f10311j = a4;
                this.f10306e = sVar;
                this.f10307f = wVar;
                this.f10308g = wVar;
                this.f10309h = jC;
                this.f10310i = 2;
                objK = a4.k(jC, j8, this);
                if (objK == aVar) {
                    return aVar;
                }
                a5 = a4;
                sVar2 = sVar;
                wVar2 = wVar;
                wVar.f881d = objK;
                obj2 = wVar2.f881d;
                if (obj2 == null) {
                    AbstractC0180y.q(interfaceC0178w, null, null, new K0(w3, null), 3);
                } else {
                    ((s) obj2).a();
                    AbstractC0180y.q(interfaceC0178w, null, null, new L0(w3, null), 3);
                }
                obj3 = wVar2.f881d;
                if (obj3 != null) {
                    if (this.f10315n == null) {
                        this.f10311j = a5;
                        this.f10306e = wVar2;
                        this.f10307f = null;
                        this.f10308g = null;
                        this.f10309h = jC;
                        this.f10310i = 4;
                        O o6 = V0.f10340a;
                        j4 = jC;
                        objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                        if (objL == aVar) {
                            return aVar;
                        }
                        a7 = a5;
                        wVar3 = wVar2;
                        j5 = j4;
                        sVar3 = (s) objL;
                        if (sVar3 != null) {
                            AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                            if (fVar != V0.f10340a) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                            }
                            j6 = j5;
                            a8 = a7;
                            wVar4 = wVar3;
                            r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                            this.f10311j = a8;
                            this.f10306e = wVar4;
                            this.f10307f = sVar3;
                            this.f10310i = 5;
                            if (a8.k(j6, r0, this) == aVar) {
                                return aVar;
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                        }
                    } else if (cVar != null) {
                        cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                    }
                }
                return y.f10150a;
            case 2:
                jC = this.f10309h;
                wVar = this.f10308g;
                w wVar6 = (w) this.f10307f;
                sVar = (s) this.f10306e;
                a4 = (A) this.f10311j;
                try {
                    p064q2.a.e(obj);
                    a5 = a4;
                    sVar2 = sVar;
                    wVar2 = wVar6;
                    objK = obj;
                    wVar.f881d = objK;
                    obj2 = wVar2.f881d;
                    if (obj2 == null) {
                        AbstractC0180y.q(interfaceC0178w, null, null, new K0(w3, null), 3);
                    } else {
                        ((s) obj2).a();
                        AbstractC0180y.q(interfaceC0178w, null, null, new L0(w3, null), 3);
                    }
                    break;
                } catch (k unused5) {
                    wVar = wVar6;
                    a6 = a4;
                    if (cVar2 != null) {
                        cVar2.invoke(new p005b0.c(sVar.f9490c));
                    }
                    this.f10311j = a6;
                    this.f10306e = wVar;
                    this.f10307f = null;
                    this.f10308g = null;
                    this.f10309h = jC;
                    this.f10310i = 3;
                    if (V0.a(a6, this) == aVar) {
                        return aVar;
                    }
                    AbstractC0180y.q(interfaceC0178w, null, null, new M0(w3, null), 3);
                    wVar2 = wVar;
                    a5 = a6;
                    obj3 = wVar2.f881d;
                    if (obj3 != null) {
                        if (this.f10315n == null) {
                            this.f10311j = a5;
                            this.f10306e = wVar2;
                            this.f10307f = null;
                            this.f10308g = null;
                            this.f10309h = jC;
                            this.f10310i = 4;
                            O o7 = V0.f10340a;
                            j4 = jC;
                            objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                            if (objL == aVar) {
                                return aVar;
                            }
                            a7 = a5;
                            wVar3 = wVar2;
                            j5 = j4;
                            sVar3 = (s) objL;
                            if (sVar3 != null) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                                if (fVar != V0.f10340a) {
                                    AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                                }
                                j6 = j5;
                                a8 = a7;
                                wVar4 = wVar3;
                                r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                                this.f10311j = a8;
                                this.f10306e = wVar4;
                                this.f10307f = sVar3;
                                this.f10310i = 5;
                                if (a8.k(j6, r0, this) == aVar) {
                                    return aVar;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                        }
                    }
                    return y.f10150a;
                }
                obj3 = wVar2.f881d;
                if (obj3 != null) {
                    if (this.f10315n == null) {
                        this.f10311j = a5;
                        this.f10306e = wVar2;
                        this.f10307f = null;
                        this.f10308g = null;
                        this.f10309h = jC;
                        this.f10310i = 4;
                        O o8 = V0.f10340a;
                        j4 = jC;
                        objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                        if (objL == aVar) {
                            return aVar;
                        }
                        a7 = a5;
                        wVar3 = wVar2;
                        j5 = j4;
                        sVar3 = (s) objL;
                        if (sVar3 != null) {
                            AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                            if (fVar != V0.f10340a) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                            }
                            j6 = j5;
                            a8 = a7;
                            wVar4 = wVar3;
                            r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                            this.f10311j = a8;
                            this.f10306e = wVar4;
                            this.f10307f = sVar3;
                            this.f10310i = 5;
                            if (a8.k(j6, r0, this) == aVar) {
                                return aVar;
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                        }
                    } else if (cVar != null) {
                        cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                    }
                }
                return y.f10150a;
            case 3:
                jC = this.f10309h;
                wVar = (w) this.f10306e;
                a6 = (A) this.f10311j;
                p064q2.a.e(obj);
                AbstractC0180y.q(interfaceC0178w, null, null, new M0(w3, null), 3);
                wVar2 = wVar;
                a5 = a6;
                obj3 = wVar2.f881d;
                if (obj3 != null) {
                    if (this.f10315n == null) {
                        this.f10311j = a5;
                        this.f10306e = wVar2;
                        this.f10307f = null;
                        this.f10308g = null;
                        this.f10309h = jC;
                        this.f10310i = 4;
                        O o9 = V0.f10340a;
                        j4 = jC;
                        objL = a5.l(a5.j().b(), new C0748y0((s) obj3, null), this);
                        if (objL == aVar) {
                            return aVar;
                        }
                        a7 = a5;
                        wVar3 = wVar2;
                        j5 = j4;
                        sVar3 = (s) objL;
                        if (sVar3 != null) {
                            AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                            if (fVar != V0.f10340a) {
                                AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                            }
                            j6 = j5;
                            a8 = a7;
                            wVar4 = wVar3;
                            r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                            this.f10311j = a8;
                            this.f10306e = wVar4;
                            this.f10307f = sVar3;
                            this.f10310i = 5;
                            if (a8.k(j6, r0, this) == aVar) {
                                return aVar;
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                        }
                    } else if (cVar != null) {
                        cVar.invoke(new p005b0.c(((s) obj3).f9490c));
                    }
                }
                return y.f10150a;
            case 4:
                long j9 = this.f10309h;
                w wVar7 = (w) this.f10306e;
                A a10 = (A) this.f10311j;
                p064q2.a.e(obj);
                wVar3 = wVar7;
                a7 = a10;
                objL = obj;
                j5 = j9;
                sVar3 = (s) objL;
                if (sVar3 != null) {
                    AbstractC0180y.q(interfaceC0178w, null, null, new N0(w3, null), 3);
                    if (fVar != V0.f10340a) {
                        AbstractC0180y.q(interfaceC0178w, null, null, new O0(fVar, w3, sVar3, null), 3);
                    }
                    j6 = j5;
                    a8 = a7;
                    wVar4 = wVar3;
                    r0 = new R0(this.f10312k, this.f10315n, this.f10316o, wVar3, w3, null);
                    this.f10311j = a8;
                    this.f10306e = wVar4;
                    this.f10307f = sVar3;
                    this.f10310i = 5;
                    if (a8.k(j6, r0, this) == aVar) {
                        return aVar;
                    }
                } else if (cVar != null) {
                    cVar.invoke(new p005b0.c(((s) wVar3.f881d).f9490c));
                }
                return y.f10150a;
            case 5:
                sVar3 = (s) this.f10307f;
                wVar5 = (w) this.f10306e;
                a9 = (A) this.f10311j;
                try {
                    p064q2.a.e(obj);
                    break;
                } catch (k unused6) {
                    interfaceC0178w = interfaceC0178w;
                    cVar = cVar;
                    cVar2 = cVar2;
                    if (cVar != null) {
                        cVar.invoke(new p005b0.c(((s) wVar5.f881d).f9490c));
                    }
                    if (cVar2 != null) {
                        cVar2.invoke(new p005b0.c(sVar3.f9490c));
                    }
                    r4 = 0;
                    this.f10311j = null;
                    this.f10306e = null;
                    this.f10307f = null;
                    this.f10310i = 6;
                    if (V0.a(a9, this) == aVar) {
                        return aVar;
                    }
                    AbstractC0180y.q(interfaceC0178w, r4, r4, new G0(w3, r4), 3);
                }
                return y.f10150a;
            case 6:
                p064q2.a.e(obj);
                interfaceC0178w = interfaceC0178w;
                r4 = 0;
                AbstractC0180y.q(interfaceC0178w, r4, r4, new G0(w3, r4), 3);
                return y.f10150a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
