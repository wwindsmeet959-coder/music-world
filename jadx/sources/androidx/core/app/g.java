package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.ar.music.app.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5923a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f5927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f5928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f5929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f5930h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f5933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bundle f5938p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f5940r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f5942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Notification f5943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f5944v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5924b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5925c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5926d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5931i = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5939q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5941s = 0;

    public g(Context context, String str) {
        Notification notification = new Notification();
        this.f5943u = notification;
        this.f5923a = context;
        this.f5940r = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5944v = new ArrayList();
        this.f5942t = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(C0377b c0377b) {
        if (c0377b != null) {
            this.f5924b.add(c0377b);
        }
    }

    public final Notification b() {
        Bundle bundle;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        x xVar = new x(this);
        g gVar = xVar.f5968c;
        v vVar = gVar.f5933k;
        if (vVar != null) {
            vVar.apply(xVar);
        }
        RemoteViews remoteViewsMakeContentView = vVar != null ? vVar.makeContentView(xVar) : null;
        Notification notificationBuild = xVar.f5967b.build();
        if (remoteViewsMakeContentView != null) {
            notificationBuild.contentView = remoteViewsMakeContentView;
        }
        if (vVar != null && (remoteViewsMakeBigContentView = vVar.makeBigContentView(xVar)) != null) {
            notificationBuild.bigContentView = remoteViewsMakeBigContentView;
        }
        if (vVar != null && (remoteViewsMakeHeadsUpContentView = gVar.f5933k.makeHeadsUpContentView(xVar)) != null) {
            notificationBuild.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (vVar != null && (bundle = notificationBuild.extras) != null) {
            vVar.addCompatExtras(bundle);
        }
        return notificationBuild;
    }

    public final void d(CharSequence charSequence) {
        this.f5927e = c(charSequence);
    }

    public final void e(int i4, boolean z3) {
        Notification notification = this.f5943u;
        if (z3) {
            notification.flags = i4 | notification.flags;
        } else {
            notification.flags = (~i4) & notification.flags;
        }
    }

    public final void f(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f5923a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f5975k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f5977b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f5930h = iconCompat;
    }

    public final void g(v vVar) {
        if (this.f5933k != vVar) {
            this.f5933k = vVar;
            if (vVar != null) {
                vVar.setBuilder(this);
            }
        }
    }
}
