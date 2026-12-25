package p028h1;

import D2.c;
import D2.e;
import E2.s;
import E2.w;
import Y2.a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0602l extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f8125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Iterator f8128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f8131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0603m f8132l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0602l(P p4, C0603m c0603m, d dVar) {
        super(1, dVar);
        this.f8131k = p4;
        this.f8132l = c0603m;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new C0602l(this.f8131k, this.f8132l, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((C0602l) create((d) obj)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x009f->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVarA;
        s sVar;
        w wVar;
        w wVar2;
        Iterator it;
        a aVar;
        s sVar2;
        w wVar3;
        C0601k c0601k;
        Y2.c cVar;
        w wVar4;
        s sVar3;
        e eVar;
        a aVar2;
        Object obj2;
        int iHashCode;
        Integer numA;
        int i4;
        p083v2.a aVar3 = p083v2.a.f12117d;
        int i5 = this.f8130j;
        C0603m c0603m = this.f8132l;
        P p4 = this.f8131k;
        if (i5 != 0) {
            if (i5 == 1) {
                wVar = (w) this.f8127g;
                wVar2 = (w) this.f8126f;
                sVar = (s) this.f8125e;
                aVarA = (a) this.f8124d;
                p064q2.a.e(obj);
            } else if (i5 == 2) {
                it = this.f8128h;
                c0601k = (C0601k) this.f8127g;
                wVar3 = (w) this.f8126f;
                sVar2 = (s) this.f8125e;
                aVar = (a) this.f8124d;
                p064q2.a.e(obj);
                while (it.hasNext()) {
                    eVar = (e) it.next();
                    this.f8124d = aVar;
                    this.f8125e = sVar2;
                    this.f8126f = wVar3;
                    this.f8127g = c0601k;
                    this.f8128h = it;
                    this.f8130j = 2;
                    if (eVar.invoke(c0601k, this) == aVar3) {
                        return aVar3;
                    }
                }
                wVar2 = wVar3;
                sVar = sVar2;
                aVarA = aVar;
                c0603m.f8135f = null;
                this.f8124d = sVar;
                this.f8125e = wVar2;
                this.f8126f = aVarA;
                this.f8127g = null;
                this.f8128h = null;
                this.f8130j = 3;
                cVar = (Y2.c) aVarA;
                if (cVar.c(null, this) == aVar3) {
                    return aVar3;
                }
                wVar4 = wVar2;
                sVar3 = sVar;
                aVar2 = cVar;
                sVar3.f877d = true;
                ((Y2.c) aVar2).e(null);
                obj2 = wVar4.f881d;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                Z zF = p4.f();
                this.f8124d = obj2;
                this.f8125e = null;
                this.f8126f = null;
                this.f8129i = iHashCode;
                this.f8130j = 4;
                numA = zF.a();
                if (numA == aVar3) {
                    return aVar3;
                }
                i4 = iHashCode;
                obj = numA;
            } else if (i5 == 3) {
                a aVar4 = (a) this.f8126f;
                wVar4 = (w) this.f8125e;
                sVar3 = (s) this.f8124d;
                p064q2.a.e(obj);
                aVar2 = aVar4;
                try {
                    sVar3.f877d = true;
                    ((Y2.c) aVar2).e(null);
                    obj2 = wVar4.f881d;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    Z zF2 = p4.f();
                    this.f8124d = obj2;
                    this.f8125e = null;
                    this.f8126f = null;
                    this.f8129i = iHashCode;
                    this.f8130j = 4;
                    numA = zF2.a();
                    if (numA == aVar3) {
                        return aVar3;
                    }
                    i4 = iHashCode;
                    obj = numA;
                } catch (Throwable th) {
                    ((Y2.c) aVar2).e(null);
                    throw th;
                }
            } else {
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = this.f8129i;
                obj2 = this.f8124d;
                p064q2.a.e(obj);
            }
            return new C0593c(obj2, i4, ((Number) obj).intValue());
        }
        p064q2.a.e(obj);
        aVarA = Y2.d.a();
        sVar = new s();
        wVar = new w();
        this.f8124d = aVarA;
        this.f8125e = sVar;
        this.f8126f = wVar;
        this.f8127g = wVar;
        this.f8130j = 1;
        obj = P.e(p4, true, this);
        if (obj == aVar3) {
            return aVar3;
        }
        wVar2 = wVar;
        wVar.f881d = ((C0593c) obj).f8088b;
        C0601k c0601k2 = new C0601k(aVarA, sVar, wVar2, p4);
        List list = (List) c0603m.f8135f;
        if (list != null) {
            it = list.iterator();
            aVar = aVarA;
            sVar2 = sVar;
            wVar3 = wVar2;
            c0601k = c0601k2;
            while (it.hasNext()) {
                eVar = (e) it.next();
                this.f8124d = aVar;
                this.f8125e = sVar2;
                this.f8126f = wVar3;
                this.f8127g = c0601k;
                this.f8128h = it;
                this.f8130j = 2;
                if (eVar.invoke(c0601k, this) == aVar3) {
                    return aVar3;
                }
            }
            wVar2 = wVar3;
            sVar = sVar2;
            aVarA = aVar;
        }
        c0603m.f8135f = null;
        this.f8124d = sVar;
        this.f8125e = wVar2;
        this.f8126f = aVarA;
        this.f8127g = null;
        this.f8128h = null;
        this.f8130j = 3;
        cVar = (Y2.c) aVarA;
        if (cVar.c(null, this) == aVar3) {
            return aVar3;
        }
        wVar4 = wVar2;
        sVar3 = sVar;
        aVar2 = cVar;
        sVar3.f877d = true;
        ((Y2.c) aVar2).e(null);
        obj2 = wVar4.f881d;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        Z zF3 = p4.f();
        this.f8124d = obj2;
        this.f8125e = null;
        this.f8126f = null;
        this.f8129i = iHashCode;
        this.f8130j = 4;
        numA = zF3.a();
        if (numA == aVar3) {
            return aVar3;
        }
        i4 = iHashCode;
        obj = numA;
        return new C0593c(obj2, i4, ((Number) obj).intValue());
    }
}
