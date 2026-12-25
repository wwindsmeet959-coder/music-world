package X0;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends android.support.v4.media.session.b {
    public static FontFamily e0(p002a1.d[] dVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (p002a1.d dVar : dVarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(dVar.f5609a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(dVar.f5611c).setSlant(dVar.f5612d ? 1 : 0).setTtcIndex(dVar.f5610b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException e4) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e4);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int f0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // android.support.v4.media.session.b
    public final Typeface E(Context context, p002a1.d[] dVarArr) {
        try {
            FontFamily fontFamilyE0 = e0(dVarArr, context.getContentResolver());
            if (fontFamilyE0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyE0);
            FontStyle fontStyle = new FontStyle(400, 0);
            Font font = fontFamilyE0.getFont(0);
            int iF0 = f0(fontStyle, font.getStyle());
            for (int i4 = 1; i4 < fontFamilyE0.getSize(); i4++) {
                Font font2 = fontFamilyE0.getFont(i4);
                int iF1 = f0(fontStyle, font2.getStyle());
                if (iF1 < iF0) {
                    font = font2;
                    iF0 = iF1;
                }
            }
            return customFallbackBuilder.setStyle(font.getStyle()).build();
        } catch (Exception e4) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e4);
            return null;
        }
    }

    @Override // android.support.v4.media.session.b
    public final p002a1.d K(p002a1.d[] dVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
