package C;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.SurfaceView;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.image.BitmapFactoryImageDecoder;
import androidx.media3.extractor.DefaultExtractorsFactory;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements DebugViewProvider, Y1.d, ListenerSet.Event, CacheKeyFactory, ListenerSet.IterationFinishedEvent, BitmapFactoryImageDecoder.BitmapDecoder, DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f524d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.common.DebugViewProvider.<clinit>():void, androidx.media3.common.Format.fromBundle(android.os.Bundle):androidx.media3.common.Format, androidx.media3.common.Format.toBundle(boolean):android.os.Bundle, androidx.media3.common.Format.toLogString(androidx.media3.common.Format):java.lang.String, androidx.media3.common.MediaItem.LocalConfiguration.fromBundle(android.os.Bundle):androidx.media3.common.MediaItem$LocalConfiguration, androidx.media3.common.MediaItem.LocalConfiguration.toBundle():android.os.Bundle, androidx.media3.common.SimpleBasePlayer.updateStateAndInformListeners(androidx.media3.common.SimpleBasePlayer$State, boolean, boolean):void, androidx.media3.common.Timeline.fromBundle(android.os.Bundle):androidx.media3.common.Timeline, androidx.media3.common.TrackGroup.fromBundle(android.os.Bundle):androidx.media3.common.TrackGroup, androidx.media3.common.TrackSelectionParameters.toBundle():android.os.Bundle, androidx.media3.common.TrackSelectionParameters.Builder.<init>(android.os.Bundle):void, androidx.media3.datasource.cache.CacheKeyFactory.<clinit>():void, androidx.media3.exoplayer.ExoPlayerImpl.ComponentListener.onRenderedFirstFrame(java.lang.Object, long):void, androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector.<init>(androidx.media3.common.util.Clock):void, androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.Factory.<init>():void, androidx.media3.extractor.DefaultExtractorsFactory.<clinit>():void, androidx.media3.session.MediaControllerImplBase.onRenderedFirstFrame():void] */
    public /* synthetic */ r(int i4) {
        this.f524d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.common.Format.a(androidx.media3.common.Label):java.lang.String */
    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f524d) {
            case 8:
                return Label.fromBundle((Bundle) obj);
            case 9:
                return ((Label) obj).toBundle();
            case 10:
                return Format.lambda$toLogString$0((Label) obj);
            case 11:
                return ((StreamKey) obj).toBundle();
            case 12:
                return ((MediaItem.SubtitleConfiguration) obj).toBundle();
            case 13:
                return StreamKey.fromBundle((Bundle) obj);
            case 14:
                return MediaItem.SubtitleConfiguration.fromBundle((Bundle) obj);
            case 15:
            default:
                return ((Cue) obj).toBinderBasedBundle();
            case 16:
                return Timeline.Window.fromBundle((Bundle) obj);
            case 17:
                return Timeline.Period.fromBundle((Bundle) obj);
            case 18:
                return Format.fromBundle((Bundle) obj);
            case 19:
                return ((TrackSelectionOverride) obj).toBundle();
            case 20:
                return TrackSelectionOverride.fromBundle((Bundle) obj);
            case 21:
                return ((Tracks.Group) obj).toBundle();
            case 22:
                return Tracks.Group.fromBundle((Bundle) obj);
            case 23:
                return Cue.fromBundle((Bundle) obj);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.datasource.cache.CacheKeyFactory.b(androidx.media3.datasource.DataSpec):java.lang.String */
    @Override // androidx.media3.datasource.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheKeyFactory.lambda$static$0(dataSpec);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.Factory.a(int, byte[]):android.graphics.Bitmap */
    @Override // androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.BitmapDecoder
    public Bitmap decode(byte[] bArr, int i4) {
        return BitmapFactoryImageDecoder.access$100(bArr, i4);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.DefaultExtractorsFactory.c():java.lang.reflect.Constructor */
    @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
    public Constructor getConstructor() {
        switch (this.f524d) {
            case 28:
                return DefaultExtractorsFactory.getFlacExtractorConstructor();
            default:
                return DefaultExtractorsFactory.getMidiExtractorConstructor();
        }
    }

    @Override // androidx.media3.common.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i4, int i5) {
        return DebugViewProvider.lambda$static$0(i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector.o0(androidx.media3.exoplayer.analytics.AnalyticsListener, androidx.media3.common.FlagSet):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        DefaultAnalyticsCollector.lambda$new$0((AnalyticsListener) obj, flagSet);
    }
}
