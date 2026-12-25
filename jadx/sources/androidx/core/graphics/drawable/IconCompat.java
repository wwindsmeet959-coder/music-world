package androidx.core.graphics.drawable;

import Y0.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f5975k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f5978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f5979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f5982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f5983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f5985j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IconCompat() {
        this.f5976a = -1;
        this.f5978c = null;
        this.f5979d = null;
        this.f5980e = 0;
        this.f5981f = 0;
        this.f5982g = null;
        this.f5983h = f5975k;
        this.f5984i = null;
    }

    public static IconCompat a(Bundle bundle) {
        int i4 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i4);
        iconCompat.f5980e = bundle.getInt("int1");
        iconCompat.f5981f = bundle.getInt("int2");
        iconCompat.f5985j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f5982g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f5983h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i4) {
            case -1:
            case 1:
            case 5:
                iconCompat.f5977b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i4);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f5977b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f5977b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat b(Icon icon) {
        icon.getClass();
        int iN = l.N(icon);
        if (iN == 2) {
            return d(null, l.I(icon), l.H(icon));
        }
        if (iN == 4) {
            Uri uriO = l.O(icon);
            uriO.getClass();
            String string = uriO.toString();
            string.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f5977b = string;
            return iconCompat;
        }
        if (iN != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.f5977b = icon;
            return iconCompat2;
        }
        Uri uriO2 = l.O(icon);
        uriO2.getClass();
        String string2 = uriO2.toString();
        string2.getClass();
        IconCompat iconCompat3 = new IconCompat(6);
        iconCompat3.f5977b = string2;
        return iconCompat3;
    }

    public static IconCompat c(Context context, int i4) {
        context.getClass();
        return d(context.getResources(), context.getPackageName(), i4);
    }

    public static IconCompat d(Resources resources, String str, int i4) {
        str.getClass();
        if (i4 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f5980e = i4;
        if (resources != null) {
            try {
                iconCompat.f5977b = resources.getResourceName(i4);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f5977b = str;
        }
        iconCompat.f5985j = str;
        return iconCompat;
    }

    public final int e() {
        int i4 = this.f5976a;
        if (i4 == -1) {
            return l.H(this.f5977b);
        }
        if (i4 == 2) {
            return this.f5980e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final String f() {
        int i4 = this.f5976a;
        if (i4 == -1) {
            return l.I(this.f5977b);
        }
        if (i4 == 2) {
            String str = this.f5985j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f5977b).split(":", -1)[0] : this.f5985j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public final Uri g() {
        int i4 = this.f5976a;
        if (i4 == -1) {
            return l.O(this.f5977b);
        }
        if (i4 == 4 || i4 == 6) {
            return Uri.parse((String) this.f5977b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final Icon h(Context context) {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        int i4 = Build.VERSION.SDK_INT;
        switch (this.f5976a) {
            case -1:
                return (Icon) this.f5977b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f5977b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(f(), this.f5980e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f5977b, this.f5980e, this.f5981f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f5977b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f5977b);
                break;
            case 6:
                if (i4 >= 30) {
                    iconCreateWithBitmap = a.a(g());
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + g());
                    }
                    Uri uriG = g();
                    String scheme = uriG.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriG);
                        } catch (Exception e4) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriG, e4);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) this.f5977b));
                        } catch (FileNotFoundException e5) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriG, e5);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + g());
                    }
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                }
                break;
        }
        ColorStateList colorStateList = this.f5982g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f5983h;
        if (mode == f5975k) {
            return iconCreateWithBitmap;
        }
        iconCreateWithBitmap.setTintMode(mode);
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f5976a == -1) {
            return String.valueOf(this.f5977b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f5976a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f5976a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f5977b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f5977b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f5985j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f5980e);
                if (this.f5981f != 0) {
                    sb.append(" off=");
                    sb.append(this.f5981f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f5977b);
                break;
        }
        if (this.f5982g != null) {
            sb.append(" tint=");
            sb.append(this.f5982g);
        }
        if (this.f5983h != f5975k) {
            sb.append(" mode=");
            sb.append(this.f5983h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i4) {
        this.f5978c = null;
        this.f5979d = null;
        this.f5980e = 0;
        this.f5981f = 0;
        this.f5982g = null;
        this.f5983h = f5975k;
        this.f5984i = null;
        this.f5976a = i4;
    }
}
