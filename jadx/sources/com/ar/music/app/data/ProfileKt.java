package com.ar.music.app.data;

import E2.l;
import N2.o;
import N2.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016e1.f;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileKt {
    public static final int PROFILE_ARTIST_MAX_LEN = 30;
    public static final int PROFILE_BIO_MAX = 160;
    public static final int PROFILE_LOCATION_MAX = 40;
    public static final int PROFILE_MAX_ARTISTS = 8;
    public static final int PROFILE_MAX_GENRES = 6;
    private static final List<ProfileTheme> PROFILE_THEMES = m.u(new ProfileTheme("ember", "Ember", 4292896059L, 4289019676L, 4284162611L), new ProfileTheme("aurora", "Aurora", 4281240459L, 4282080169L, 4280954212L), new ProfileTheme("dusk", "Dusk", 4287257845L, 4283117187L, 4280949581L), new ProfileTheme("rose", "Rose", 4292433274L, 4288294743L, 4283046451L), new ProfileTheme("forest", "Forest", 4282289754L, 4280246085L, 4279515697L), new ProfileTheme("gold", "Gold", 4292257867L, 4288309790L, 4283053075L), new ProfileTheme("mono", "Mono", 4285229936L, 4281216563L, 4279505942L));
    private static final List<String> PROFILE_GENRES = m.u("Pop", "Hip-Hop", "R&B", "Rock", "Indie", "Electronic", "Bollywood", "Punjabi", "Jazz", "Classical", "Lo-fi", "Metal", "Folk", "Ambient", "Soul", "Country");

    public static final String consentLine() {
        return "Profiles are stored only on this device. They are not uploaded and cannot be seen by other AR MUSIC users.";
    }

    public static final List<String> getPROFILE_GENRES() {
        return PROFILE_GENRES;
    }

    public static final List<ProfileTheme> getPROFILE_THEMES() {
        return PROFILE_THEMES;
    }

    public static final String normalizeUsername(String str) {
        l.e("raw", str);
        String lowerCase = o.b1(str).toString().toLowerCase(Locale.ROOT);
        l.d("toLowerCase(...)", lowerCase);
        return lowerCase;
    }

    public static final String profileInitials(String str, String str2) {
        List listL;
        l.e("displayName", str);
        l.e("username", str2);
        String string = o.b1(str).toString();
        if (string.length() == 0) {
            string = o.b1(str2).toString();
        }
        Pattern patternCompile = Pattern.compile("\\s+");
        l.d("compile(...)", patternCompile);
        l.e("input", string);
        o.Q0(0);
        Matcher matcher = patternCompile.matcher(string);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(string.subSequence(iEnd, string.length()).toString());
            listL = arrayList;
        } else {
            listL = f.l(string.toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listL) {
            if (!o.G0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() >= 2) {
            String upperCase = o.a1(1, (String) arrayList2.get(0)).concat(o.a1(1, (String) arrayList2.get(1))).toUpperCase(Locale.ROOT);
            l.d("toUpperCase(...)", upperCase);
            return upperCase;
        }
        if (string.length() >= 2) {
            String upperCase2 = o.a1(2, string).toUpperCase(Locale.ROOT);
            l.d("toUpperCase(...)", upperCase2);
            return upperCase2;
        }
        if (string.length() <= 0) {
            return "AR";
        }
        String upperCase3 = o.a1(1, string).toUpperCase(Locale.ROOT);
        l.d("toUpperCase(...)", upperCase3);
        return upperCase3;
    }

    public static final ProfileTheme profileTheme(String str) {
        Object next;
        l.e("key", str);
        Iterator<T> it = PROFILE_THEMES.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!l.a(((ProfileTheme) next).getKey(), str));
        ProfileTheme profileTheme = (ProfileTheme) next;
        return profileTheme == null ? (ProfileTheme) p067r2.l.H(PROFILE_THEMES) : profileTheme;
    }

    public static final String validateDisplayName(String str) {
        l.e("raw", str);
        String string = o.b1(str).toString();
        if (string.length() == 0) {
            return "Add a display name.";
        }
        if (string.length() > 40) {
            return "Display names can be at most 40 characters.";
        }
        return null;
    }

    public static final String validateUsername(String str) {
        l.e("raw", str);
        String strNormalizeUsername = normalizeUsername(str);
        if (strNormalizeUsername.length() == 0) {
            return "Choose a username.";
        }
        if (strNormalizeUsername.length() < 3) {
            return "Usernames need at least 3 characters.";
        }
        if (strNormalizeUsername.length() > 20) {
            return "Usernames can be at most 20 characters.";
        }
        if (strNormalizeUsername.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (!Character.isLetterOrDigit(strNormalizeUsername.charAt(0))) {
            return "Start with a letter or number.";
        }
        for (int i4 = 0; i4 < strNormalizeUsername.length(); i4++) {
            char cCharAt = strNormalizeUsername.charAt(i4);
            if ((!Character.isLetterOrDigit(cCharAt) || cCharAt >= 128) && cCharAt != '_' && cCharAt != '.') {
                return "Use only a–z, 0–9, dots and underscores.";
            }
        }
        if (v.l0(strNormalizeUsername, false, ".") || o.v0(strNormalizeUsername, "..", false)) {
            return "Dots cannot be consecutive or at the end.";
        }
        return null;
    }
}
