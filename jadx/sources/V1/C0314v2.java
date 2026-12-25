package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.db.PlaylistDao;

/* JADX INFO: renamed from: V1.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0314v2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314v2(S2 s3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f4975e = s3;
        this.f4976f = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0314v2(this.f4975e, this.f4976f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0314v2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4974d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            PlaylistDao playlistDao = this.f4975e.f4220f;
            this.f4974d = 1;
            if (playlistDao.delete(this.f4976f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
