package p022g;

import E2.l;
import I0.E;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.ar.music.app.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p013d1.S;
import p016e1.f;
import p018f.h;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class a extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7967a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E1.b.j(V1.j4, V1.S2, t.Z, J.p, int):void, V1.H.invoke(java.lang.Object, java.lang.Object):java.lang.Object, p3.l.l(V1.j4, V1.S2, J.p, int):void] */
    public /* synthetic */ a(int i4) {
        this.f7967a = i4;
    }

    @Override // p013d1.S
    public final Intent i(MainActivity mainActivity, Object obj) {
        Intent intent;
        switch (this.f7967a) {
            case 0:
                Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType("application/json").putExtra("android.intent.extra.TITLE", (String) obj);
                l.d("Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)", intentPutExtra);
                return intentPutExtra;
            case 1:
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).setType("*/*");
                l.d("Intent(Intent.ACTION_OPE…          .setType(\"*/*\")", type);
                return type;
            case 2:
                h hVar = (h) obj;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 33 || (i4 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
                    intent2.setType(f.k(hVar.f7781a));
                    return intent2;
                }
                if (mainActivity.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                    ResolveInfo resolveInfoResolveActivity = mainActivity.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                    if (resolveInfoResolveActivity == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                    intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                    intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                    intent.setType(f.k(hVar.f7781a));
                } else {
                    if (mainActivity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112) == null) {
                        Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent3.setType(f.k(hVar.f7781a));
                        if (intent3.getType() != null) {
                            return intent3;
                        }
                        intent3.setType("*/*");
                        intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                        return intent3;
                    }
                    ResolveInfo resolveInfoResolveActivity2 = mainActivity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
                    if (resolveInfoResolveActivity2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ActivityInfo activityInfo2 = resolveInfoResolveActivity2.activityInfo;
                    intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                    intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                    intent.setType(f.k(hVar.f7781a));
                }
                return intent;
            default:
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{(String) obj});
                l.d("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", intentPutExtra2);
                return intentPutExtra2;
        }
    }

    @Override // p013d1.S
    public final E l(MainActivity mainActivity, Object obj) {
        switch (this.f7967a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            default:
                if (p000a.a.a0(mainActivity, (String) obj) == 0) {
                    return new E(16);
                }
                return null;
        }
    }

    @Override // p013d1.S
    public final Object n(Intent intent, int i4) {
        List arrayList;
        switch (this.f7967a) {
            case 0:
                if (i4 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i4 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 2:
                if (i4 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    arrayList = t.f10570d;
                } else {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i5 = 0; i5 < itemCount; i5++) {
                            Uri uri = clipData.getItemAt(i5).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet);
                }
                return (Uri) p067r2.l.I(arrayList);
            default:
                if (intent == null || i4 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z3 = false;
                if (intArrayExtra != null) {
                    for (int i6 : intArrayExtra) {
                        if (i6 == 0) {
                            z3 = true;
                        }
                    }
                }
                return Boolean.valueOf(z3);
        }
    }
}
