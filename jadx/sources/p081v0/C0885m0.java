package p081v0;

import D2.e;
import Q2.InterfaceC0178w;
import S2.c;
import S2.s;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: v0.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0885m0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f11959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f11960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2.e f11962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0885m0(S2.e eVar, d dVar) {
        super(2, dVar);
        this.f11962g = eVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0885m0(this.f11962g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0885m0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0062 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: S2.e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: S2.e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: S2.e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: S2.e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: S2.e */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0034, B:19:0x003c, B:20:0x004a, B:28:0x0061, B:14:0x0027, B:30:0x0064, B:31:0x0068, B:32:0x0069, B:13:0x0021, B:21:0x004b, B:23:0x0057), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x004b, B:23:0x0057), top: B:48:0x004b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0034, B:19:0x003c, B:20:0x004a, B:28:0x0061, B:14:0x0027, B:30:0x0064, B:31:0x0068, B:32:0x0069, B:13:0x0021, B:21:0x004b, B:23:0x0057), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0031 -> B:17:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r7.f11961f
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            S2.c r1 = r7.f11960e
            S2.s r4 = r7.f11959d
            p064q2.a.e(r8)     // Catch: java.lang.Throwable -> L12
            goto L34
        L12:
            r8 = move-exception
            goto L70
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            p064q2.a.e(r8)
            S2.e r4 = r7.f11962g
            S2.c r8 = new S2.c     // Catch: java.lang.Throwable -> L12
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L27:
            r7.f11959d = r4     // Catch: java.lang.Throwable -> L12
            r7.f11960e = r1     // Catch: java.lang.Throwable -> L12
            r7.f11961f = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L34
            return r0
        L34:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L6a
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            q2.y r8 = (p064q2.y) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = p081v0.AbstractC0887n0.f11964b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = T.p.f3300b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = T.p.f3307i     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5f
            T.c r6 = (T.C0184c) r6     // Catch: java.lang.Throwable -> L5f
            l.D r6 = r6.f3261h     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L61
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5f
            if (r6 != r3) goto L61
            r5 = r3
            goto L61
        L5f:
            r0 = move-exception
            goto L68
        L61:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L27
            T.p.a()     // Catch: java.lang.Throwable -> L12
            goto L27
        L68:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L6a:
            r4.b(r2)
            q2.y r8 = p064q2.y.f10150a
            return r8
        L70:
            throw r8     // Catch: java.lang.Throwable -> L71
        L71:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L79
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L79:
            if (r2 != 0) goto L85
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            r2.<init>(r1)
            r2.initCause(r8)
        L85:
            r4.b(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p081v0.C0885m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
