package V1;

import Q2.InterfaceC0178w;
import android.net.Uri;
import com.ar.music.app.data.ProfileRepository;

/* JADX INFO: loaded from: classes.dex */
public final class L2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Uri f4029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3 f4030g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L2(S2 s3, Uri uri, C3 c4, p079u2.d dVar) {
        super(2, dVar);
        this.f4028e = s3;
        this.f4029f = uri;
        this.f4030g = c4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new L2(this.f4028e, this.f4029f, this.f4030g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((L2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4027d;
        S2 s3 = this.f4028e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ProfileRepository profileRepository = s3.f4225k;
            this.f4027d = 1;
            obj = profileRepository.stageAvatar(this.f4029f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        String str = (String) obj;
        this.f4030g.invoke(str);
        if (str == null) {
            s3.Z("Could not read that image. Try another picture.", "warning");
        }
        return p064q2.y.f10150a;
    }
}
