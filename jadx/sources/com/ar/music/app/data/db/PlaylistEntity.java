package com.ar.music.app.data.db;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class PlaylistEntity {
    public static final int $stable = 0;
    private final String artStyle;
    private final long createdAt;
    private final String description;
    private final String id;
    private final String name;
    private final String paletteKey;
    private final String trackIdsJson;

    public PlaylistEntity(String str, String str2, String str3, String str4, String str5, String str6, long j4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("description", str3);
        l.e("trackIdsJson", str4);
        l.e("paletteKey", str5);
        l.e("artStyle", str6);
        this.id = str;
        this.name = str2;
        this.description = str3;
        this.trackIdsJson = str4;
        this.paletteKey = str5;
        this.artStyle = str6;
        this.createdAt = j4;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.trackIdsJson;
    }

    public final String component5() {
        return this.paletteKey;
    }

    public final String component6() {
        return this.artStyle;
    }

    public final long component7() {
        return this.createdAt;
    }

    public final PlaylistEntity copy(String str, String str2, String str3, String str4, String str5, String str6, long j4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("description", str3);
        l.e("trackIdsJson", str4);
        l.e("paletteKey", str5);
        l.e("artStyle", str6);
        return new PlaylistEntity(str, str2, str3, str4, str5, str6, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaylistEntity)) {
            return false;
        }
        PlaylistEntity playlistEntity = (PlaylistEntity) obj;
        return l.a(this.id, playlistEntity.id) && l.a(this.name, playlistEntity.name) && l.a(this.description, playlistEntity.description) && l.a(this.trackIdsJson, playlistEntity.trackIdsJson) && l.a(this.paletteKey, playlistEntity.paletteKey) && l.a(this.artStyle, playlistEntity.artStyle) && this.createdAt == playlistEntity.createdAt;
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final String getTrackIdsJson() {
        return this.trackIdsJson;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + j.b(j.b(j.b(j.b(j.b(this.id.hashCode() * 31, 31, this.name), 31, this.description), 31, this.trackIdsJson), 31, this.paletteKey), 31, this.artStyle);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.description;
        String str4 = this.trackIdsJson;
        String str5 = this.paletteKey;
        String str6 = this.artStyle;
        long j4 = this.createdAt;
        StringBuilder sbQ = j.q("PlaylistEntity(id=", str, ", name=", str2, ", description=");
        a.l(sbQ, str3, ", trackIdsJson=", str4, ", paletteKey=");
        a.l(sbQ, str5, ", artStyle=", str6, ", createdAt=");
        return j.h(j4, ")", sbQ);
    }
}
