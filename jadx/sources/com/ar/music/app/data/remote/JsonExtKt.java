package com.ar.music.app.data.remote;

import D2.c;
import E2.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class JsonExtKt {
    public static final JSONArray arr(JSONObject jSONObject, String str) {
        l.e("key", str);
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static final boolean bool(JSONObject jSONObject, String str) {
        l.e("key", str);
        if (jSONObject != null) {
            return jSONObject.optBoolean(str, false);
        }
        return false;
    }

    public static final JSONObject obj(JSONObject jSONObject, String str) {
        l.e("key", str);
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    public static final JSONObject objAt(JSONArray jSONArray, int i4) {
        if (jSONArray == null || i4 < 0 || i4 >= jSONArray.length()) {
            return null;
        }
        return jSONArray.optJSONObject(i4);
    }

    public static final List<JSONObject> objects(JSONArray jSONArray) {
        if (jSONArray == null) {
            return t.f10570d;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        return arrayList;
    }

    public static final List<String> strings(JSONArray jSONArray) {
        if (jSONArray == null) {
            return t.f10570d;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            Object objOpt = jSONArray.opt(i4);
            if (objOpt instanceof String) {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    public static final String text(JSONObject jSONObject, String str) {
        Object objOpt;
        l.e("key", str);
        return (jSONObject == null || (objOpt = jSONObject.opt(str)) == null || objOpt == JSONObject.NULL) ? "" : objOpt.toString();
    }

    public static final String textOrNull(JSONObject jSONObject, String str) {
        l.e("key", str);
        String strText = text(jSONObject, str);
        if (strText.length() > 0) {
            return strText;
        }
        return null;
    }

    public static final void walk(Object obj, int i4, c cVar) {
        l.e("visit", cVar);
        walk$go(i4, cVar, obj, 0);
    }

    public static /* synthetic */ void walk$default(Object obj, int i4, c cVar, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            i4 = 40;
        }
        walk(obj, i4, cVar);
    }

    private static final void walk$go(int i4, c cVar, Object obj, int i5) {
        if (obj == null || i5 > i4) {
            return;
        }
        if (obj instanceof JSONObject) {
            cVar.invoke(obj);
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                walk$go(i4, cVar, jSONObject.opt(itKeys.next()), i5 + 1);
            }
            return;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                walk$go(i4, cVar, jSONArray.opt(i6), i5 + 1);
            }
        }
    }
}
