package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final class O1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S2 f4090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O1(S2 s3, Track track, p079u2.d dVar) {
        super(2, dVar);
        this.f4090d = s3;
        this.f4091e = track;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new O1(this.f4090d, this.f4091e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        O1 o4 = (O1) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        o4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        this.f4090d.p(this.f4091e);
        return p064q2.y.f10150a;
    }
}
