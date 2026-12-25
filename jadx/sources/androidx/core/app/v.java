package androidx.core.app;

import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    CharSequence mBigContentTitle;
    protected g mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public static v constructCompatStyleByName(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                return new n();
            case "androidx.core.app.NotificationCompat$BigPictureStyle":
                return new C0380e();
            case "androidx.core.app.NotificationCompat$CallStyle":
                return new l();
            case "androidx.core.app.NotificationCompat$InboxStyle":
                return new f(1);
            case "androidx.core.app.NotificationCompat$BigTextStyle":
                return new f(0);
            case "androidx.core.app.NotificationCompat$MessagingStyle":
                return new u();
            default:
                return null;
        }
    }

    public static v constructCompatStyleForBundle(Bundle bundle) {
        v vVarConstructCompatStyleByName = constructCompatStyleByName(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
        if (vVarConstructCompatStyleByName != null) {
            return vVarConstructCompatStyleByName;
        }
        if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
            return new u();
        }
        if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
            return new C0380e();
        }
        if (bundle.containsKey("android.bigText")) {
            return new f(0);
        }
        if (bundle.containsKey("android.textLines")) {
            return new f(1);
        }
        if (bundle.containsKey("android.callType")) {
            return new l();
        }
        String string = bundle.getString("android.template");
        if (string == null) {
            return null;
        }
        if (string.equals(Notification.BigPictureStyle.class.getName())) {
            return new C0380e();
        }
        if (string.equals(Notification.BigTextStyle.class.getName())) {
            return new f(0);
        }
        if (string.equals(Notification.InboxStyle.class.getName())) {
            return new f(1);
        }
        if (string.equals(Notification.MessagingStyle.class.getName())) {
            return new u();
        }
        if (string.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
            return new n();
        }
        return null;
    }

    public static v constructStyleForExtras(Bundle bundle) {
        v vVarConstructCompatStyleForBundle = constructCompatStyleForBundle(bundle);
        if (vVarConstructCompatStyleForBundle == null) {
            return null;
        }
        try {
            vVarConstructCompatStyleForBundle.restoreFromCompatExtras(bundle);
            return vVarConstructCompatStyleForBundle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public static v extractStyleFromNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        return constructStyleForExtras(bundle);
    }

    public final Bitmap a(IconCompat iconCompat, int i4, int i5) {
        Object obj;
        Resources resourcesForApplication;
        Context context = this.mBuilder.f5923a;
        if (iconCompat.f5976a == 2 && (obj = iconCompat.f5977b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                } else {
                    String strF = iconCompat.f();
                    if ("android".equals(strF)) {
                        resourcesForApplication = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strF, 8192);
                            resourcesForApplication = applicationInfo != null ? packageManager.getResourcesForApplication(applicationInfo) : null;
                        } catch (PackageManager.NameNotFoundException e4) {
                            Log.e("IconCompat", "Unable to find pkg=" + strF + " for icon", e4);
                        }
                    }
                    int identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                    if (iconCompat.f5980e != identifier) {
                        Log.i("IconCompat", "Id has changed for " + strF + " " + str);
                        iconCompat.f5980e = identifier;
                    }
                }
            }
        }
        Drawable drawableLoadDrawable = iconCompat.h(context).loadDrawable(context);
        int intrinsicWidth = i5 == 0 ? drawableLoadDrawable.getIntrinsicWidth() : i5;
        if (i5 == 0) {
            i5 = drawableLoadDrawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i5, Bitmap.Config.ARGB_8888);
        drawableLoadDrawable.setBounds(0, 0, intrinsicWidth, i5);
        if (i4 != 0) {
            drawableLoadDrawable.mutate().setColorFilter(new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_IN));
        }
        drawableLoadDrawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public abstract void apply(InterfaceC0376a interfaceC0376a);

    public RemoteViews applyStandardTemplate(boolean z3, int i4, boolean z4) {
        boolean z5;
        int i5;
        Resources resources = this.mBuilder.f5923a.getResources();
        RemoteViews remoteViews = new RemoteViews(this.mBuilder.f5923a.getPackageName(), i4);
        this.mBuilder.getClass();
        g gVar = this.mBuilder;
        if (gVar.f5930h != null) {
            remoteViews.setViewVisibility(R.id.icon, 0);
            remoteViews.setImageViewBitmap(R.id.icon, createColoredBitmap(this.mBuilder.f5930h, 0));
            if (z3 && this.mBuilder.f5943u.icon != 0) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_right_icon_size);
                remoteViews.setImageViewBitmap(R.id.right_icon, b(this.mBuilder.f5943u.icon, dimensionPixelSize, dimensionPixelSize - (resources.getDimensionPixelSize(R.dimen.notification_small_icon_background_padding) * 2)));
                remoteViews.setViewVisibility(R.id.right_icon, 0);
            }
        } else if (z3 && gVar.f5943u.icon != 0) {
            remoteViews.setViewVisibility(R.id.icon, 0);
            remoteViews.setImageViewBitmap(R.id.icon, b(this.mBuilder.f5943u.icon, resources.getDimensionPixelSize(R.dimen.notification_large_icon_width) - resources.getDimensionPixelSize(R.dimen.notification_big_circle_margin), resources.getDimensionPixelSize(R.dimen.notification_small_icon_size_as_large)));
        }
        CharSequence charSequence = this.mBuilder.f5927e;
        if (charSequence != null) {
            remoteViews.setTextViewText(R.id.title, charSequence);
        }
        CharSequence charSequence2 = this.mBuilder.f5928f;
        if (charSequence2 != null) {
            remoteViews.setTextViewText(R.id.text, charSequence2);
            z5 = true;
        } else {
            z5 = false;
        }
        this.mBuilder.getClass();
        this.mBuilder.getClass();
        remoteViews.setViewVisibility(R.id.info, 8);
        this.mBuilder.getClass();
        g gVar2 = this.mBuilder;
        if ((gVar2.f5931i ? gVar2.f5943u.when : 0L) != 0) {
            if (gVar2.f5932j) {
                remoteViews.setViewVisibility(R.id.chronometer, 0);
                g gVar3 = this.mBuilder;
                remoteViews.setLong(R.id.chronometer, "setBase", (SystemClock.elapsedRealtime() - System.currentTimeMillis()) + (gVar3.f5931i ? gVar3.f5943u.when : 0L));
                remoteViews.setBoolean(R.id.chronometer, "setStarted", true);
                this.mBuilder.getClass();
            } else {
                remoteViews.setViewVisibility(R.id.time, 0);
                g gVar4 = this.mBuilder;
                remoteViews.setLong(R.id.time, "setTime", gVar4.f5931i ? gVar4.f5943u.when : 0L);
            }
            i5 = 0;
        } else {
            i5 = 8;
        }
        remoteViews.setViewVisibility(R.id.right_side, i5);
        remoteViews.setViewVisibility(R.id.line3, z5 ? 0 : 8);
        return remoteViews;
    }

    public final Bitmap b(int i4, int i5, int i6) {
        Bitmap bitmapA = a(IconCompat.c(this.mBuilder.f5923a, R.drawable.notification_icon_background), 0, i5);
        Canvas canvas = new Canvas(bitmapA);
        Drawable drawableMutate = this.mBuilder.f5923a.getResources().getDrawable(i4).mutate();
        drawableMutate.setFilterBitmap(true);
        int i7 = (i5 - i6) / 2;
        int i8 = i6 + i7;
        drawableMutate.setBounds(i7, i7, i8, i8);
        drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
        drawableMutate.draw(canvas);
        return bitmapA;
    }

    public Notification build() {
        g gVar = this.mBuilder;
        if (gVar != null) {
            return gVar.b();
        }
        return null;
    }

    public void buildIntoRemoteViews(RemoteViews remoteViews, RemoteViews remoteViews2) {
        remoteViews.setViewVisibility(R.id.title, 8);
        remoteViews.setViewVisibility(R.id.text2, 8);
        remoteViews.setViewVisibility(R.id.text, 8);
        remoteViews.removeAllViews(R.id.notification_main_column);
        remoteViews.addView(R.id.notification_main_column, remoteViews2.clone());
        remoteViews.setViewVisibility(R.id.notification_main_column, 0);
        Resources resources = this.mBuilder.f5923a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_top_pad);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_top_pad_large_text);
        float f4 = resources.getConfiguration().fontScale;
        if (f4 < 1.0f) {
            f4 = 1.0f;
        } else if (f4 > 1.3f) {
            f4 = 1.3f;
        }
        float f5 = (f4 - 1.0f) / 0.29999995f;
        remoteViews.setViewPadding(R.id.notification_main_column_container, 0, Math.round((f5 * dimensionPixelSize2) + ((1.0f - f5) * dimensionPixelSize)), 0, 0);
    }

    public void clearCompatExtraKeys(Bundle bundle) {
        bundle.remove("android.summaryText");
        bundle.remove("android.title.big");
        bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Bitmap createColoredBitmap(IconCompat iconCompat, int i4) {
        return a(iconCompat, i4, 0);
    }

    public boolean displayCustomViewInline() {
        return false;
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(InterfaceC0376a interfaceC0376a) {
        return null;
    }

    public RemoteViews makeContentView(InterfaceC0376a interfaceC0376a) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(InterfaceC0376a interfaceC0376a) {
        return null;
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.mSummaryText = bundle.getCharSequence("android.summaryText");
            this.mSummaryTextSet = true;
        }
        this.mBigContentTitle = bundle.getCharSequence("android.title.big");
    }

    public void setBuilder(g gVar) {
        if (this.mBuilder != gVar) {
            this.mBuilder = gVar;
            if (gVar != null) {
                gVar.g(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Bitmap createColoredBitmap(int i4, int i5) {
        return a(IconCompat.c(this.mBuilder.f5923a, i4), i5, 0);
    }
}
