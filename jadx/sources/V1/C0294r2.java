package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.PlaylistDao;
import com.ar.music.app.data.db.PlaylistEntity;

/* JADX INFO: renamed from: V1.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0294r2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ UserPlaylist f4890f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294r2(S2 s3, UserPlaylist userPlaylist, p079u2.d dVar) {
        super(2, dVar);
        this.f4889e = s3;
        this.f4890f = userPlaylist;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0294r2(this.f4889e, this.f4890f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0294r2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4888d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            PlaylistDao playlistDao = this.f4889e.f4220f;
            PlaylistEntity entity = DbKt.toEntity(this.f4890f);
            this.f4888d = 1;
            if (playlistDao.upsert(entity, this) == aVar) {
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
