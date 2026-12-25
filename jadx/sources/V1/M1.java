package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final class M1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f4056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4058f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(j4 j4Var, S2 s3, Track track, p079u2.d dVar) {
        super(2, dVar);
        this.f4056d = j4Var;
        this.f4057e = s3;
        this.f4058f = track;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new M1(this.f4056d, this.f4057e, this.f4058f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        M1 m4 = (M1) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        m4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        j4 j4Var = this.f4056d;
        if (j4Var.f4710o || j4Var.f4712q) {
            this.f4057e.p(this.f4058f);
        }
        return p064q2.y.f10150a;
    }
}
