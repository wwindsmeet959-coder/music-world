package p081v0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11841a;

    public W(Context context) {
        this.f11841a = context;
    }

    public final void a(String str) {
        try {
            this.f11841a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e4) {
            throw new IllegalArgumentException("Can't open " + str + '.', e4);
        }
    }
}
