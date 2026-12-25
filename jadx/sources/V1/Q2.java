package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.prefs.UserPrefsStore;

/* JADX INFO: loaded from: classes.dex */
public final class Q2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LibrarySnapshot f4149f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q2(S2 s3, LibrarySnapshot librarySnapshot, p079u2.d dVar) {
        super(2, dVar);
        this.f4148e = s3;
        this.f4149f = librarySnapshot;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new Q2(this.f4148e, this.f4149f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4147d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            UserPrefsStore userPrefsStore = this.f4148e.f4218d;
            this.f4147d = 1;
            if (userPrefsStore.saveLibrary(this.f4149f, this) == aVar) {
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
