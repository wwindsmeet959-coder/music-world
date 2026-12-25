package p081v0;

import S2.e;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f11900a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(e eVar, Handler handler) {
        super(handler);
        this.f11900a = eVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3, Uri uri) {
        this.f11900a.l(y.f10150a);
    }
}
