package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.UserProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: V1.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0319w2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UserProfile f4997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f5000g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0319w2(S2 s3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f4999f = s3;
        this.f5000g = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0319w2(this.f4999f, this.f5000g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0319w2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        UserProfile userProfile;
        Object value;
        j4 j4Var;
        ArrayList arrayList;
        String str;
        String str2;
        UserProfile userProfile2;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4998e;
        p064q2.y yVar = p064q2.y.f10150a;
        String str3 = this.f5000g;
        S2 s3 = this.f4999f;
        if (i4 != 0) {
            if (i4 == 1) {
                userProfile = this.f4997d;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                userProfile2 = this.f4997d;
                p064q2.a.e(obj);
            }
            s3.Z("Deleted @" + userProfile2.getUsername() + " from this device", "default");
            return yVar;
        }
        p064q2.a.e(obj);
        Iterator it = ((j4) s3.f4227m.getValue()).f4703h.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!E2.l.a(((UserProfile) next).getId(), str3));
        UserProfile userProfile3 = (UserProfile) next;
        if (userProfile3 == null) {
            return yVar;
        }
        this.f4997d = userProfile3;
        this.f4998e = 1;
        if (s3.f4225k.delete(str3, this) == aVar) {
            return aVar;
        }
        userProfile = userProfile3;
        T2.Q q4 = s3.f4227m;
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            List list = j4Var.f4703h;
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!E2.l.a(((UserProfile) obj2).getId(), str3)) {
                    arrayList.add(obj2);
                }
            }
            String id = j4Var.f4704i;
            if (E2.l.a(id, str3)) {
                UserProfile userProfile4 = (UserProfile) p067r2.l.I(arrayList);
                if (userProfile4 != null) {
                    id = userProfile4.getId();
                    str = id;
                } else {
                    str = null;
                }
            } else {
                str = id;
            }
            str2 = str;
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, arrayList, str2, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -385, 65535)));
        this.f4997d = userProfile;
        this.f4998e = 2;
        if (s3.f4218d.saveActiveProfileId(str2, this) == aVar) {
            return aVar;
        }
        userProfile2 = userProfile;
        s3.Z("Deleted @" + userProfile2.getUsername() + " from this device", "default");
        return yVar;
    }
}
