package T1;

import com.ar.music.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class o implements e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f3395a;

    public o(MainActivity mainActivity) {
        this.f3395a = mainActivity;
    }

    @Override // e.b
    public final void a(p008c.l lVar) {
        MainActivity mainActivity = this.f3395a;
        if (mainActivity.f7329z) {
            return;
        }
        mainActivity.f7329z = true;
        r rVar = (r) mainActivity.generatedComponent();
        rVar.getClass();
    }
}
