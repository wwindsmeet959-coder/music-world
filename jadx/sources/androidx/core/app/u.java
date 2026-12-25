package androidx.core.app;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5961a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5962b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D f5963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f5964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f5965e;

    @Override // androidx.core.app.v
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f5963c.f5897a);
        bundle.putBundle("android.messagingStyleUser", this.f5963c.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f5964d);
        if (this.f5964d != null && this.f5965e.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f5964d);
        }
        ArrayList arrayList = this.f5961a;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", t.a(arrayList));
        }
        ArrayList arrayList2 = this.f5962b;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", t.a(arrayList2));
        }
        Boolean bool = this.f5965e;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // androidx.core.app.v
    public final void apply(InterfaceC0376a interfaceC0376a) {
        Notification.MessagingStyle messagingStyleB;
        g gVar = this.mBuilder;
        boolean zBooleanValue = false;
        if (gVar == null || gVar.f5923a.getApplicationInfo().targetSdkVersion >= 28 || this.f5965e != null) {
            Boolean bool = this.f5965e;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else if (this.f5964d != null) {
            zBooleanValue = true;
        }
        this.f5965e = Boolean.valueOf(zBooleanValue);
        if (Build.VERSION.SDK_INT >= 28) {
            D d4 = this.f5963c;
            d4.getClass();
            messagingStyleB = q.a(V0.a.n(d4));
        } else {
            messagingStyleB = o.b(this.f5963c.f5897a);
        }
        Iterator it = this.f5961a.iterator();
        while (it.hasNext()) {
            o.a(messagingStyleB, ((t) it.next()).c());
        }
        Iterator it2 = this.f5962b.iterator();
        while (it2.hasNext()) {
            p.a(messagingStyleB, ((t) it2.next()).c());
        }
        if (this.f5965e.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            o.c(messagingStyleB, this.f5964d);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            q.b(messagingStyleB, this.f5965e.booleanValue());
        }
        messagingStyleB.setBuilder(((x) interfaceC0376a).f5967b);
    }

    @Override // androidx.core.app.v
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // androidx.core.app.v
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // androidx.core.app.v
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList arrayList = this.f5961a;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f5963c = D.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            D d4 = new D();
            d4.f5897a = string;
            d4.f5898b = null;
            d4.f5899c = null;
            d4.f5900d = null;
            d4.f5901e = false;
            d4.f5902f = false;
            this.f5963c = d4;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f5964d = charSequence;
        if (charSequence == null) {
            this.f5964d = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(t.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f5962b.addAll(t.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f5965e = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }
}
