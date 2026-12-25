package p072t;

import D2.c;
import E2.m;
import L.d;
import V.o;
import p064q2.y;
import p069s0.I;

/* JADX INFO: loaded from: classes.dex */
public final class H extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f10759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(int i4, d dVar) {
        super(1);
        this.f10758e = i4;
        this.f10759f = dVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f10758e) {
            case 0:
                d dVar = this.f10759f;
                int i4 = dVar.f2478f;
                if (i4 > 0) {
                    Object[] objArr = dVar.f2476d;
                    int i5 = 0;
                    do {
                        ((I) objArr[i5]).m();
                        i5++;
                    } while (i5 < i4);
                }
                return y.f10150a;
            default:
                this.f10759f.c((o) obj);
                return Boolean.TRUE;
        }
    }
}
