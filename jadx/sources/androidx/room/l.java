package androidx.room;

import android.database.sqlite.SQLiteConstraintException;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f7012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f7013b;

    public l(k kVar, j jVar) {
        this.f7012a = kVar;
        this.f7013b = jVar;
    }

    public static void a(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message == null) {
            throw sQLiteConstraintException;
        }
        if (!N2.o.v0(message, "unique", true) && !N2.o.v0(message, "2067", false) && !N2.o.v0(message, "1555", false)) {
            throw sQLiteConstraintException;
        }
    }

    public final void b(Object obj) {
        try {
            this.f7012a.insert(obj);
        } catch (SQLiteConstraintException e4) {
            a(e4);
            this.f7013b.handle(obj);
        }
    }
}
