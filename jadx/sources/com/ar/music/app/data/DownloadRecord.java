package com.ar.music.app.data;

import B.j;
import E2.l;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadRecord {
    public static final int $stable = 0;
    private final String artist;
    private final long createdAt;
    private final String filePath;
    private final String mimeType;
    private final String quality;
    private final long sizeBytes;
    private final String title;
    private final String trackId;
    private final String videoId;

    public DownloadRecord(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j4, long j5) {
        l.e("trackId", str);
        l.e("videoId", str2);
        l.e("title", str3);
        l.e("artist", str4);
        l.e("filePath", str5);
        this.trackId = str;
        this.videoId = str2;
        this.title = str3;
        this.artist = str4;
        this.filePath = str5;
        this.mimeType = str6;
        this.quality = str7;
        this.sizeBytes = j4;
        this.createdAt = j5;
    }

    public final String component1() {
        return this.trackId;
    }

    public final String component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.artist;
    }

    public final String component5() {
        return this.filePath;
    }

    public final String component6() {
        return this.mimeType;
    }

    public final String component7() {
        return this.quality;
    }

    public final long component8() {
        return this.sizeBytes;
    }

    public final long component9() {
        return this.createdAt;
    }

    public final DownloadRecord copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j4, long j5) {
        l.e("trackId", str);
        l.e("videoId", str2);
        l.e("title", str3);
        l.e("artist", str4);
        l.e("filePath", str5);
        return new DownloadRecord(str, str2, str3, str4, str5, str6, str7, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadRecord)) {
            return false;
        }
        DownloadRecord downloadRecord = (DownloadRecord) obj;
        return l.a(this.trackId, downloadRecord.trackId) && l.a(this.videoId, downloadRecord.videoId) && l.a(this.title, downloadRecord.title) && l.a(this.artist, downloadRecord.artist) && l.a(this.filePath, downloadRecord.filePath) && l.a(this.mimeType, downloadRecord.mimeType) && l.a(this.quality, downloadRecord.quality) && this.sizeBytes == downloadRecord.sizeBytes && this.createdAt == downloadRecord.createdAt;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getFilePath() {
        return this.filePath;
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

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iB = j.b(j.b(j.b(j.b(this.trackId.hashCode() * 31, 31, this.videoId), 31, this.title), 31, this.artist), 31, this.filePath);
        String str = this.mimeType;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.quality;
        return Long.hashCode(this.createdAt) + a.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, this.sizeBytes, 31);
    }

    public String toString() {
        String str = this.trackId;
        String str2 = this.videoId;
        String str3 = this.title;
        String str4 = this.artist;
        String str5 = this.filePath;
        String str6 = this.mimeType;
        String str7 = this.quality;
        long j4 = this.sizeBytes;
        long j5 = this.createdAt;
        StringBuilder sbQ = j.q("DownloadRecord(trackId=", str, ", videoId=", str2, ", title=");
        a.l(sbQ, str3, ", artist=", str4, ", filePath=");
        a.l(sbQ, str5, ", mimeType=", str6, ", quality=");
        sbQ.append(str7);
        sbQ.append(", sizeBytes=");
        sbQ.append(j4);
        sbQ.append(", createdAt=");
        sbQ.append(j5);
        sbQ.append(")");
        return sbQ.toString();
    }
}
