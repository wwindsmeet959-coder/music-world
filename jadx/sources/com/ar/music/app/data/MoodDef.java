package com.ar.music.app.data;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class MoodDef {
    public static final int $stable = 0;
    private final String blurb;
    private final String id;
    private final String label;

    public MoodDef(String str, String str2, String str3) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("label", str2);
        l.e("blurb", str3);
        this.id = str;
        this.label = str2;
        this.blurb = str3;
    }

    public static /* synthetic */ MoodDef copy$default(MoodDef moodDef, String str, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = moodDef.id;
        }
        if ((i4 & 2) != 0) {
            str2 = moodDef.label;
        }
        if ((i4 & 4) != 0) {
            str3 = moodDef.blurb;
        }
        return moodDef.copy(str, str2, str3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.blurb;
    }

    public final MoodDef copy(String str, String str2, String str3) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("label", str2);
        l.e("blurb", str3);
        return new MoodDef(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MoodDef)) {
            return false;
        }
        MoodDef moodDef = (MoodDef) obj;
        return l.a(this.id, moodDef.id) && l.a(this.label, moodDef.label) && l.a(this.blurb, moodDef.blurb);
    }

    public final String getBlurb() {
        return this.blurb;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return this.blurb.hashCode() + j.b(this.id.hashCode() * 31, 31, this.label);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.label;
        return j.n(j.q("MoodDef(id=", str, ", label=", str2, ", blurb="), this.blurb, ")");
    }
}
