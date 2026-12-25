package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.PlaybackSnapshot;
import com.ar.music.app.data.prefs.UserPrefsStore;

/* JADX INFO: loaded from: classes.dex */
public final class B2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlaybackSnapshot f3745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2(S2 s3, PlaybackSnapshot playbackSnapshot, p079u2.d dVar) {
        super(2, dVar);
        this.f3744e = s3;
        this.f3745f = playbackSnapshot;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new B2(this.f3744e, this.f3745f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3743d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            UserPrefsStore userPrefsStore = this.f3744e.f4218d;
            this.f3743d = 1;
            if (userPrefsStore.savePlayback(this.f3745f, this) == aVar) {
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
