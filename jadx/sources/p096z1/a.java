package p096z1;

import E2.l;
import L0.c;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import p092y1.d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements SQLiteDatabase.CursorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12722b;

    public /* synthetic */ a(int i4, Object obj) {
        this.f12721a = i4;
        this.f12722b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f12721a) {
            case 0:
                d dVar = (d) this.f12722b;
                l.e("$query", dVar);
                l.b(sQLiteQuery);
                dVar.i(new h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                return (Cursor) ((c) this.f12722b).f(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
