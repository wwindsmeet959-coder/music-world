package androidx.core.app;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: androidx.core.app.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0380e extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IconCompat f5917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f5918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5920d;

    public static IconCompat c(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.b((Icon) parcelable);
        }
        if (!(parcelable instanceof Bitmap)) {
            return null;
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f5977b = (Bitmap) parcelable;
        return iconCompat;
    }

    @Override // androidx.core.app.v
    public final void apply(InterfaceC0376a interfaceC0376a) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(((x) interfaceC0376a).f5967b).setBigContentTitle(this.mBigContentTitle);
        IconCompat iconCompat = this.f5917a;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC0379d.a(bigContentTitle, iconCompat.h(((x) interfaceC0376a).f5966a));
            } else {
                int iN = iconCompat.f5976a;
                if (iN == -1) {
                    iN = p3.l.N(iconCompat.f5977b);
                }
                if (iN == 1) {
                    IconCompat iconCompat2 = this.f5917a;
                    int i4 = iconCompat2.f5976a;
                    if (i4 == -1) {
                        Object obj = iconCompat2.f5977b;
                        bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i4 == 1) {
                        bitmap = (Bitmap) iconCompat2.f5977b;
                    } else {
                        if (i4 != 5) {
                            throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                        }
                        Bitmap bitmap2 = (Bitmap) iconCompat2.f5977b;
                        int iMin = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Paint paint = new Paint(3);
                        float f4 = iMin;
                        float f5 = 0.5f * f4;
                        float f6 = 0.9166667f * f5;
                        float f7 = 0.010416667f * f4;
                        paint.setColor(0);
                        paint.setShadowLayer(f7, 0.0f, f4 * 0.020833334f, 1023410176);
                        canvas.drawCircle(f5, f5, f6, paint);
                        paint.setShadowLayer(f7, 0.0f, 0.0f, 503316480);
                        canvas.drawCircle(f5, f5, f6, paint);
                        paint.clearShadowLayer();
                        paint.setColor(-16777216);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        Matrix matrix = new Matrix();
                        matrix.setTranslate((-(bitmap2.getWidth() - iMin)) / 2.0f, (-(bitmap2.getHeight() - iMin)) / 2.0f);
                        bitmapShader.setLocalMatrix(matrix);
                        paint.setShader(bitmapShader);
                        canvas.drawCircle(f5, f5, f6, paint);
                        canvas.setBitmap(null);
                        bitmap = bitmapCreateBitmap;
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmap);
                }
            }
        }
        if (this.f5919c) {
            IconCompat iconCompat3 = this.f5918b;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                AbstractC0378c.a(bigContentTitle, iconCompat3.h(((x) interfaceC0376a).f5966a));
            }
        }
        if (this.mSummaryTextSet) {
            bigContentTitle.setSummaryText(this.mSummaryText);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0379d.c(bigContentTitle, this.f5920d);
            AbstractC0379d.b(bigContentTitle, null);
        }
    }

    @Override // androidx.core.app.v
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.largeIcon.big");
        bundle.remove("android.picture");
        bundle.remove("android.pictureIcon");
        bundle.remove("android.showBigPictureWhenCollapsed");
    }

    @Override // androidx.core.app.v
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // androidx.core.app.v
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f5918b = c(bundle.getParcelable("android.largeIcon.big"));
            this.f5919c = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        this.f5917a = parcelable != null ? c(parcelable) : c(bundle.getParcelable("android.pictureIcon"));
        this.f5920d = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
