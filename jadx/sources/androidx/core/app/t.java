package androidx.core.app;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f5957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f5958d = new Bundle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f5960f;

    public t(CharSequence charSequence, long j4, D d4) {
        this.f5955a = charSequence;
        this.f5956b = j4;
        this.f5957c = d4;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            t tVar = (t) arrayList.get(i4);
            tVar.getClass();
            Bundle bundle = new Bundle();
            CharSequence charSequence = tVar.f5955a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", tVar.f5956b);
            D d4 = tVar.f5957c;
            if (d4 != null) {
                bundle.putCharSequence("sender", d4.f5897a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", s.a(V0.a.n(d4)));
                } else {
                    bundle.putBundle("person", d4.b());
                }
            }
            String str = tVar.f5959e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = tVar.f5960f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = tVar.f5958d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i4] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        D dC;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                t tVar = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            dC = D.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            dC = V0.a.c(E0.s.e(bundle.getParcelable("sender_person")));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            D d4 = new D();
                            d4.f5897a = charSequence;
                            d4.f5898b = null;
                            d4.f5899c = null;
                            d4.f5900d = null;
                            d4.f5901e = false;
                            d4.f5902f = false;
                            dC = d4;
                        } else {
                            dC = null;
                        }
                        t tVar2 = new t(bundle.getCharSequence("text"), bundle.getLong("time"), dC);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            tVar2.f5959e = string;
                            tVar2.f5960f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            tVar2.f5958d.putAll(bundle.getBundle("extras"));
                        }
                        tVar = tVar2;
                    }
                } catch (ClassCastException unused) {
                }
                if (tVar != null) {
                    arrayList.add(tVar);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i4 = Build.VERSION.SDK_INT;
        long j4 = this.f5956b;
        CharSequence charSequence = this.f5955a;
        D d4 = this.f5957c;
        if (i4 >= 28) {
            messageA = s.b(charSequence, j4, d4 != null ? V0.a.n(d4) : null);
        } else {
            messageA = r.a(charSequence, j4, d4 != null ? d4.f5897a : null);
        }
        String str = this.f5959e;
        if (str != null) {
            r.b(messageA, str, this.f5960f);
        }
        return messageA;
    }
}
