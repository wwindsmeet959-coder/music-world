package T1;

import F.t;
import V1.RunnableC0235f2;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Q;
import androidx.lifecycle.V;
import com.ar.music.app.MainActivity;
import p008c.z;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class q extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MainActivity f3399f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(MainActivity mainActivity, int i4) {
        super(0);
        this.f3398e = i4;
        this.f3399f = mainActivity;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f3398e) {
            case 0:
                MainActivity mainActivity = this.f3399f;
                return p040k2.a.a(mainActivity, (V) mainActivity.f7162t.getValue());
            case 1:
                return this.f3399f.d();
            case 2:
                return this.f3399f.c();
            case 3:
                MainActivity mainActivity2 = this.f3399f;
                return new Q(mainActivity2.getApplication(), mainActivity2, mainActivity2.getIntent() != null ? mainActivity2.getIntent().getExtras() : null);
            case 4:
                this.f3399f.reportFullyDrawn();
                return y.f10150a;
            case 5:
                MainActivity mainActivity3 = this.f3399f;
                return new p008c.r(mainActivity3.f7151i, new q(mainActivity3, 4));
            default:
                MainActivity mainActivity4 = this.f3399f;
                z zVar = new z(new t(8, mainActivity4));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (E2.l.a(Looper.myLooper(), Looper.getMainLooper())) {
                        mainActivity4.f7146d.a(new p008c.f(zVar, mainActivity4));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0235f2(mainActivity4, zVar, 9));
                    }
                }
                return zVar;
        }
    }
}
