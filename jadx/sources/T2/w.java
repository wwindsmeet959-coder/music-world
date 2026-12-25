package T2;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class w extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f3530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0192f f3531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U2.b f3532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3533h;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T2.x */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(N n4, InterfaceC0192f interfaceC0192f, x xVar, Object obj, p079u2.d dVar) {
        super(2, dVar);
        this.f3530e = n4;
        this.f3531f = interfaceC0192f;
        this.f3532g = (U2.b) xVar;
        this.f3533h = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T2.x, U2.b] */
    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new w(this.f3530e, this.f3531f, this.f3532g, this.f3533h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T2.f */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T2.g, T2.x, U2.b] */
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
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3529d;
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0192f interfaceC0192f = this.f3531f;
        ?? r5 = this.f3532g;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    p064q2.a.e(obj);
                    this.f3529d = 3;
                    if (interfaceC0192f.collect(r5, this) == aVar) {
                        return aVar;
                    }
                } else if (i4 != 3 && i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            p064q2.a.e(obj);
        } else {
            p064q2.a.e(obj);
            K k4 = J.f3433a;
            N n4 = this.f3530e;
            if (n4 == k4) {
                this.f3529d = 1;
                if (interfaceC0192f.collect(r5, this) == aVar) {
                    return aVar;
                }
            } else if (n4 == J.f3434b) {
                U2.z zVarF = r5.f();
                u uVar = new u(2, null);
                this.f3529d = 2;
                if (F.i(zVarF, uVar, this) == aVar) {
                    return aVar;
                }
                this.f3529d = 3;
                if (interfaceC0192f.collect(r5, this) == aVar) {
                    return aVar;
                }
            } else {
                U2.z zVarF2 = r5.f();
                L l4 = new L(n4, null);
                int i5 = AbstractC0203q.f3508a;
                p079u2.j jVar = p079u2.j.f11434d;
                S2.a aVar2 = S2.a.f3183d;
                InterfaceC0192f interfaceC0192fG = F.g(F.g(new A.A(new U2.o(l4, zVarF2, jVar, -2, aVar2), new M(2, null), 11)));
                v vVar = new v(interfaceC0192f, r5, this.f3533h, null);
                this.f3529d = 4;
                Object objCollect = F.e(new U2.o(new C0202p(vVar, null), interfaceC0192fG, jVar, -2, aVar2), 0).collect(U2.s.f3644d, this);
                if (objCollect != aVar) {
                    objCollect = yVar;
                }
                if (objCollect != aVar) {
                    objCollect = yVar;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            }
        }
        return yVar;
    }
}
