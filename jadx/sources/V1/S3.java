package V1;

import J.InterfaceC0102c0;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class S3 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S3(String str, S2 s3, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f4242e = str;
        this.f4243f = s3;
        this.f4244g = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new S3(this.f4242e, this.f4243f, this.f4244g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S3) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4241d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            if (this.f4242e.length() < 2) {
                return yVar;
            }
            this.f4241d = 1;
            if (AbstractC0180y.f(380L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        S2 s3 = this.f4243f;
        String str = ((j4) ((T2.Q) s3.f4228n.f3400d).getValue()).f4692S.f4353a;
        List list = V3.f4327a;
        InterfaceC0102c0 interfaceC0102c0 = this.f4244g;
        if (!E2.l.a(str, (String) interfaceC0102c0.getValue())) {
            s3.R((String) interfaceC0102c0.getValue());
        }
        return yVar;
    }
}
