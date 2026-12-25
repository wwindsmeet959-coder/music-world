package androidx.media3.session;

import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements ListenerSet.Event, ListenerSet.IterationFinishedEvent {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplLegacy f6811d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.session.MediaControllerImplLegacy.<init>(android.content.Context, androidx.media3.session.MediaController, androidx.media3.session.SessionToken, android.os.Bundle, android.os.Looper, androidx.media3.common.util.BitmapLoader):void, androidx.media3.session.MediaControllerImplLegacy.updateControllerInfo(boolean, androidx.media3.session.MediaControllerImplLegacy$LegacyPlayerInfo, androidx.media3.session.MediaControllerImplLegacy$ControllerInfo, java.lang.Integer, java.lang.Integer):void] */
    public /* synthetic */ Z(MediaControllerImplLegacy mediaControllerImplLegacy) {
        this.f6811d = mediaControllerImplLegacy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        this.f6811d.lambda$updateControllerInfo$12((Player.Listener) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        this.f6811d.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
