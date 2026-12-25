package com.ar.music.app.data;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class Palette {
    public static final int $stable = 0;
    private final String accent;
    private final String base;
    private final String deep;
    private final String glow;
    private final String ink;
    private final String key;
    private final String paper;

    public Palette(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        l.e("key", str);
        l.e("ink", str2);
        l.e(TtmlNode.RUBY_BASE, str3);
        l.e("deep", str4);
        l.e("accent", str5);
        l.e("glow", str6);
        l.e("paper", str7);
        this.key = str;
        this.ink = str2;
        this.base = str3;
        this.deep = str4;
        this.accent = str5;
        this.glow = str6;
        this.paper = str7;
    }

    public static /* synthetic */ Palette copy$default(Palette palette, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = palette.key;
        }
        if ((i4 & 2) != 0) {
            str2 = palette.ink;
        }
        String str8 = str2;
        if ((i4 & 4) != 0) {
            str3 = palette.base;
        }
        String str9 = str3;
        if ((i4 & 8) != 0) {
            str4 = palette.deep;
        }
        String str10 = str4;
        if ((i4 & 16) != 0) {
            str5 = palette.accent;
        }
        String str11 = str5;
        if ((i4 & 32) != 0) {
            str6 = palette.glow;
        }
        String str12 = str6;
        if ((i4 & 64) != 0) {
            str7 = palette.paper;
        }
        return palette.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.ink;
    }

    public final String component3() {
        return this.base;
    }

    public final String component4() {
        return this.deep;
    }

    public final String component5() {
        return this.accent;
    }

    public final String component6() {
        return this.glow;
    }

    public final String component7() {
        return this.paper;
    }

    public final Palette copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        l.e("key", str);
        l.e("ink", str2);
        l.e(TtmlNode.RUBY_BASE, str3);
        l.e("deep", str4);
        l.e("accent", str5);
        l.e("glow", str6);
        l.e("paper", str7);
        return new Palette(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Palette)) {
            return false;
        }
        Palette palette = (Palette) obj;
        return l.a(this.key, palette.key) && l.a(this.ink, palette.ink) && l.a(this.base, palette.base) && l.a(this.deep, palette.deep) && l.a(this.accent, palette.accent) && l.a(this.glow, palette.glow) && l.a(this.paper, palette.paper);
    }

    public final String getAccent() {
        return this.accent;
    }

    public final String getBase() {
        return this.base;
    }

    public final String getDeep() {
        return this.deep;
    }

    public final String getGlow() {
        return this.glow;
    }

    public final String getInk() {
        return this.ink;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPaper() {
        return this.paper;
    }

    public int hashCode() {
        return this.paper.hashCode() + j.b(j.b(j.b(j.b(j.b(this.key.hashCode() * 31, 31, this.ink), 31, this.base), 31, this.deep), 31, this.accent), 31, this.glow);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.ink;
        String str3 = this.base;
        String str4 = this.deep;
        String str5 = this.accent;
        String str6 = this.glow;
        String str7 = this.paper;
        StringBuilder sbQ = j.q("Palette(key=", str, ", ink=", str2, ", base=");
        a.l(sbQ, str3, ", deep=", str4, ", accent=");
        a.l(sbQ, str5, ", glow=", str6, ", paper=");
        return j.n(sbQ, str7, ")");
    }
}
