package T2;

/* JADX INFO: loaded from: classes.dex */
public final class v extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0192f f3526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U2.b f3527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3528h;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T2.x */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v(InterfaceC0192f interfaceC0192f, x xVar, Object obj, p079u2.d dVar) {
        super(2, dVar);
        this.f3526f = interfaceC0192f;
        this.f3527g = (U2.b) xVar;
        this.f3528h = obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T2.x, U2.b] */
    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        v vVar = new v(this.f3526f, this.f3527g, this.f3528h, dVar);
        vVar.f3525e = obj;
        return vVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((H) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: T2.f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T2.g, T2.x, U2.b] */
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
        int i4 = this.f3524d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            int iOrdinal = ((H) this.f3525e).ordinal();
            ?? r4 = this.f3527g;
            if (iOrdinal == 0) {
                this.f3524d = 1;
                if (this.f3526f.collect(r4, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new B1.c();
                }
                V2.u uVar = F.f3420a;
                Object obj2 = this.f3528h;
                if (obj2 == uVar) {
                    r4.g();
                } else {
                    r4.j(obj2);
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
