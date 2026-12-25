package androidx.core.app;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: androidx.core.app.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0377b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f5909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f5910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E[] f5911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f5915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f5916h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0377b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null);
    }

    public final IconCompat a() {
        int i4;
        if (this.f5910b == null && (i4 = this.f5914f) != 0) {
            this.f5910b = IconCompat.d(null, "", i4);
        }
        return this.f5910b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0377b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, E[] eArr, E[] eArr2) {
        this.f5913e = true;
        this.f5910b = iconCompat;
        if (iconCompat != null) {
            int i4 = iconCompat.f5976a;
            if ((i4 == -1 ? p3.l.N(iconCompat.f5977b) : i4) == 2) {
                this.f5914f = iconCompat.e();
            }
        }
        this.f5915g = g.c(charSequence);
        this.f5916h = pendingIntent;
        this.f5909a = bundle;
        this.f5911c = eArr;
        this.f5912d = true;
        this.f5913e = true;
    }
}
