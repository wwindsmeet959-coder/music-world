package J1;

import H1.p;
import N2.o;
import N2.v;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p013d1.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P1.m f2298c;

    public /* synthetic */ b(Uri uri, P1.m mVar, int i4) {
        this.f2296a = i4;
        this.f2297b = uri;
        this.f2298c = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01f9  */
    @Override // J1.g
    public final Object a(p079u2.d dVar) throws XmlPullParserException, IOException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        Integer numT0;
        Drawable drawable;
        boolean z3 = true;
        H1.f fVar = H1.f.f1466f;
        P1.m mVar = this.f2298c;
        Uri uri = this.f2297b;
        switch (this.f2296a) {
            case 0:
                String strM = p067r2.l.M(p067r2.l.F(uri.getPathSegments()), "/", null, null, null, 62);
                return new m(new p(r.d(r.o(mVar.f2859a.getAssets().open(strM))), new H1.a()), S1.e.b(MimeTypeMap.getSingleton(), strM), fVar);
            case 1:
                ContentResolver contentResolver = mVar.f2859a.getContentResolver();
                if (E2.l.a(uri.getAuthority(), "com.android.contacts") && E2.l.a(uri.getLastPathSegment(), "display_photo")) {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
                    }
                } else if (Build.VERSION.SDK_INT >= 29 && E2.l.a(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && E2.l.a(pathSegments.get(size - 3), MimeTypes.BASE_TYPE_AUDIO) && E2.l.a(pathSegments.get(size - 2), "albums")) {
                    Q1.g gVar = mVar.f2862d;
                    android.support.v4.media.session.b bVar = gVar.f2908a;
                    Q1.a aVar = bVar instanceof Q1.a ? (Q1.a) bVar : null;
                    if (aVar != null) {
                        android.support.v4.media.session.b bVar2 = gVar.f2909b;
                        Q1.a aVar2 = bVar2 instanceof Q1.a ? (Q1.a) bVar2 : null;
                        if (aVar2 != null) {
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(aVar.f2896i, aVar2.f2896i));
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
                    }
                } else {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
                    }
                }
                return new m(new p(r.d(r.o(inputStreamOpenInputStream)), new H1.a()), contentResolver.getType(uri), fVar);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    String str = o.G0(authority) ? null : authority;
                    if (str != null) {
                        String str2 = (String) p067r2.l.O(uri.getPathSegments());
                        if (str2 == null || (numT0 = v.t0(str2)) == null) {
                            throw new IllegalStateException("Invalid android.resource URI: " + uri);
                        }
                        int iIntValue = numT0.intValue();
                        Context context = mVar.f2859a;
                        Resources resources = str.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String strB = S1.e.b(MimeTypeMap.getSingleton(), charSequence.subSequence(o.I0(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!E2.l.a(strB, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new m(new p(r.d(r.o(resources.openRawResource(iIntValue, typedValue2))), new H1.o(typedValue2.density)), strB, fVar);
                        }
                        if (str.equals(context.getPackageName())) {
                            drawable = p030i.b.a().c(context, iIntValue);
                            if (drawable == null) {
                                throw new IllegalStateException(B.j.g(iIntValue, "Invalid resource ID: ").toString());
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            int i4 = W0.e.f5160a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                throw new IllegalStateException(B.j.g(iIntValue, "Invalid resource ID: ").toString());
                            }
                        }
                        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof D1.a)) {
                            z3 = false;
                        }
                        if (z3) {
                            drawable = new BitmapDrawable(context.getResources(), p3.d.t(drawable, mVar.f2860b, mVar.f2862d, mVar.f2863e, mVar.f2864f));
                        }
                        return new d(drawable, z3, fVar);
                    }
                }
                throw new IllegalStateException("Invalid android.resource URI: " + uri);
        }
    }
}
