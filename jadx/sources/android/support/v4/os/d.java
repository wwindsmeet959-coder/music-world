package android.support.v4.os;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f5667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f5668f;

    public d(e eVar, int i4, Bundle bundle) {
        this.f5668f = eVar;
        this.f5666d = i4;
        this.f5667e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5668f.onReceiveResult(this.f5666d, this.f5667e);
    }
}
