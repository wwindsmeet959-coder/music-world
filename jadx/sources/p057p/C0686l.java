package p057p;

import D2.e;
import p054o0.A;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: renamed from: p.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0686l extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0688n f9904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0686l(C0688n c0688n, d dVar) {
        super(2, dVar);
        this.f9904g = c0688n;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0686l c0686l = new C0686l(this.f9904g, dVar);
        c0686l.f9903f = obj;
        return c0686l;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0686l) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:17:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r12.f9902e
            r2 = 2
            r3 = 1
            p.n r4 = r12.f9904g
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r12.f9903f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r13)
            goto L5a
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1e:
            java.lang.Object r1 = r12.f9903f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r13)
            goto L39
        L26:
            p064q2.a.e(r13)
            java.lang.Object r13 = r12.f9903f
            r1 = r13
            o0.A r1 = (p054o0.A) r1
            r12.f9903f = r1
            r12.f9902e = r3
            java.lang.Object r13 = p065r.V0.c(r1, r12, r2)
            if (r13 != r0) goto L39
            return r0
        L39:
            o0.s r13 = (p054o0.s) r13
            long r5 = r13.f9488a
            o0.r r3 = new o0.r
            r3.<init>(r5)
            r4.f9926j = r3
            b0.c r3 = new b0.c
            long r5 = r13.f9490c
            r3.<init>(r5)
            r4.f9920d = r3
        L4d:
            r12.f9903f = r1
            r12.f9902e = r2
            o0.j r13 = p054o0.j.f9474e
            java.lang.Object r13 = r1.c(r13, r12)
            if (r13 != r0) goto L5a
            return r0
        L5a:
            o0.i r13 = (p054o0.i) r13
            java.lang.Object r13 = r13.f9470a
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = r13.size()
            r3.<init>(r5)
            int r5 = r13.size()
            r6 = 0
            r7 = r6
        L6d:
            if (r7 >= r5) goto L80
            java.lang.Object r8 = r13.get(r7)
            r9 = r8
            o0.s r9 = (p054o0.s) r9
            boolean r9 = r9.f9491d
            if (r9 == 0) goto L7d
            r3.add(r8)
        L7d:
            int r7 = r7 + 1
            goto L6d
        L80:
            int r13 = r3.size()
        L84:
            r5 = 0
            if (r6 >= r13) goto L9e
            java.lang.Object r7 = r3.get(r6)
            r8 = r7
            o0.s r8 = (p054o0.s) r8
            long r8 = r8.f9488a
            o0.r r10 = r4.f9926j
            if (r10 != 0) goto L95
            goto L9b
        L95:
            long r10 = r10.f9487a
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L9f
        L9b:
            int r6 = r6 + 1
            goto L84
        L9e:
            r7 = r5
        L9f:
            o0.s r7 = (p054o0.s) r7
            if (r7 != 0) goto Laa
            java.lang.Object r13 = p067r2.l.I(r3)
            r7 = r13
            o0.s r7 = (p054o0.s) r7
        Laa:
            if (r7 == 0) goto Lbe
            o0.r r13 = new o0.r
            long r8 = r7.f9488a
            r13.<init>(r8)
            r4.f9926j = r13
            b0.c r13 = new b0.c
            long r6 = r7.f9490c
            r13.<init>(r6)
            r4.f9920d = r13
        Lbe:
            boolean r13 = r3.isEmpty()
            if (r13 == 0) goto L4d
            r4.f9926j = r5
            q2.y r13 = p064q2.y.f10150a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p057p.C0686l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
