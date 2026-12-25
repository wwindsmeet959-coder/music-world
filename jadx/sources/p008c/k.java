package p008c;

import A.RunnableC0012i;
import B.j;
import E2.l;
import I0.E;
import J.InterfaceC0102c0;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.util.b;
import com.ar.music.app.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p013d1.S;
import p018f.a;
import p018f.c;
import p018f.g;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7137a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7138b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7139c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7140d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f7141e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f7142f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f7143g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MainActivity f7144h;

    public k(MainActivity mainActivity) {
        this.f7144h = mainActivity;
    }

    public final boolean a(int i4, int i5, Intent intent) {
        String str = (String) this.f7137a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.f7141e.get(str);
        if ((cVar != null ? cVar.f7771a : null) != null) {
            ArrayList arrayList = this.f7140d;
            if (arrayList.contains(str)) {
                ((D2.c) ((InterfaceC0102c0) cVar.f7771a.f3274e).getValue()).invoke(cVar.f7772b.n(intent, i5));
                arrayList.remove(str);
                return true;
            }
        }
        this.f7142f.remove(str);
        this.f7143g.putParcelable(str, new a(intent, i5));
        return true;
    }

    public final void b(int i4, S s3, Object obj) {
        Bundle bundle;
        MainActivity mainActivity = this.f7144h;
        E eL = s3.l(mainActivity, obj);
        if (eL != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0012i(this, i4, eL));
            return;
        }
        Intent intentI = s3.i(mainActivity, obj);
        if (intentI.getExtras() != null) {
            Bundle extras = intentI.getExtras();
            l.b(extras);
            if (extras.getClassLoader() == null) {
                intentI.setExtrasClassLoader(mainActivity.getClassLoader());
            }
        }
        if (intentI.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentI.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentI.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentI.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentI.getAction())) {
                mainActivity.startActivityForResult(intentI, i4, bundle);
                return;
            }
            g gVar = (g) intentI.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                l.b(gVar);
                mainActivity.startIntentSenderForResult(gVar.f7777d, i4, gVar.f7778e, gVar.f7779f, gVar.f7780g, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e4) {
                new Handler(Looper.getMainLooper()).post(new b(i4, 2, this, e4));
                return;
            }
        }
        String[] stringArrayExtra = intentI.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
            if (TextUtils.isEmpty(stringArrayExtra[i5])) {
                throw new IllegalArgumentException(j.n(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i5], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i5));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i6 = 0;
            for (int i7 = 0; i7 < stringArrayExtra.length; i7++) {
                if (!hashSet.contains(Integer.valueOf(i7))) {
                    strArr[i6] = stringArrayExtra[i7];
                    i6++;
                }
            }
        }
        mainActivity.requestPermissions(stringArrayExtra, i4);
    }
}
