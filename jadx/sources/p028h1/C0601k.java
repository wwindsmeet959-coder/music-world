package p028h1;

import D2.e;
import E2.l;
import E2.s;
import E2.w;
import Y2.a;
import w2.c;

/* JADX INFO: renamed from: h1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0601k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f8120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f8121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f8122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P f8123d;

    public C0601k(a aVar, s sVar, w wVar, P p4) {
        this.f8120a = aVar;
        this.f8121b = sVar;
        this.f8122c = wVar;
        this.f8123d = p4;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0039 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:57:? */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00ae, B:38:0x00b6), top: B:53:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C0597g c0597g, c cVar) throws Throwable {
        C0600j c0600j;
        P p4;
        s sVar;
        w wVar;
        a aVar;
        e eVar;
        a aVar2;
        a aVar3;
        P p5;
        Object obj;
        w wVar2;
        a aVar4;
        if (cVar instanceof C0600j) {
            c0600j = (C0600j) cVar;
            int i4 = c0600j.f8119k;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0600j.f8119k = i4 - Integer.MIN_VALUE;
            } else {
                c0600j = new C0600j(this, cVar);
            }
        } else {
            c0600j = new C0600j(this, cVar);
        }
        Object obj2 = c0600j.f8117i;
        p083v2.a aVar5 = p083v2.a.f12117d;
        int i5 = c0600j.f8119k;
        try {
            if (i5 == 0) {
                p064q2.a.e(obj2);
                c0600j.f8112d = c0597g;
                a aVar6 = this.f8120a;
                c0600j.f8113e = aVar6;
                s sVar2 = this.f8121b;
                c0600j.f8114f = sVar2;
                w wVar3 = this.f8122c;
                c0600j.f8115g = wVar3;
                p4 = this.f8123d;
                c0600j.f8116h = p4;
                c0600j.f8119k = 1;
                Y2.c cVar2 = (Y2.c) aVar6;
                if (cVar2.c(null, c0600j) == aVar5) {
                    return aVar5;
                }
                sVar = sVar2;
                wVar = wVar3;
                eVar = c0597g;
                aVar = cVar2;
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = c0600j.f8114f;
                        wVar2 = (w) c0600j.f8113e;
                        aVar2 = (a) c0600j.f8112d;
                        try {
                            p064q2.a.e(obj2);
                            aVar4 = aVar2;
                            wVar2.f881d = obj;
                            wVar = wVar2;
                            aVar2 = aVar4;
                            Object obj3 = wVar.f881d;
                            ((Y2.c) aVar2).e(null);
                            return obj3;
                        } catch (Throwable th) {
                            th = th;
                            ((Y2.c) aVar2).e(null);
                            throw th;
                        }
                    }
                    p5 = (P) c0600j.f8114f;
                    wVar = (w) c0600j.f8113e;
                    aVar3 = (a) c0600j.f8112d;
                    try {
                        p064q2.a.e(obj2);
                        aVar3 = aVar3;
                        if (l.a(obj2, wVar.f881d)) {
                            aVar2 = aVar3;
                        } else {
                            c0600j.f8112d = aVar3;
                            c0600j.f8113e = wVar;
                            c0600j.f8114f = obj2;
                            c0600j.f8119k = 3;
                            if (p5.i(obj2, false, c0600j) == aVar5) {
                                return aVar5;
                            }
                            obj = obj2;
                            wVar2 = wVar;
                            aVar4 = aVar3;
                            wVar2.f881d = obj;
                            wVar = wVar2;
                            aVar2 = aVar4;
                        }
                        Object obj4 = wVar.f881d;
                        ((Y2.c) aVar2).e(null);
                        return obj4;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2 = aVar3;
                        ((Y2.c) aVar2).e(null);
                        throw th;
                    }
                }
                P p6 = c0600j.f8116h;
                wVar = c0600j.f8115g;
                sVar = (s) c0600j.f8114f;
                a aVar7 = (a) c0600j.f8113e;
                e eVar2 = (e) c0600j.f8112d;
                p064q2.a.e(obj2);
                aVar = aVar7;
                p4 = p6;
                eVar = eVar2;
            }
            if (sVar.f877d) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = wVar.f881d;
            c0600j.f8112d = aVar;
            c0600j.f8113e = wVar;
            c0600j.f8114f = p4;
            c0600j.f8115g = null;
            c0600j.f8116h = null;
            c0600j.f8119k = 2;
            Object objInvoke = eVar.invoke(obj5, c0600j);
            if (objInvoke == aVar5) {
                return aVar5;
            }
            aVar3 = aVar;
            obj2 = objInvoke;
            p5 = p4;
            if (l.a(obj2, wVar.f881d)) {
                c0600j.f8112d = aVar3;
                c0600j.f8113e = wVar;
                c0600j.f8114f = obj2;
                c0600j.f8119k = 3;
                if (p5.i(obj2, false, c0600j) == aVar5) {
                    return aVar5;
                }
                obj = obj2;
                wVar2 = wVar;
                aVar4 = aVar3;
                wVar2.f881d = obj;
                wVar = wVar2;
                aVar2 = aVar4;
            } else {
                aVar2 = aVar3;
            }
            Object obj6 = wVar.f881d;
            ((Y2.c) aVar2).e(null);
            return obj6;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            ((Y2.c) aVar2).e(null);
            throw th;
        }
    }
}
