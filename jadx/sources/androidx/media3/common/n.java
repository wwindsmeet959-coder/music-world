package androidx.media3.common;

import androidx.media3.common.util.ListenerSet;
import com.google.common.util.concurrent.A;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements ListenerSet.IterationFinishedEvent, com.google.common.util.concurrent.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6312d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.common.SimpleBasePlayer.<init>(android.os.Looper, androidx.media3.common.util.Clock):void, androidx.media3.common.SimpleBasePlayer.handleReplaceMediaItems(int, int, java.util.List<androidx.media3.common.MediaItem>):com.google.common.util.concurrent.A] */
    public /* synthetic */ n(Object obj) {
        this.f6312d = obj;
    }

    @Override // com.google.common.util.concurrent.r
    public A apply(Object obj) {
        return SimpleBasePlayer.lambda$handleReplaceMediaItems$31((A) this.f6312d, obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((SimpleBasePlayer) this.f6312d).lambda$new$0((Player.Listener) obj, flagSet);
    }
}
