package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.ProfileDraft;
import com.ar.music.app.data.ProfileRepository;
import com.ar.music.app.data.ProfileSaveResult;
import com.ar.music.app.data.UserProfile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProfileSaveResult f3899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public UserProfile f3900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f3902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ProfileDraft f3903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C3 f3904i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H2(S2 s3, ProfileDraft profileDraft, C3 c4, p079u2.d dVar) {
        super(2, dVar);
        this.f3902g = s3;
        this.f3903h = profileDraft;
        this.f3904i = c4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new H2(this.f3902g, this.f3903h, this.f3904i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objSave;
        ProfileSaveResult profileSaveResult;
        UserProfile profile;
        Object value;
        j4 j4Var;
        List listT;
        String id;
        UserProfile userProfile;
        String strY;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3901f;
        ProfileDraft profileDraft = this.f3903h;
        S2 s3 = this.f3902g;
        if (i4 != 0) {
            if (i4 == 1) {
                p064q2.a.e(obj);
                objSave = obj;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                userProfile = this.f3900e;
                profileSaveResult = this.f3899d;
                p064q2.a.e(obj);
            }
            profile = userProfile;
            if (profileDraft.getId() == null) {
                strY = B.j.y("Profile created · @", profile.getUsername());
            } else {
                strY = "Profile saved";
            }
            s3.Z(strY, "success");
            this.f3904i.invoke(profileSaveResult);
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        ProfileRepository profileRepository = s3.f4225k;
        this.f3901f = 1;
        objSave = profileRepository.save(profileDraft, this);
        if (objSave == aVar) {
            return aVar;
        }
        profileSaveResult = (ProfileSaveResult) objSave;
        if (profileSaveResult.getOk() && profileSaveResult.getProfile() != null) {
            profile = profileSaveResult.getProfile();
            T2.Q q4 = s3.f4227m;
            do {
                value = q4.getValue();
                j4Var = (j4) value;
                List list = j4Var.f4703h;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!E2.l.a(((UserProfile) obj2).getId(), profile.getId())) {
                        arrayList.add(obj2);
                    }
                }
                listT = p067r2.l.T(p067r2.l.R(arrayList, profile), new C0244h1(6));
                if (profileDraft.getId() == null || (id = j4Var.f4704i) == null) {
                    id = profile.getId();
                }
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, listT, id, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -385, 65535)));
            if (profileDraft.getId() == null) {
                String id2 = profile.getId();
                this.f3899d = profileSaveResult;
                this.f3900e = profile;
                this.f3901f = 2;
                if (s3.f4218d.saveActiveProfileId(id2, this) == aVar) {
                    return aVar;
                }
                userProfile = profile;
                profile = userProfile;
            }
            if (profileDraft.getId() == null) {
                strY = B.j.y("Profile created · @", profile.getUsername());
            } else {
                strY = "Profile saved";
            }
            s3.Z(strY, "success");
        }
        this.f3904i.invoke(profileSaveResult);
        return p064q2.y.f10150a;
    }
}
