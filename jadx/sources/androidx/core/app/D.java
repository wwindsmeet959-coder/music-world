package androidx.core.app;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f5897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f5898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5902f;

    public static D a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatA = bundle2 != null ? IconCompat.a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString("key");
        boolean z3 = bundle.getBoolean("isBot");
        boolean z4 = bundle.getBoolean("isImportant");
        D d4 = new D();
        d4.f5897a = charSequence;
        d4.f5898b = iconCompatA;
        d4.f5899c = string;
        d4.f5900d = string2;
        d4.f5901e = z3;
        d4.f5902f = z4;
        return d4;
    }

    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f5897a);
        IconCompat iconCompat = this.f5898b;
        if (iconCompat != null) {
            bundle = new Bundle();
            switch (iconCompat.f5976a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f5977b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f5977b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString("obj", (String) iconCompat.f5977b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f5977b);
                    break;
            }
            bundle.putInt("type", iconCompat.f5976a);
            bundle.putInt("int1", iconCompat.f5980e);
            bundle.putInt("int2", iconCompat.f5981f);
            bundle.putString("string1", iconCompat.f5985j);
            ColorStateList colorStateList = iconCompat.f5982g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f5983h;
            if (mode != IconCompat.f5975k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString("uri", this.f5899c);
        bundle2.putString("key", this.f5900d);
        bundle2.putBoolean("isBot", this.f5901e);
        bundle2.putBoolean("isImportant", this.f5902f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof D)) {
            return false;
        }
        D d4 = (D) obj;
        String str = this.f5900d;
        String str2 = d4.f5900d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f5897a), Objects.toString(d4.f5897a)) && Objects.equals(this.f5899c, d4.f5899c) && Boolean.valueOf(this.f5901e).equals(Boolean.valueOf(d4.f5901e)) && Boolean.valueOf(this.f5902f).equals(Boolean.valueOf(d4.f5902f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f5900d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f5897a, this.f5899c, Boolean.valueOf(this.f5901e), Boolean.valueOf(this.f5902f));
    }
}
