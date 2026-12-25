package androidx.media3.session.legacy;

import android.media.VolumeProvider;
import android.os.Build;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class VolumeProviderCompat {
    public static final int VOLUME_CONTROL_ABSOLUTE = 2;
    public static final int VOLUME_CONTROL_FIXED = 0;
    public static final int VOLUME_CONTROL_RELATIVE = 1;
    private Callback mCallback;
    private final String mControlId;
    private final int mControlType;
    private int mCurrentVolume;
    private final int mMaxVolume;
    private VolumeProvider mVolumeProviderFwk;

    public static class Api21Impl {
        private Api21Impl() {
        }

        public static void setCurrentVolume(VolumeProvider volumeProvider, int i4) {
            volumeProvider.setCurrentVolume(i4);
        }
    }

    public static abstract class Callback {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ControlType {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VolumeProviderCompat(int i4, int i5, int i6) {
        this(i4, i5, i6, null);
    }

    public final int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public final int getMaxVolume() {
        return this.mMaxVolume;
    }

    public final int getVolumeControl() {
        return this.mControlType;
    }

    public final String getVolumeControlId() {
        return this.mControlId;
    }

    public Object getVolumeProvider() {
        if (this.mVolumeProviderFwk == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.mVolumeProviderFwk = new VolumeProvider(this.mControlType, this.mMaxVolume, this.mCurrentVolume, this.mControlId) { // from class: androidx.media3.session.legacy.VolumeProviderCompat.1
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i4) {
                        VolumeProviderCompat.this.onAdjustVolume(i4);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i4) {
                        VolumeProviderCompat.this.onSetVolumeTo(i4);
                    }
                };
            } else {
                this.mVolumeProviderFwk = new VolumeProvider(this.mControlType, this.mMaxVolume, this.mCurrentVolume) { // from class: androidx.media3.session.legacy.VolumeProviderCompat.2
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i4) {
                        VolumeProviderCompat.this.onAdjustVolume(i4);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i4) {
                        VolumeProviderCompat.this.onSetVolumeTo(i4);
                    }
                };
            }
        }
        return this.mVolumeProviderFwk;
    }

    public void onAdjustVolume(int i4) {
    }

    public void onSetVolumeTo(int i4) {
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public final void setCurrentVolume(int i4) {
        this.mCurrentVolume = i4;
        Api21Impl.setCurrentVolume((VolumeProvider) getVolumeProvider(), i4);
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onVolumeChanged(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VolumeProviderCompat(int i4, int i5, int i6, String str) {
        this.mControlType = i4;
        this.mMaxVolume = i5;
        this.mCurrentVolume = i6;
        this.mControlId = str;
    }
}
