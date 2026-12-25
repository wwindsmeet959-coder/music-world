package V1;

import J.InterfaceC0102c0;
import Q2.AbstractC0180y;
import android.net.Uri;
import com.ar.music.app.data.ProfileSaveResult;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3770h;

    public /* synthetic */ C3(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f3766d = i4;
        this.f3767e = obj;
        this.f3768f = obj2;
        this.f3769g = obj3;
        this.f3770h = obj4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3766d) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f3769g;
                    InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) this.f3770h;
                    S2 s3 = (S2) this.f3767e;
                    C3 c4 = new C3(s3, (InterfaceC0102c0) this.f3768f, interfaceC0102c0, interfaceC0102c1, 1);
                    s3.getClass();
                    AbstractC0180y.q(androidx.lifecycle.N.h(s3), null, null, new L2(s3, uri, c4, null), 3);
                }
                break;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) this.f3768f;
                    if (((String) interfaceC0102c2.getValue()) != null) {
                        ((S2) this.f3767e).f4225k.discardStaged((String) interfaceC0102c2.getValue());
                    }
                    interfaceC0102c2.setValue(str);
                    ((InterfaceC0102c0) this.f3769g).setValue(Boolean.FALSE);
                    ((InterfaceC0102c0) this.f3770h).setValue(null);
                }
                break;
            case 2:
                ProfileSaveResult profileSaveResult = (ProfileSaveResult) obj;
                E2.l.e("result", profileSaveResult);
                ((InterfaceC0102c0) this.f3768f).setValue(Boolean.FALSE);
                if (profileSaveResult.getOk()) {
                    ((InterfaceC0102c0) this.f3769g).setValue(Boolean.TRUE);
                    ((S2) this.f3767e).n();
                } else {
                    String error = profileSaveResult.getError();
                    if (error == null) {
                        error = "Could not save this profile. Try again.";
                    }
                    ((InterfaceC0102c0) this.f3770h).setValue(error);
                }
                break;
            default:
                p015e0.d dVar = (p015e0.d) obj;
                E2.l.e("$this$onDrawBehind", dVar);
                p015e0.d.b0(dVar, (p009c0.C) this.f3767e, 0L, 0L, 0.0f, null, 126);
                p015e0.d.b0(dVar, (p009c0.J) this.f3768f, 0L, dVar.b(), 0.0f, null, 122);
                p015e0.d.b0(dVar, (p009c0.J) this.f3769g, 0L, dVar.b(), 0.0f, null, 122);
                p015e0.d.b0(dVar, (p009c0.J) this.f3770h, 0L, dVar.b(), 0.0f, null, 122);
                break;
        }
        return p064q2.y.f10150a;
    }
}
