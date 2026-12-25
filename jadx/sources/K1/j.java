package K1;

import P1.k;
import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P1.i f2453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P1.i f2456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q1.g f2457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F1.c f2458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2459g;

    public j(P1.i iVar, ArrayList arrayList, int i4, P1.i iVar2, Q1.g gVar, F1.c cVar, boolean z3) {
        this.f2453a = iVar;
        this.f2454b = arrayList;
        this.f2455c = i4;
        this.f2456d = iVar2;
        this.f2457e = gVar;
        this.f2458f = cVar;
        this.f2459g = z3;
    }

    public final void a(P1.i iVar, h hVar) {
        Context context = iVar.f2832a;
        P1.i iVar2 = this.f2453a;
        if (context != iVar2.f2832a) {
            throw new IllegalStateException(("Interceptor '" + hVar + "' cannot modify the request's context.").toString());
        }
        if (iVar.f2833b == k.f2858a) {
            throw new IllegalStateException(("Interceptor '" + hVar + "' cannot set the request's data to null.").toString());
        }
        if (iVar.f2834c != iVar2.f2834c) {
            throw new IllegalStateException(("Interceptor '" + hVar + "' cannot modify the request's target.").toString());
        }
        if (iVar.f2854w != iVar2.f2854w) {
            throw new IllegalStateException(("Interceptor '" + hVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (iVar.f2855x == iVar2.f2855x) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + hVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(P1.i iVar, w2.c cVar) {
        i iVar2;
        j jVar;
        h hVar;
        if (cVar instanceof i) {
            iVar2 = (i) cVar;
            int i4 = iVar2.f2452h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                iVar2.f2452h = i4 - Integer.MIN_VALUE;
            } else {
                iVar2 = new i(this, cVar);
            }
        } else {
            iVar2 = new i(this, cVar);
        }
        Object objD = iVar2.f2450f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = iVar2.f2452h;
        if (i5 == 0) {
            p064q2.a.e(objD);
            ArrayList arrayList = this.f2454b;
            int i6 = this.f2455c;
            if (i6 > 0) {
                a(iVar, (h) arrayList.get(i6 - 1));
            }
            h hVar2 = (h) arrayList.get(i6);
            j jVar2 = new j(this.f2453a, arrayList, i6 + 1, iVar, this.f2457e, this.f2458f, this.f2459g);
            iVar2.f2448d = this;
            iVar2.f2449e = hVar2;
            iVar2.f2452h = 1;
            objD = hVar2.d(jVar2, iVar2);
            if (objD == aVar) {
                return aVar;
            }
            jVar = this;
            hVar = hVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = iVar2.f2449e;
            jVar = iVar2.f2448d;
            p064q2.a.e(objD);
        }
        P1.j jVar3 = (P1.j) objD;
        jVar.a(jVar3.a(), hVar);
        return jVar3;
    }
}
