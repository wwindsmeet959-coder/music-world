package com.google.common.util.concurrent;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7384d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.common.util.concurrent.H.<clinit>():void] */
    public /* synthetic */ y(int i4) {
        this.f7384d = i4;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7384d) {
            case 0:
                return;
            default:
                try {
                    int i4 = Z0.d.f5370a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (p047m1.h.c()) {
                        p047m1.h.a().d();
                        break;
                    }
                    return;
                } finally {
                    int i5 = Z0.d.f5370a;
                    Trace.endSection();
                }
        }
    }
}
