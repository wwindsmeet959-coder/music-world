package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5922b;

    public f(int i4) {
        this.f5921a = i4;
        switch (i4) {
            case 1:
                this.f5922b = new ArrayList();
                break;
        }
    }

    @Override // androidx.core.app.v
    public final void apply(InterfaceC0376a interfaceC0376a) {
        switch (this.f5921a) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(((x) interfaceC0376a).f5967b).setBigContentTitle(this.mBigContentTitle).bigText((CharSequence) this.f5922b);
                if (this.mSummaryTextSet) {
                    bigTextStyleBigText.setSummaryText(this.mSummaryText);
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(((x) interfaceC0376a).f5967b).setBigContentTitle(this.mBigContentTitle);
                if (this.mSummaryTextSet) {
                    bigContentTitle.setSummaryText(this.mSummaryText);
                }
                Iterator it = ((ArrayList) this.f5922b).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }

    @Override // androidx.core.app.v
    public final void clearCompatExtraKeys(Bundle bundle) {
        switch (this.f5921a) {
            case 0:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.bigText");
                break;
            default:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.textLines");
                break;
        }
    }

    @Override // androidx.core.app.v
    public final String getClassName() {
        switch (this.f5921a) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // androidx.core.app.v
    public final void restoreFromCompatExtras(Bundle bundle) {
        switch (this.f5921a) {
            case 0:
                super.restoreFromCompatExtras(bundle);
                this.f5922b = bundle.getCharSequence("android.bigText");
                break;
            default:
                super.restoreFromCompatExtras(bundle);
                ArrayList arrayList = (ArrayList) this.f5922b;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                }
                break;
        }
    }
}
