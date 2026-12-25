package p008c;

import D2.a;
import D2.c;
import E2.l;
import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f7179a = new w();

    public final OnBackInvokedCallback a(c cVar, c cVar2, a aVar, a aVar2) {
        l.e("onBackStarted", cVar);
        l.e("onBackProgressed", cVar2);
        l.e("onBackInvoked", aVar);
        l.e("onBackCancelled", aVar2);
        return new v(cVar, cVar2, aVar, aVar2);
    }
}
