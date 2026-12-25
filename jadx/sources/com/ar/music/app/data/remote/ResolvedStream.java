package com.ar.music.app.data.remote;

import B.j;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class ResolvedStream {
    public static final int $stable = 0;
    private final Integer bitrateKbps;
    private final String codec;
    private final Long contentLength;
    private final Long expiresAtMs;
    private final Integer itag;
    private final String mimeType;
    private final Integer sampleRateHz;
    private final String servedVia;
    private final String url;
    private final String userAgent;
    private final String videoId;

    public ResolvedStream(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Long l4, Long l5, Integer num3, String str6) {
        l.e("videoId", str);
        l.e("url", str2);
        l.e("userAgent", str3);
        l.e("mimeType", str4);
        l.e("servedVia", str6);
        this.videoId = str;
        this.url = str2;
        this.userAgent = str3;
        this.mimeType = str4;
        this.codec = str5;
        this.bitrateKbps = num;
        this.sampleRateHz = num2;
        this.contentLength = l4;
        this.expiresAtMs = l5;
        this.itag = num3;
        this.servedVia = str6;
    }

    public final String component1() {
        return this.videoId;
    }

    public final Integer component10() {
        return this.itag;
    }

    public final String component11() {
        return this.servedVia;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.userAgent;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final String component5() {
        return this.codec;
    }

    public final Integer component6() {
        return this.bitrateKbps;
    }

    public final Integer component7() {
        return this.sampleRateHz;
    }

    public final Long component8() {
        return this.contentLength;
    }

    public final Long component9() {
        return this.expiresAtMs;
    }

    public final ResolvedStream copy(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Long l4, Long l5, Integer num3, String str6) {
        l.e("videoId", str);
        l.e("url", str2);
        l.e("userAgent", str3);
        l.e("mimeType", str4);
        l.e("servedVia", str6);
        return new ResolvedStream(str, str2, str3, str4, str5, num, num2, l4, l5, num3, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolvedStream)) {
            return false;
        }
        ResolvedStream resolvedStream = (ResolvedStream) obj;
        return l.a(this.videoId, resolvedStream.videoId) && l.a(this.url, resolvedStream.url) && l.a(this.userAgent, resolvedStream.userAgent) && l.a(this.mimeType, resolvedStream.mimeType) && l.a(this.codec, resolvedStream.codec) && l.a(this.bitrateKbps, resolvedStream.bitrateKbps) && l.a(this.sampleRateHz, resolvedStream.sampleRateHz) && l.a(this.contentLength, resolvedStream.contentLength) && l.a(this.expiresAtMs, resolvedStream.expiresAtMs) && l.a(this.itag, resolvedStream.itag) && l.a(this.servedVia, resolvedStream.servedVia);
    }

    public final Integer getBitrateKbps() {
        return this.bitrateKbps;
    }

    public final String getCodec() {
        return this.codec;
    }

    public final Long getContentLength() {
        return this.contentLength;
    }

    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final Integer getItag() {
        return this.itag;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Integer getSampleRateHz() {
        return this.sampleRateHz;
    }

    public final String getServedVia() {
        return this.servedVia;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iB = j.b(j.b(j.b(this.videoId.hashCode() * 31, 31, this.url), 31, this.userAgent), 31, this.mimeType);
        String str = this.codec;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.bitrateKbps;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sampleRateHz;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l4 = this.contentLength;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.expiresAtMs;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num3 = this.itag;
        return this.servedVia.hashCode() + ((iHashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.videoId;
        String str2 = this.url;
        String str3 = this.userAgent;
        String str4 = this.mimeType;
        String str5 = this.codec;
        Integer num = this.bitrateKbps;
        Integer num2 = this.sampleRateHz;
        Long l4 = this.contentLength;
        Long l5 = this.expiresAtMs;
        Integer num3 = this.itag;
        String str6 = this.servedVia;
        StringBuilder sbQ = j.q("ResolvedStream(videoId=", str, ", url=", str2, ", userAgent=");
        p046m0.a.l(sbQ, str3, ", mimeType=", str4, ", codec=");
        sbQ.append(str5);
        sbQ.append(", bitrateKbps=");
        sbQ.append(num);
        sbQ.append(", sampleRateHz=");
        sbQ.append(num2);
        sbQ.append(", contentLength=");
        sbQ.append(l4);
        sbQ.append(", expiresAtMs=");
        sbQ.append(l5);
        sbQ.append(", itag=");
        sbQ.append(num3);
        sbQ.append(", servedVia=");
        return j.n(sbQ, str6, ")");
    }
}
