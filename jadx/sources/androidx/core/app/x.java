package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.ar.music.app.R;
import java.util.ArrayList;
import java.util.Iterator;
import p041l.C0631f;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InterfaceC0376a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Notification.Builder f5967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f5968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f5969d;

    public x(g gVar) {
        int i4;
        Bundle[] bundleArr;
        ArrayList arrayList;
        C0377b c0377bC;
        new ArrayList();
        this.f5969d = new Bundle();
        this.f5968c = gVar;
        Context context = gVar.f5923a;
        this.f5966a = context;
        String str = gVar.f5940r;
        Notification.Builder builder = new Notification.Builder(context, str);
        this.f5967b = builder;
        Notification notification = gVar.f5943u;
        int i5 = 2;
        int i6 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(gVar.f5927e).setContentText(gVar.f5928f).setContentInfo(null).setContentIntent(gVar.f5929g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(gVar.f5934l, gVar.f5935m, gVar.f5936n);
        IconCompat iconCompat = gVar.f5930h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.h(context));
        builder.setSubText(null).setUsesChronometer(gVar.f5932j).setPriority(0);
        v vVar = gVar.f5933k;
        if (vVar instanceof l) {
            l lVar = (l) vVar;
            PendingIntent pendingIntent = lVar.f5948d;
            C0377b c0377bC2 = pendingIntent == null ? lVar.c(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, lVar.f5952h, R.color.call_notification_decline_color, lVar.f5949e) : lVar.c(R.drawable.ic_call_decline, R.string.call_notification_decline_action, lVar.f5952h, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = lVar.f5947c;
            if (pendingIntent2 == null) {
                c0377bC = null;
            } else {
                boolean z3 = lVar.f5950f;
                c0377bC = lVar.c(z3 ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z3 ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, lVar.f5951g, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(c0377bC2);
            ArrayList<C0377b> arrayList3 = lVar.mBuilder.f5924b;
            if (arrayList3 != null) {
                for (C0377b c0377b : arrayList3) {
                    c0377b.getClass();
                    if (!c0377b.f5909a.getBoolean("key_action_priority") && i5 > 1) {
                        arrayList2.add(c0377b);
                        i5--;
                    }
                    if (c0377bC != null && i5 == 1) {
                        arrayList2.add(c0377bC);
                        i5--;
                    }
                }
            }
            if (c0377bC != null && i5 >= 1) {
                arrayList2.add(c0377bC);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                a((C0377b) it.next());
            }
        } else {
            Iterator it2 = gVar.f5924b.iterator();
            while (it2.hasNext()) {
                a((C0377b) it2.next());
            }
        }
        Bundle bundle = gVar.f5938p;
        if (bundle != null) {
            this.f5969d.putAll(bundle);
        }
        int i7 = Build.VERSION.SDK_INT;
        this.f5967b.setShowWhen(gVar.f5931i);
        this.f5967b.setLocalOnly(false);
        this.f5967b.setGroup(gVar.f5937o);
        this.f5967b.setSortKey(null);
        this.f5967b.setGroupSummary(false);
        this.f5967b.setCategory(null);
        this.f5967b.setColor(0);
        this.f5967b.setVisibility(gVar.f5939q);
        this.f5967b.setPublicVersion(null);
        this.f5967b.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList4 = gVar.f5944v;
        ArrayList<D> arrayList5 = gVar.f5925c;
        if (i7 < 28) {
            if (arrayList5 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList5.size());
                for (D d4 : arrayList5) {
                    String str2 = d4.f5899c;
                    if (str2 == null) {
                        CharSequence charSequence = d4.f5897a;
                        str2 = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList.add(str2);
                }
            }
            if (arrayList != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList;
                } else {
                    C0631f c0631f = new C0631f(arrayList4.size() + arrayList.size());
                    c0631f.addAll(arrayList);
                    c0631f.addAll(arrayList4);
                    arrayList4 = new ArrayList(c0631f);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                this.f5967b.addPerson((String) it3.next());
            }
        }
        ArrayList arrayList6 = gVar.f5926d;
        if (arrayList6.size() > 0) {
            if (gVar.f5938p == null) {
                gVar.f5938p = new Bundle();
            }
            Bundle bundle2 = gVar.f5938p.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList6.size()) {
                String string = Integer.toString(i8);
                C0377b c0377b2 = (C0377b) arrayList6.get(i8);
                Bundle bundle5 = new Bundle();
                IconCompat iconCompatA = c0377b2.a();
                bundle5.putInt("icon", iconCompatA != null ? iconCompatA.e() : i6);
                bundle5.putCharSequence("title", c0377b2.f5915g);
                bundle5.putParcelable("actionIntent", c0377b2.f5916h);
                Bundle bundle6 = c0377b2.f5909a;
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", c0377b2.f5912d);
                bundle5.putBundle("extras", bundle7);
                E[] eArr = c0377b2.f5911c;
                if (eArr == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[eArr.length];
                    if (eArr.length > 0) {
                        E e4 = eArr[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", c0377b2.f5913e);
                bundle5.putInt("semanticAction", 0);
                bundle4.putBundle(string, bundle5);
                i8++;
                i6 = 0;
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (gVar.f5938p == null) {
                gVar.f5938p = new Bundle();
            }
            gVar.f5938p.putBundle("android.car.EXTENSIONS", bundle2);
            this.f5969d.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i9 = Build.VERSION.SDK_INT;
        this.f5967b.setExtras(gVar.f5938p);
        this.f5967b.setRemoteInputHistory(null);
        this.f5967b.setBadgeIconType(0);
        this.f5967b.setSettingsText(null);
        this.f5967b.setShortcutId(null);
        this.f5967b.setTimeoutAfter(0L);
        this.f5967b.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(str)) {
            this.f5967b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i9 >= 28) {
            for (D d5 : arrayList5) {
                Notification.Builder builder2 = this.f5967b;
                d5.getClass();
                V0.a.a(builder2, V0.a.n(d5));
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            X0.b.b(this.f5967b, gVar.f5942t);
            X0.b.c(this.f5967b);
        }
        if (i10 < 31 || (i4 = gVar.f5941s) == 0) {
            return;
        }
        w.b(this.f5967b, i4);
    }

    public final void a(C0377b c0377b) {
        IconCompat iconCompatA = c0377b.a();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatA != null ? iconCompatA.h(null) : null, c0377b.f5915g, c0377b.f5916h);
        E[] eArr = c0377b.f5911c;
        if (eArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[eArr.length];
            if (eArr.length > 0) {
                E e4 = eArr[0];
                throw null;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = c0377b.f5909a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z3 = c0377b.f5912d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z3);
        int i4 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z3);
        bundle2.putInt("android.support.action.semanticAction", 0);
        if (i4 >= 28) {
            V0.a.m(builder);
        }
        if (i4 >= 29) {
            X0.b.d(builder);
        }
        if (i4 >= 31) {
            w.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c0377b.f5913e);
        builder.addExtras(bundle2);
        this.f5967b.addAction(builder.build());
    }
}
