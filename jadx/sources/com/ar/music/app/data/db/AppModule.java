package com.ar.music.app.data.db;

import B.j;
import E2.l;
import N2.o;
import P1.n;
import android.app.ActivityManager;
import android.content.Context;
import androidx.room.i;
import androidx.room.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p078u1.c;
import p082v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule {
    public static final int $stable = 0;
    public static final AppModule INSTANCE = new AppModule();
    private static final AppModule$MIGRATION_1_2$1 MIGRATION_1_2 = new a() { // from class: com.ar.music.app.data.db.AppModule$MIGRATION_1_2$1
        @Override // p082v1.a
        public void migrate(p092y1.a aVar) {
            l.e("db", aVar);
            aVar.g("CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `displayName` TEXT NOT NULL, `bio` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarFile` TEXT, `themeKey` TEXT NOT NULL, `genresJson` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `isPrivate` INTEGER NOT NULL, `showListeningHistory` INTEGER NOT NULL, `showRecentlyPlayed` INTEGER NOT NULL, `showProfilePicture` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        }
    };

    private AppModule() {
    }

    public final ArDatabase provideDatabase(Context context) {
        String str;
        int i4 = 2;
        l.e("context", context);
        if (o.G0(ArDatabase.NAME)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        n nVar = new n(2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        a[] aVarArr = {MIGRATION_1_2};
        HashSet hashSet = new HashSet();
        a aVar = aVarArr[0];
        hashSet.add(Integer.valueOf(aVar.startVersion));
        hashSet.add(Integer.valueOf(aVar.endVersion));
        nVar.a((a[]) Arrays.copyOf(aVarArr, 1));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(j.g(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
            }
        }
        c cVar = new c(9);
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && !activityManager.isLowRamDevice()) {
            i4 = 3;
        }
        i iVar = new i(context, cVar, nVar, arrayList, i4, linkedHashSet, arrayList2, arrayList3);
        Package r4 = ArDatabase.class.getPackage();
        l.b(r4);
        String name = r4.getName();
        String canonicalName = ArDatabase.class.getCanonicalName();
        l.b(canonicalName);
        l.d("fullPackage", name);
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            l.d("this as java.lang.String).substring(startIndex)", canonicalName);
        }
        String strReplace = canonicalName.replace('.', '_');
        l.d("replace(...)", strReplace);
        String strConcat = strReplace.concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + '.' + strConcat;
            }
            Class<?> cls = Class.forName(str, true, ArDatabase.class.getClassLoader());
            l.c("null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>", cls);
            v vVar = (v) cls.getDeclaredConstructor(null).newInstance(null);
            vVar.init(iVar);
            return (ArDatabase) vVar;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + ArDatabase.class.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + ArDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + ArDatabase.class.getCanonicalName());
        }
    }

    public final DownloadDao provideDownloadDao(ArDatabase arDatabase) {
        l.e("db", arDatabase);
        return arDatabase.downloadDao();
    }

    public final PlaylistDao providePlaylistDao(ArDatabase arDatabase) {
        l.e("db", arDatabase);
        return arDatabase.playlistDao();
    }

    public final ProfileDao provideProfileDao(ArDatabase arDatabase) {
        l.e("db", arDatabase);
        return arDatabase.profileDao();
    }

    public final TrackDao provideTrackDao(ArDatabase arDatabase) {
        l.e("db", arDatabase);
        return arDatabase.trackDao();
    }
}
