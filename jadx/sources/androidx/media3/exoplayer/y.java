package androidx.media3.exoplayer;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6663e;

    public /* synthetic */ y(int i4, Object obj) {
        this.f6662d = i4;
        this.f6663e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.ExoPlayerImplInternal.d(androidx.media3.exoplayer.ExoPlayerImplInternal):java.lang.Boolean */
    @Override // Y1.j
    public final Object get() {
        switch (this.f6662d) {
            case 0:
                return ((ExoPlayerImplInternal) this.f6663e).lambda$release$0();
            default:
                return Boolean.valueOf(((AtomicBoolean) this.f6663e).get());
        }
    }
}
