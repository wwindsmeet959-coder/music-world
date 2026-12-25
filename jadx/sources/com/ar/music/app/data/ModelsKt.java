package com.ar.music.app.data;

import N2.o;
import android.graphics.Color;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p064q2.a;
import p064q2.k;
import p067r2.l;
import p067r2.m;
import p067r2.n;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class ModelsKt {
    private static final List<String> ART_STYLES;
    public static final String FALLBACK_PALETTE_KEY = "slate";
    private static final Map<String, MoodDef> MOOD_DEFS;
    private static final List<String> MOOD_IDS = m.u("sad", "romantic", "party", "happy", "chill", "focus", "workout", "devotional", "nostalgic", "intense", "normal");
    private static final List<Palette> PALETTES;
    private static final Map<String, Palette> PALETTE_MAP;

    static {
        List listU = m.u(new MoodDef("sad", "Sad", "Heartbreak, tears, letting go"), new MoodDef("romantic", "Romance", "Love songs and slow dances"), new MoodDef("party", "Party", "Dance floors, DJs and celebrations"), new MoodDef("chill", "Chill", "Lo-fi, acoustic and slow evenings"), new MoodDef("happy", "Feel good", "Sunshine, smiles and good vibes"), new MoodDef("focus", "Focus", "Study, work and deep concentration"), new MoodDef("workout", "Workout", "Gym, running and high energy"), new MoodDef("devotional", "Devotional", "Bhajans, Sufi, qawwali and prayers"), new MoodDef("intense", "Intense", "Rock, rap, rage and gaming"), new MoodDef("nostalgic", "Nostalgic", "Old classics and throwbacks"), new MoodDef("normal", "Normal", "Everyday hits and popular songs"));
        int iN = x.n(n.y(listU, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Object obj : listU) {
            linkedHashMap.put(((MoodDef) obj).getId(), obj);
        }
        MOOD_DEFS = linkedHashMap;
        List listU2 = m.u(new Palette("coral", "#231512", "#F7D9C4", "#EE9B78", "#E8623C", "#FFD8A8", "#FFF8EF"), new Palette("cobalt", "#0B1730", "#BBD7F2", "#5E93D8", "#1F5BC4", "#FFE9B8", "#F4F9FF"), new Palette("olive", "#1E2416", "#DDE3C4", "#A5B27A", "#5E6B3A", "#F4C98B", "#FBF9EF"), new Palette("teal", "#07201F", "#B8E2DC", "#47A9A2", "#0E7B7A", "#F8D8A0", "#F1FBF9"), new Palette("rose", "#2B171C", "#F3D4D2", "#D99391", "#A63E4A", "#F8E2BE", "#FFF8F6"), new Palette("amber", "#281A0C", "#F6D9A8", "#E0A14A", "#B4621A", "#FFF0C9", "#FFF9EC"), new Palette("saffron", "#2A1B06", "#FFE08A", "#FFB33E", "#E65A1F", "#FFF4C7", "#FFFBEF"), new Palette(FALLBACK_PALETTE_KEY, "#141C26", "#CBD6E2", "#7F95AE", "#3B5372", "#F4E1B7", "#F6F9FC"), new Palette("forest", "#102019", "#C9DCCB", "#6D9C80", "#245B43", "#F1D9A7", "#F7FBF7"), new Palette("mono", "#141414", "#E9E7E1", "#B8B4AB", "#F2442E", "#F4F0E6", "#FCFBF7"), new Palette("plum", "#21161F", "#E4D0DF", "#B58BB2", "#76436F", "#F6DDBF", "#FCF7FB"), new Palette("mint", "#0D2521", "#D5EFE3", "#8FD0B6", "#2C8C72", "#FBE8B5", "#F7FDFA"));
        int iN2 = x.n(n.y(listU2, 10));
        if (iN2 < 16) {
            iN2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iN2);
        for (Object obj2 : listU2) {
            linkedHashMap2.put(((Palette) obj2).getKey(), obj2);
        }
        List<Palette> listY = l.Y(linkedHashMap2.values());
        PALETTES = listY;
        int iN3 = x.n(n.y(listY, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iN3 >= 16 ? iN3 : 16);
        for (Object obj3 : listY) {
            linkedHashMap3.put(((Palette) obj3).getKey(), obj3);
        }
        PALETTE_MAP = linkedHashMap3;
        ART_STYLES = m.u("orbit", "ripple", "horizon", "bloom", "veil", "tide", "fold", "paper", "solar", "monolith", "totem", "echo");
    }

    public static final List<Album> albumsFromTracks(Collection<Track> collection) {
        String str;
        E2.l.e("tracks", collection);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collection) {
            String albumId = ((Track) obj).getAlbumId();
            Object arrayList = linkedHashMap.get(albumId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(albumId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            Track track = (Track) l.H(list);
            String albumTitle = track.getAlbumTitle();
            if (o.G0(albumTitle)) {
                albumTitle = "Single";
            }
            String str3 = albumTitle;
            String artistId = track.getArtistId();
            String primaryArtist = track.getPrimaryArtist();
            ArrayList arrayList3 = new ArrayList(n.y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Track) it.next()).getId());
            }
            String paletteKey = track.getPaletteKey();
            String artStyle = track.getArtStyle();
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str = null;
                    break;
                }
                String artworkUrl = ((Track) it2.next()).getArtworkUrl();
                if (artworkUrl != null) {
                    str = artworkUrl;
                    break;
                }
            }
            arrayList2.add(new Album(str2, str3, artistId, primaryArtist, arrayList3, paletteKey, artStyle, str));
        }
        return arrayList2;
    }

    public static final List<Artist> artistsFromTracks(Collection<Track> collection) {
        String str;
        E2.l.e("tracks", collection);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collection) {
            String artistId = ((Track) obj).getArtistId();
            Object arrayList = linkedHashMap.get(artistId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(artistId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            Track track = (Track) l.H(list);
            String primaryArtist = track.getPrimaryArtist();
            ArrayList arrayList3 = new ArrayList(n.y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Track) it.next()).getId());
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str = null;
                    break;
                }
                String artworkUrl = ((Track) it2.next()).getArtworkUrl();
                if (artworkUrl != null) {
                    str = artworkUrl;
                    break;
                }
            }
            arrayList2.add(new Artist(str2, primaryArtist, arrayList3, str, track.getPaletteKey(), track.getArtStyle()));
        }
        return arrayList2;
    }

    public static final long asColor(String str) {
        Object objB;
        E2.l.e("<this>", str);
        try {
            objB = new C0518u(AbstractC0514p.c(Color.parseColor(str)));
        } catch (Throwable th) {
            objB = a.b(th);
        }
        Object c0518u = new C0518u(C0518u.f7294c);
        if (objB instanceof k) {
            objB = c0518u;
        }
        return ((C0518u) objB).f7301a;
    }

    public static final String formatBytes(long j4) {
        if (j4 <= 0) {
            return "";
        }
        if (j4 >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j4 / 1048576.0d)}, 1));
        }
        return Math.max(1L, Math.round(j4 / 1024.0d)) + " KB";
    }

    public static final String formatDuration(Number number) {
        E2.l.e("seconds", number);
        double dDoubleValue = number.doubleValue();
        long j4 = (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue <= 0.0d) ? 0L : (long) dDoubleValue;
        long j5 = 60;
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4 / j5), Long.valueOf(j4 % j5)}, 2));
    }

    public static final List<String> getART_STYLES() {
        return ART_STYLES;
    }

    public static final Map<String, MoodDef> getMOOD_DEFS() {
        return MOOD_DEFS;
    }

    public static final List<String> getMOOD_IDS() {
        return MOOD_IDS;
    }

    public static final List<Palette> getPALETTES() {
        return PALETTES;
    }

    public static final String hash36(String str) {
        E2.l.e("input", str);
        int length = str.length();
        int iCharAt = 5381;
        for (int i4 = 0; i4 < length; i4++) {
            iCharAt = (iCharAt << 5) + iCharAt + str.charAt(i4);
        }
        String string = Long.toString(((long) iCharAt) & 4294967295L, 36);
        E2.l.d("toString(...)", string);
        return string;
    }

    public static final String moodLabel(String str) {
        String label;
        MoodDef moodDef = MOOD_DEFS.get(str);
        return (moodDef == null || (label = moodDef.getLabel()) == null) ? "Normal" : label;
    }

    public static final Palette paletteFor(String str) {
        Map<String, Palette> map = PALETTE_MAP;
        Palette palette = map.get(str);
        return palette == null ? (Palette) x.l(FALLBACK_PALETTE_KEY, map) : palette;
    }
}
