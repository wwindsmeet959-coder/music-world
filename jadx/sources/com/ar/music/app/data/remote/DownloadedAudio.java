package com.ar.music.app.data.remote;

import E2.l;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadedAudio {
    public static final int $stable = 8;
    private final File file;
    private final String mimeType;
    private final String quality;
    private final long sizeBytes;

    public DownloadedAudio(File file, String str, String str2, long j4) {
        l.e("file", file);
        this.file = file;
        this.mimeType = str;
        this.quality = str2;
        this.sizeBytes = j4;
    }

    public static /* synthetic */ DownloadedAudio copy$default(DownloadedAudio downloadedAudio, File file, String str, String str2, long j4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            file = downloadedAudio.file;
        }
        if ((i4 & 2) != 0) {
            str = downloadedAudio.mimeType;
        }
        String str3 = str;
        if ((i4 & 4) != 0) {
            str2 = downloadedAudio.quality;
        }
        String str4 = str2;
        if ((i4 & 8) != 0) {
            j4 = downloadedAudio.sizeBytes;
        }
        return downloadedAudio.copy(file, str3, str4, j4);
    }

    public final File component1() {
        return this.file;
    }

    public final String component2() {
        return this.mimeType;
    }

    public final String component3() {
        return this.quality;
    }

    public final long component4() {
        return this.sizeBytes;
    }

    public final DownloadedAudio copy(File file, String str, String str2, long j4) {
        l.e("file", file);
        return new DownloadedAudio(file, str, str2, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadedAudio)) {
            return false;
        }
        DownloadedAudio downloadedAudio = (DownloadedAudio) obj;
        return l.a(this.file, downloadedAudio.file) && l.a(this.mimeType, downloadedAudio.mimeType) && l.a(this.quality, downloadedAudio.quality) && this.sizeBytes == downloadedAudio.sizeBytes;
    }

    public final File getFile() {
        return this.file;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public int hashCode() {
        int iHashCode = this.file.hashCode() * 31;
        String str = this.mimeType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.quality;
        return Long.hashCode(this.sizeBytes) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "DownloadedAudio(file=" + this.file + ", mimeType=" + this.mimeType + ", quality=" + this.quality + ", sizeBytes=" + this.sizeBytes + ")";
    }
}
