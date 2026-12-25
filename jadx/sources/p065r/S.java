package p065r;

import D2.e;
import p054o0.A;
import p064q2.y;
import p079u2.d;
import p079u2.i;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class S extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f10304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f10305h;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public S(i iVar, e eVar, d dVar) {
        super(2, dVar);
        this.f10304g = iVar;
        this.f10305h = (h) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.h] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        S s3 = new S(this.f10304g, this.f10305h, dVar);
        s3.f10303f = obj;
        return s3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0009 */
    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, o0.A] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o0.A] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [D2.e, w2.h] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r8.f10302e
            u2.i r2 = r8.f10304g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f10303f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f10303f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f10303f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            p064q2.a.e(r9)
            java.lang.Object r9 = r8.f10303f
            o0.A r9 = (p054o0.A) r9
        L3b:
            boolean r1 = Q2.AbstractC0180y.o(r2)
            if (r1 == 0) goto L70
            w2.h r1 = r8.f10305h     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f10303f = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f10302e = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f10303f = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f10302e = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = p018f.b.c(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = Q2.AbstractC0180y.o(r2)
            if (r6 == 0) goto L6f
            r8.f10303f = r1
            r8.f10302e = r3
            java.lang.Object r9 = p018f.b.c(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            q2.y r9 = p064q2.y.f10150a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.S.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
