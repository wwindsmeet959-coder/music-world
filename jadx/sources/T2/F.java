package T2;

import A.C0006c;
import U2.C0206a;
import androidx.media3.common.util.Log;
import java.util.NoSuchElementException;
import p028h1.C0606p;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2.u f3420a = new V2.u("NO_VALUE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2.u f3421b = new V2.u("NONE", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2.u f3422c = new V2.u("PENDING", 0);

    public static final E a(int i4, int i5, S2.a aVar) {
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.g(i4, "replay cannot be negative, but was ").toString());
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(B.j.g(i5, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i4 <= 0 && i5 <= 0 && aVar != S2.a.f3183d) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i6 = i5 + i4;
        if (i6 < 0) {
            i6 = Log.LOG_LEVEL_OFF;
        }
        return new E(i4, i6, aVar);
    }

    public static final Q b(Object obj) {
        if (obj == null) {
            obj = U2.c.f3607b;
        }
        return new Q(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(T t4, C0606p c0606p, Throwable th, w2.c cVar) {
        C0195i c0195i;
        if (cVar instanceof C0195i) {
            c0195i = (C0195i) cVar;
            int i4 = c0195i.f3476f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0195i.f3476f = i4 - Integer.MIN_VALUE;
            } else {
                c0195i = new C0195i(cVar);
            }
        } else {
            c0195i = new C0195i(cVar);
        }
        Object obj = c0195i.f3475e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0195i.f3476f;
        p064q2.y yVar = p064q2.y.f10150a;
        try {
            if (i5 == 0) {
                p064q2.a.e(obj);
                c0195i.f3474d = th;
                c0195i.f3476f = 1;
                c0606p.b(t4, th, c0195i);
                if (yVar == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = c0195i.f3474d;
                p064q2.a.e(obj);
            }
            return yVar;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                p064q2.a.a(th2, th);
            }
            throw th2;
        }
    }

    public static final void d(Object[] objArr, long j4, Object obj) {
        objArr[((int) j4) & (objArr.length - 1)] = obj;
    }

    public static InterfaceC0192f e(InterfaceC0192f interfaceC0192f, int i4) {
        S2.a aVar = S2.a.f3183d;
        if (i4 < 0 && i4 != -2 && i4 != -1) {
            throw new IllegalArgumentException(B.j.g(i4, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i4 == -1) {
            aVar = S2.a.f3184e;
            i4 = 0;
        }
        boolean z3 = interfaceC0192f instanceof U2.q;
        p079u2.j jVar = p079u2.j.f11434d;
        return z3 ? ((U2.q) interfaceC0192f).e(jVar, i4, aVar) : new U2.j(i4, aVar, interfaceC0192f, jVar);
    }

    public static final I f(A.G g4, int i4) {
        S2.i.f3226b.getClass();
        int i5 = S2.h.f3225b;
        if (i4 >= i5) {
            i5 = i4;
        }
        return new I(i5 - i4, S2.a.f3183d, g4, p079u2.j.f11434d);
    }

    public static final InterfaceC0192f g(InterfaceC0192f interfaceC0192f) {
        if (interfaceC0192f instanceof O) {
            return interfaceC0192f;
        }
        if (!(interfaceC0192f instanceof C0191e)) {
            return new C0191e(interfaceC0192f);
        }
        ((C0191e) interfaceC0192f).getClass();
        return interfaceC0192f;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0021 */
    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [S2.i, S2.s] */
    /* JADX WARN: Type inference failed for: r8v1, types: [S2.s] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [S2.s] */
    /* JADX WARN: Type inference failed for: r8v3, types: [S2.s] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(T2.InterfaceC0193g r7, S2.i r8, boolean r9, w2.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof T2.C0194h
            if (r0 == 0) goto L13
            r0 = r10
            T2.h r0 = (T2.C0194h) r0
            int r1 = r0.f3473i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3473i = r1
            goto L18
        L13:
            T2.h r0 = new T2.h
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f3472h
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f3473i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f3471g
            S2.c r7 = r0.f3470f
            S2.s r8 = r0.f3469e
            T2.g r2 = r0.f3468d
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f3471g
            S2.c r7 = r0.f3470f
            S2.s r8 = r0.f3469e
            T2.g r2 = r0.f3468d
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            p064q2.a.e(r10)
            boolean r10 = r7 instanceof T2.T
            if (r10 != 0) goto Lab
            S2.c r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f3468d = r7     // Catch: java.lang.Throwable -> L35
            r0.f3469e = r8     // Catch: java.lang.Throwable -> L35
            r0.f3470f = r10     // Catch: java.lang.Throwable -> L35
            r0.f3471g = r9     // Catch: java.lang.Throwable -> L35
            r0.f3473i = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            return r1
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f3468d = r2     // Catch: java.lang.Throwable -> L35
            r0.f3469e = r8     // Catch: java.lang.Throwable -> L35
            r0.f3470f = r7     // Catch: java.lang.Throwable -> L35
            r0.f3471g = r9     // Catch: java.lang.Throwable -> L35
            r0.f3473i = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.b(r3)
        L8d:
            q2.y r7 = p064q2.y.f10150a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.b(r3)
        Laa:
            throw r10
        Lab:
            T2.T r7 = (T2.T) r7
            java.lang.Throwable r7 = r7.f3454d
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.F.h(T2.g, S2.i, boolean, w2.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0068, please report this as an issue */
    public static final Object i(InterfaceC0192f interfaceC0192f, D2.e eVar, w2.c cVar) {
        C0205t c0205t;
        D2.e eVar2;
        E2.w wVar;
        C0206a e4;
        C.J j4;
        if (cVar instanceof C0205t) {
            c0205t = (C0205t) cVar;
            int i4 = c0205t.f3522h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0205t.f3522h = i4 - Integer.MIN_VALUE;
            } else {
                c0205t = new C0205t(cVar);
            }
        } else {
            c0205t = new C0205t(cVar);
        }
        Object obj = c0205t.f3521g;
        Object obj2 = p083v2.a.f12117d;
        int i5 = c0205t.f3522h;
        Object obj3 = U2.c.f3607b;
        if (i5 == 0) {
            p064q2.a.e(obj);
            E2.w wVar2 = new E2.w();
            wVar2.f881d = obj3;
            C.J j5 = new C.J(eVar, wVar2);
            try {
                c0205t.f3518d = eVar;
                c0205t.f3519e = wVar2;
                c0205t.f3520f = j5;
                c0205t.f3522h = 1;
                if (interfaceC0192f.collect(j5, c0205t) != obj2) {
                    eVar2 = eVar;
                    wVar = wVar2;
                    obj2 = wVar.f881d;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
                    }
                }
            } catch (C0206a e5) {
                eVar2 = eVar;
                wVar = wVar2;
                e4 = e5;
                j4 = j5;
                if (e4.f3601d != j4) {
                    throw e4;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = c0205t.f3520f;
            wVar = c0205t.f3519e;
            eVar2 = c0205t.f3518d;
            try {
                p064q2.a.e(obj);
            } catch (C0206a e6) {
                e4 = e6;
                if (e4.f3601d != j4) {
                    throw e4;
                }
            }
            obj2 = wVar.f881d;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(InterfaceC0192f interfaceC0192f, w2.c cVar) {
        C0204s c0204s;
        E2.w wVar;
        C0206a e4;
        C0006c c0006c;
        if (cVar instanceof C0204s) {
            c0204s = (C0204s) cVar;
            int i4 = c0204s.f3517g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0204s.f3517g = i4 - Integer.MIN_VALUE;
            } else {
                c0204s = new C0204s(cVar);
            }
        } else {
            c0204s = new C0204s(cVar);
        }
        Object obj = c0204s.f3516f;
        Object obj2 = p083v2.a.f12117d;
        int i5 = c0204s.f3517g;
        Object obj3 = U2.c.f3607b;
        if (i5 == 0) {
            p064q2.a.e(obj);
            E2.w wVar2 = new E2.w();
            wVar2.f881d = obj3;
            C0006c c0006c2 = new C0006c(1, wVar2);
            try {
                c0204s.f3514d = wVar2;
                c0204s.f3515e = c0006c2;
                c0204s.f3517g = 1;
                if (interfaceC0192f.collect(c0006c2, c0204s) != obj2) {
                    wVar = wVar2;
                    obj2 = wVar.f881d;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element");
                    }
                }
            } catch (C0206a e5) {
                wVar = wVar2;
                e4 = e5;
                c0006c = c0006c2;
                if (e4.f3601d != c0006c) {
                    throw e4;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0006c = c0204s.f3515e;
            wVar = c0204s.f3514d;
            try {
                p064q2.a.e(obj);
            } catch (C0206a e6) {
                e4 = e6;
                if (e4.f3601d != c0006c) {
                    throw e4;
                }
            }
            obj2 = wVar.f881d;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    public static final InterfaceC0192f k(B b4, p079u2.i iVar, int i4, S2.a aVar) {
        return ((i4 == 0 || i4 == -3) && aVar == S2.a.f3183d) ? b4 : new U2.j(i4, aVar, b4, iVar);
    }
}
