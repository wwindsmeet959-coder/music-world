package p047m1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.InterfaceC0411e;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import com.google.common.util.concurrent.y;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0411e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N f8973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f8974e;

    public i(EmojiCompatInitializer emojiCompatInitializer, N n4) {
        this.f8974e = emojiCompatInitializer;
        this.f8973d = n4;
    }

    @Override // androidx.lifecycle.InterfaceC0411e
    public final void b(InterfaceC0425t interfaceC0425t) {
        this.f8974e.getClass();
        (Build.VERSION.SDK_INT >= 28 ? a.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new y(1), 500L);
        this.f8973d.i(this);
    }
}
