package p096z1;

import A1.a;
import C.C0028l;
import E2.l;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p013d1.AbstractC0551d;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f12730j = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f12731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f12732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0028l f12733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12736i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str, final c cVar, final C0028l c0028l) {
        super(context, str, null, c0028l.f507e, new DatabaseErrorHandler() { // from class: z1.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                l.e("$callback", c0028l);
                c cVar2 = cVar;
                int i4 = f.f12730j;
                l.d("dbObj", sQLiteDatabase);
                b bVarK = AbstractC0551d.k(cVar2, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVarK + ".path");
                SQLiteDatabase sQLiteDatabase2 = bVarK.f12724d;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        C0028l.c(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        bVarK.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            l.d("p.second", obj);
                            C0028l.c((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            C0028l.c(path2);
                        }
                    }
                }
            }
        });
        l.e("context", context);
        l.e("callback", c0028l);
        this.f12731d = context;
        this.f12732e = cVar;
        this.f12733f = c0028l;
        if (str == null) {
            str = UUID.randomUUID().toString();
            l.d("randomUUID().toString()", str);
        }
        this.f12735h = new a(str, context.getCacheDir());
    }

    public final p092y1.a b(boolean z3) {
        a aVar = this.f12735h;
        try {
            aVar.a((this.f12736i || getDatabaseName() == null) ? false : true);
            this.f12734g = false;
            SQLiteDatabase sQLiteDatabaseI = i(z3);
            if (!this.f12734g) {
                return c(sQLiteDatabaseI);
            }
            close();
            return b(z3);
        } finally {
            aVar.b();
        }
    }

    public final b c(SQLiteDatabase sQLiteDatabase) {
        l.e("sqLiteDatabase", sQLiteDatabase);
        return AbstractC0551d.k(this.f12732e, sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        a aVar = this.f12735h;
        try {
            HashMap map = a.f153d;
            aVar.getClass();
            aVar.a(false);
            super.close();
            this.f12732e.f12725a = null;
            this.f12736i = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase f(boolean z3) {
        if (z3) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            l.d("{\n                super.…eDatabase()\n            }", writableDatabase);
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        l.d("{\n                super.…eDatabase()\n            }", readableDatabase);
        return readableDatabase;
    }

    public final SQLiteDatabase i(boolean z3) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z4 = this.f12736i;
        Context context = this.f12731d;
        if (databaseName != null && !z4 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return f(z3);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return f(z3);
            } catch (Throwable th) {
                super.close();
                if (!(th instanceof e)) {
                    if (th instanceof SQLiteException) {
                        throw th;
                    }
                    throw th;
                }
                e eVar = th;
                int iB = AbstractC0649j.b(eVar.f12728d);
                Throwable th2 = eVar.f12729e;
                if (iB == 0 || iB == 1 || iB == 2 || iB == 3 || !(th2 instanceof SQLiteException)) {
                    throw th2;
                }
                context.deleteDatabase(databaseName);
                try {
                    return f(z3);
                } catch (e e4) {
                    throw e4.f12729e;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        l.e("db", sQLiteDatabase);
        boolean z3 = this.f12734g;
        C0028l c0028l = this.f12733f;
        if (!z3 && c0028l.f507e != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            c(sQLiteDatabase);
            c0028l.getClass();
        } catch (Throwable th) {
            throw new e(th, 1);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        l.e("sqLiteDatabase", sQLiteDatabase);
        try {
            this.f12733f.f(c(sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(th, 2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i4, int i5) {
        l.e("db", sQLiteDatabase);
        this.f12734g = true;
        try {
            C0028l c0028l = this.f12733f;
            b bVarC = c(sQLiteDatabase);
            c0028l.getClass();
            c0028l.h(bVarC, i4, i5);
        } catch (Throwable th) {
            throw new e(th, 4);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        l.e("db", sQLiteDatabase);
        if (!this.f12734g) {
            try {
                this.f12733f.g(c(sQLiteDatabase));
            } catch (Throwable th) {
                throw new e(th, 5);
            }
        }
        this.f12736i = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i4, int i5) {
        l.e("sqLiteDatabase", sQLiteDatabase);
        this.f12734g = true;
        try {
            this.f12733f.h(c(sQLiteDatabase), i4, i5);
        } catch (Throwable th) {
            throw new e(th, 3);
        }
    }
}
