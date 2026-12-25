package p065r;

import D2.c;
import D2.e;
import E2.w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class M extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f10271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f10274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10275h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(w wVar, C0727n0 c0727n0, d dVar) {
        super(2, dVar);
        this.f10274g = wVar;
        this.f10275h = c0727n0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        M m4 = new M(this.f10274g, this.f10275h, dVar);
        m4.f10273f = obj;
        return m4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((c) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c cVar;
        w wVar;
        Object obj2;
        AbstractC0741v abstractC0741v;
        a aVar = a.f12117d;
        int i4 = this.f10272e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            cVar = (c) this.f10273f;
            wVar = this.f10274g;
            obj2 = wVar.f881d;
            if (!(obj2 instanceof C0739u) || (obj2 instanceof r)) {
                return y.f10150a;
            }
            abstractC0741v = null;
            C0735s c0735s = obj2 instanceof C0735s ? (C0735s) obj2 : null;
            if (c0735s != null) {
                cVar.invoke(c0735s);
            }
            S2.e eVar = this.f10275h.f10461w;
            if (eVar != null) {
                this.f10273f = cVar;
                this.f10271d = wVar;
                this.f10272e = 1;
                obj = eVar.a(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            wVar.f881d = abstractC0741v;
            wVar = this.f10274g;
            obj2 = wVar.f881d;
            if (obj2 instanceof C0739u) {
            }
            return y.f10150a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wVar = this.f10271d;
        cVar = (c) this.f10273f;
        p064q2.a.e(obj);
        abstractC0741v = (AbstractC0741v) obj;
        wVar.f881d = abstractC0741v;
        wVar = this.f10274g;
        obj2 = wVar.f881d;
        if (obj2 instanceof C0739u) {
        }
        return y.f10150a;
    }
}
