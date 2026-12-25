package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.ProfileRepository;
import com.ar.music.app.data.UserProfile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class G2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3875f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G2(S2 s3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f3874e = s3;
        this.f3875f = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new G2(this.f3874e, this.f3875f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objReset;
        Object value;
        j4 j4Var;
        ArrayList arrayList;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3873d;
        String str = this.f3875f;
        S2 s3 = this.f3874e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ProfileRepository profileRepository = s3.f4225k;
            this.f3873d = 1;
            objReset = profileRepository.reset(str, this);
            if (objReset == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            objReset = obj;
        }
        UserProfile userProfile = (UserProfile) objReset;
        p064q2.y yVar = p064q2.y.f10150a;
        if (userProfile == null) {
            return yVar;
        }
        T2.Q q4 = s3.f4227m;
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            List<UserProfile> list = j4Var.f4703h;
            arrayList = new ArrayList(p067r2.n.y(list, 10));
            for (UserProfile userProfile2 : list) {
                if (E2.l.a(userProfile2.getId(), str)) {
                    userProfile2 = userProfile;
                }
                arrayList.add(userProfile2);
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, arrayList, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -129, 65535)));
        s3.Z("Profile reset to defaults", "default");
        return yVar;
    }
}
