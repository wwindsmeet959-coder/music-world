package p035j1;

import D2.e;
import E2.l;
import Y2.c;
import Y2.d;
import java.io.IOException;
import p028h1.InterfaceC0591a;
import p028h1.O;
import p028h1.Z;
import p028h1.b0;
import p064q2.y;
import p083v2.a;
import u3.v;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0591a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f8625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f8626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z f8627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f8628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f8629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f8630f;

    public i(v vVar, z zVar, Z z3, e eVar) {
        l.e("fileSystem", vVar);
        l.e("path", zVar);
        l.e("coordinator", z3);
        this.f8625a = vVar;
        this.f8626b = zVar;
        this.f8627c = z3;
        this.f8628d = eVar;
        this.f8629e = new a();
        this.f8630f = d.a();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x002e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x007d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:57:0x0020 */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007d, blocks: (B:33:0x007c, B:42:0x008d, B:41:0x008a, B:38:0x0085), top: B:57:0x0020, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [j1.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r9v0, types: [h1.b0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final Object a(b0 b0Var, w2.c cVar) throws Throwable {
        ?? gVar;
        c cVar2;
        Throwable th;
        ?? r0;
        ?? r9;
        if (cVar instanceof g) {
            g gVar2 = (g) cVar;
            int i4 = gVar2.f8617i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gVar2.f8617i = i4 - Integer.MIN_VALUE;
                gVar = gVar2;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object obj = gVar.f8615g;
        a aVar = a.f12117d;
        int i5 = gVar.f8617i;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b0Var = gVar.f8614f;
                cVar2 = gVar.f8613e;
                gVar = gVar.f8612d;
                try {
                    p064q2.a.e(obj);
                    r0 = gVar;
                    r9 = b0Var;
                    try {
                        cVar2.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r0.f8630f.e(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        cVar2.close();
                    } catch (Throwable th4) {
                        p064q2.a.a(th, th4);
                    }
                    throw th;
                }
            }
            p064q2.a.e(obj);
            if (this.f8629e.f8594a.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            boolean zD = this.f8630f.d(null);
            try {
                c cVar3 = new c(this.f8625a, this.f8626b);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zD);
                    gVar.f8612d = this;
                    gVar.f8613e = cVar3;
                    gVar.f8614f = zD;
                    gVar.f8617i = 1;
                    Object objB = b0Var.b(cVar3, boolValueOf, gVar);
                    if (objB == aVar) {
                        return aVar;
                    }
                    r0 = this;
                    cVar2 = cVar3;
                    obj = objB;
                    r9 = zD;
                    cVar2.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        r0.f8630f.e(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    gVar = this;
                    cVar2 = cVar3;
                    th = th5;
                    b0Var = zD;
                    cVar2.close();
                    throw th;
                }
            } catch (Throwable th6) {
                gVar = this;
                th = th6;
                b0Var = zD;
                if (b0Var != 0) {
                    gVar.f8630f.e(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (b0Var != 0) {
                gVar.f8630f.e(null);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x003a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x00e7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x00e9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:81:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x0023 */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 A[Catch: all -> 0x00c9, IOException -> 0x00cc, TRY_ENTER, TryCatch #9 {IOException -> 0x00cc, all -> 0x00c9, blocks: (B:40:0x00b9, B:42:0x00c1, B:50:0x00d8, B:57:0x00e6, B:56:0x00e3, B:53:0x00de), top: B:86:0x0023, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x00c9, IOException -> 0x00cc, TRY_LEAVE, TryCatch #9 {IOException -> 0x00cc, all -> 0x00c9, blocks: (B:40:0x00b9, B:42:0x00c1, B:50:0x00d8, B:57:0x00e6, B:56:0x00e3, B:53:0x00de), top: B:86:0x0023, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[Catch: all -> 0x00c9, IOException -> 0x00cc, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00cc, all -> 0x00c9, blocks: (B:40:0x00b9, B:42:0x00c1, B:50:0x00d8, B:57:0x00e6, B:56:0x00e3, B:53:0x00de), top: B:86:0x0023, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [u3.z] */
    /* JADX WARN: Type inference failed for: r0v4, types: [u3.z] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [u3.z] */
    /* JADX WARN: Type inference failed for: r0v7, types: [u3.z] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v19, types: [u3.o, u3.v] */
    /* JADX WARN: Type inference failed for: r10v22, types: [u3.v] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v8, types: [D2.e] */
    /* JADX WARN: Type inference failed for: r11v15, types: [Y2.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v10, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r1v11, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [j1.h, java.lang.Object, w2.c] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [u3.o, u3.v] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, u3.v] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, v2.a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [Y2.a] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [j1.i] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [u3.v] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(O o4, w2.c cVar) throws Throwable {
        ?? hVar;
        ?? r11;
        ?? r7;
        z zVarC;
        ?? r10;
        ?? r8;
        k kVar;
        Throwable th;
        InterfaceC0591a interfaceC0591a;
        ?? r4;
        ?? r5;
        ?? r0;
        ?? E = ".tmp";
        if (cVar instanceof h) {
            h hVar2 = (h) cVar;
            int i4 = hVar2.f8624j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hVar2.f8624j = i4 - Integer.MIN_VALUE;
                hVar = hVar2;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object obj = hVar.f8622h;
        ?? r6 = a.f12117d;
        int i5 = hVar.f8624j;
        try {
            try {
                try {
                    try {
                        if (i5 == 0) {
                            p064q2.a.e(obj);
                            if (this.f8629e.f8594a.get()) {
                                throw new IllegalStateException("StorageConnection has already been disposed.");
                            }
                            zVarC = this.f8626b.c();
                            if (zVarC == null) {
                                throw new IllegalStateException("must have a parent path");
                            }
                            this.f8625a.a(zVarC);
                            hVar.f8618d = this;
                            hVar.f8619e = o4;
                            hVar.f8620f = zVarC;
                            ?? r12 = this.f8630f;
                            hVar.f8621g = r12;
                            hVar.f8624j = 1;
                            if (r12.c(null, hVar) == r6) {
                                return r6;
                            }
                            r7 = this;
                            r10 = o4;
                            r11 = r12;
                        } else {
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC0591a = (InterfaceC0591a) hVar.f8621g;
                                E = hVar.f8620f;
                                r6 = (Y2.a) hVar.f8619e;
                                hVar = hVar.f8618d;
                                try {
                                    p064q2.a.e(obj);
                                    r0 = E;
                                    r5 = hVar;
                                    r4 = r6;
                                    try {
                                        interfaceC0591a.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r5.f8625a.e(r0)) {
                                        r5.f8625a.l(r0, r5.f8626b);
                                    }
                                    ((c) r4).e(null);
                                    return y.f10150a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC0591a.close();
                                    } catch (Throwable th4) {
                                        p064q2.a.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            Y2.a aVar = (Y2.a) hVar.f8621g;
                            zVarC = hVar.f8620f;
                            e eVar = (e) hVar.f8619e;
                            i iVar = hVar.f8618d;
                            p064q2.a.e(obj);
                            r11 = aVar;
                            r10 = eVar;
                            r7 = iVar;
                        }
                        hVar.f8618d = r7;
                        hVar.f8619e = r11;
                        hVar.f8620f = E;
                        hVar.f8621g = kVar;
                        hVar.f8624j = 2;
                        if (r10.invoke(kVar, hVar) == r6) {
                            return r6;
                        }
                        r4 = r11;
                        interfaceC0591a = kVar;
                        r5 = r7;
                        r0 = E;
                        interfaceC0591a.close();
                        th = null;
                        if (th == null) {
                            throw th;
                        }
                        if (r5.f8625a.e(r0)) {
                            r5.f8625a.l(r0, r5.f8626b);
                        }
                        ((c) r4).e(null);
                        return y.f10150a;
                    } catch (Throwable th5) {
                        r6 = r11;
                        hVar = r7;
                        th = th5;
                        interfaceC0591a = kVar;
                        interfaceC0591a.close();
                        throw th;
                    }
                    r8.c(E);
                    kVar = new k(r8, E);
                } catch (IOException e4) {
                    e = e4;
                    if (r7.f8625a.e(E)) {
                        try {
                            ?? r9 = r7.f8625a;
                            r9.getClass();
                            r9.c(E);
                        } catch (IOException unused) {
                        }
                    }
                    throw e;
                }
                z zVar = r7.f8626b;
                r8 = r7.f8625a;
                E = zVarC.e(zVar.b().concat(".tmp"));
            } catch (Throwable th6) {
                th = th6;
                ((c) r11).e(null);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            r7 = hVar;
            r11 = r6;
            if (r7.f8625a.e(E)) {
                ?? r13 = r7.f8625a;
                r13.getClass();
                r13.c(E);
            }
            throw e;
        } catch (Throwable th7) {
            th = th7;
            r11 = r6;
            ((c) r11).e(null);
            throw th;
        }
    }

    @Override // p028h1.InterfaceC0591a
    public final void close() {
        this.f8629e.f8594a.set(true);
        this.f8628d.a();
    }
}
