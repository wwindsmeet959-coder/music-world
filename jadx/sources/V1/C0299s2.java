package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.remote.ArApi;

/* JADX INFO: renamed from: V1.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0299s2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0299s2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4904e = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0299s2(this.f4904e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0299s2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objHealth;
        Object value;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4903d;
        S2 s3 = this.f4904e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ArApi arApi = s3.f4217c;
            this.f4903d = 1;
            objHealth = arApi.health(this);
            if (objHealth == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            objHealth = obj;
        }
        Boolean bool = (Boolean) objHealth;
        bool.booleanValue();
        T2.Q q4 = s3.f4227m;
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, bool, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -536870913, 65535)));
        return p064q2.y.f10150a;
    }
}
