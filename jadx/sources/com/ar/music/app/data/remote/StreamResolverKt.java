package com.ar.music.app.data.remote;

import E2.l;
import N2.u;
import N2.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class StreamResolverKt {
    public static final String STREAM_HOST = "stream";
    public static final String STREAM_SCHEME = "armusic";

    public static final Double optDoubleOrNull(JSONObject jSONObject, String str) {
        l.e("<this>", jSONObject);
        l.e("key", str);
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || objOpt == JSONObject.NULL) {
            return null;
        }
        if (objOpt instanceof Number) {
            return Double.valueOf(((Number) objOpt).doubleValue());
        }
        if (objOpt instanceof String) {
            return u.k0((String) objOpt);
        }
        return null;
    }

    public static final Long optLongOrNull(JSONObject jSONObject, String str) {
        l.e("<this>", jSONObject);
        l.e("key", str);
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || objOpt == JSONObject.NULL) {
            return null;
        }
        if (objOpt instanceof Number) {
            return Long.valueOf(((Number) objOpt).longValue());
        }
        if (!(objOpt instanceof String)) {
            return null;
        }
        String str2 = (String) objOpt;
        Long lU0 = v.u0(str2);
        if (lU0 != null) {
            return lU0;
        }
        Double dK0 = u.k0(str2);
        if (dK0 != null) {
            return Long.valueOf((long) dK0.doubleValue());
        }
        return null;
    }
}
