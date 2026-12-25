package F1;

import Q2.InterfaceC0178w;
import android.graphics.Bitmap;
import java.util.ArrayList;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P1.i f1032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f1033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q1.g f1034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f1035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bitmap f1036i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(P1.i iVar, l lVar, Q1.g gVar, c cVar, Bitmap bitmap, p079u2.d dVar) {
        super(2, dVar);
        this.f1032e = iVar;
        this.f1033f = lVar;
        this.f1034g = gVar;
        this.f1035h = cVar;
        this.f1036i = bitmap;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new j(this.f1032e, this.f1033f, this.f1034g, this.f1035h, this.f1036i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1031d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ArrayList arrayList = this.f1033f.f1045h;
            boolean z3 = this.f1036i != null;
            P1.i iVar = this.f1032e;
            K1.j jVar = new K1.j(iVar, arrayList, 0, iVar, this.f1034g, this.f1035h, z3);
            this.f1031d = 1;
            obj = jVar.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return obj;
    }
}
