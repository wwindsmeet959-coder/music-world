package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.ar.music.app.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f5946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PendingIntent f5947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PendingIntent f5948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PendingIntent f5949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f5951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f5952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IconCompat f5953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f5954j;

    @Override // androidx.core.app.v
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putInt("android.callType", this.f5945a);
        bundle.putBoolean("android.callIsVideo", this.f5950f);
        D d4 = this.f5946b;
        if (d4 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                d4.getClass();
                bundle.putParcelable("android.callPerson", j.b(V0.a.n(d4)));
            } else {
                bundle.putParcelable("android.callPersonCompat", d4.b());
            }
        }
        IconCompat iconCompat = this.f5953i;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", i.a(iconCompat.h(this.mBuilder.f5923a)));
        }
        bundle.putCharSequence("android.verificationText", this.f5954j);
        bundle.putParcelable("android.answerIntent", this.f5947c);
        bundle.putParcelable("android.declineIntent", this.f5948d);
        bundle.putParcelable("android.hangUpIntent", this.f5949e);
        Integer num = this.f5951g;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f5952h;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // androidx.core.app.v
    public final void apply(InterfaceC0376a interfaceC0376a) {
        int i4 = Build.VERSION.SDK_INT;
        String string = null;
        callStyleA = null;
        Notification.CallStyle callStyleA = null;
        if (i4 < 31) {
            Notification.Builder builder = ((x) interfaceC0376a).f5967b;
            D d4 = this.f5946b;
            builder.setContentTitle(d4 != null ? d4.f5897a : null);
            Bundle bundle = this.mBuilder.f5938p;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.mBuilder.f5938p.getCharSequence("android.text");
            if (charSequence == null) {
                int i5 = this.f5945a;
                if (i5 == 1) {
                    string = this.mBuilder.f5923a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i5 == 2) {
                    string = this.mBuilder.f5923a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i5 == 3) {
                    string = this.mBuilder.f5923a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            D d5 = this.f5946b;
            if (d5 != null) {
                IconCompat iconCompat = d5.f5898b;
                if (iconCompat != null) {
                    i.b(builder, iconCompat.h(this.mBuilder.f5923a));
                }
                if (i4 >= 28) {
                    D d6 = this.f5946b;
                    d6.getClass();
                    j.a(builder, V0.a.n(d6));
                } else {
                    h.a(builder, this.f5946b.f5899c);
                }
            }
            h.b(builder, "call");
            return;
        }
        int i6 = this.f5945a;
        if (i6 == 1) {
            D d7 = this.f5946b;
            d7.getClass();
            callStyleA = k.a(V0.a.n(d7), this.f5948d, this.f5947c);
        } else if (i6 == 2) {
            D d8 = this.f5946b;
            d8.getClass();
            callStyleA = k.b(V0.a.n(d8), this.f5949e);
        } else if (i6 == 3) {
            D d9 = this.f5946b;
            d9.getClass();
            callStyleA = k.c(V0.a.n(d9), this.f5949e, this.f5947c);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f5945a));
        }
        if (callStyleA != null) {
            callStyleA.setBuilder(((x) interfaceC0376a).f5967b);
            Integer num = this.f5951g;
            if (num != null) {
                k.d(callStyleA, num.intValue());
            }
            Integer num2 = this.f5952h;
            if (num2 != null) {
                k.e(callStyleA, num2.intValue());
            }
            k.h(callStyleA, this.f5954j);
            IconCompat iconCompat2 = this.f5953i;
            if (iconCompat2 != null) {
                k.g(callStyleA, iconCompat2.h(this.mBuilder.f5923a));
            }
            k.f(callStyleA, this.f5950f);
        }
    }

    public final C0377b c(int i4, int i5, Integer num, int i6, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.mBuilder.f5923a.getColor(i6));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.mBuilder.f5923a.getResources().getString(i5));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        IconCompat iconCompatC = IconCompat.c(this.mBuilder.f5923a, i4);
        Bundle bundle = new Bundle();
        CharSequence charSequenceC = g.c(spannableStringBuilder);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C0377b c0377b = new C0377b(iconCompatC, charSequenceC, pendingIntent, bundle, arrayList2.isEmpty() ? null : (E[]) arrayList2.toArray(new E[arrayList2.size()]), arrayList.isEmpty() ? null : (E[]) arrayList.toArray(new E[arrayList.size()]));
        c0377b.f5909a.putBoolean("key_action_priority", true);
        return c0377b;
    }

    @Override // androidx.core.app.v
    public final boolean displayCustomViewInline() {
        return true;
    }

    @Override // androidx.core.app.v
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // androidx.core.app.v
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.f5945a = bundle.getInt("android.callType");
        this.f5950f = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f5946b = V0.a.c(E0.s.e(bundle.getParcelable("android.callPerson")));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f5946b = D.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f5953i = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f5953i = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f5954j = bundle.getCharSequence("android.verificationText");
        this.f5947c = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f5948d = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f5949e = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f5951g = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.f5952h = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }
}
