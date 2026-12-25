package androidx.compose.foundation.layout;

import V.g;
import V.p;
import p072t.Q;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class HorizontalAlignElement extends S {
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null) == null) {
            return false;
        }
        g gVar = V.b.f3674q;
        return gVar.equals(gVar);
    }

    @Override // p077u0.S
    public final p f() {
        Q q4 = new Q();
        q4.f10802q = V.b.f3674q;
        return q4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((Q) pVar).f10802q = V.b.f3674q;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f);
    }
}
