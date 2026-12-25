package p096z1;

import A.A;
import E2.l;
import L0.c;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import p092y1.a;
import p092y1.d;
import p092y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f12723e = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SQLiteDatabase f12724d;

    public b(SQLiteDatabase sQLiteDatabase) {
        l.e("delegate", sQLiteDatabase);
        this.f12724d = sQLiteDatabase;
    }

    @Override // p092y1.a
    public final boolean D() {
        SQLiteDatabase sQLiteDatabase = this.f12724d;
        l.e("sQLiteDatabase", sQLiteDatabase);
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // p092y1.a
    public final void F() {
        this.f12724d.setTransactionSuccessful();
    }

    @Override // p092y1.a
    public final void H() {
        this.f12724d.beginTransactionNonExclusive();
    }

    @Override // p092y1.a
    public final Cursor N(String str) {
        l.e("query", str);
        return q(new A(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12724d.close();
    }

    @Override // p092y1.a
    public final void d() {
        this.f12724d.endTransaction();
    }

    @Override // p092y1.a
    public final void e() {
        this.f12724d.beginTransaction();
    }

    @Override // p092y1.a
    public final void g(String str) {
        l.e("sql", str);
        this.f12724d.execSQL(str);
    }

    @Override // p092y1.a
    public final boolean isOpen() {
        return this.f12724d.isOpen();
    }

    @Override // p092y1.a
    public final e p(String str) {
        l.e("sql", str);
        SQLiteStatement sQLiteStatementCompileStatement = this.f12724d.compileStatement(str);
        l.d("delegate.compileStatement(sql)", sQLiteStatementCompileStatement);
        return new i(sQLiteStatementCompileStatement);
    }

    @Override // p092y1.a
    public final Cursor q(d dVar) {
        l.e("query", dVar);
        Cursor cursorRawQueryWithFactory = this.f12724d.rawQueryWithFactory(new a(1, new c(1, dVar)), dVar.f(), f12723e, null);
        l.d("delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)", cursorRawQueryWithFactory);
        return cursorRawQueryWithFactory;
    }

    @Override // p092y1.a
    public final Cursor r(d dVar, CancellationSignal cancellationSignal) {
        l.e("query", dVar);
        String strF = dVar.f();
        String[] strArr = f12723e;
        l.b(cancellationSignal);
        a aVar = new a(0, dVar);
        SQLiteDatabase sQLiteDatabase = this.f12724d;
        l.e("sQLiteDatabase", sQLiteDatabase);
        l.e("sql", strF);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(aVar, strF, strArr, null, cancellationSignal);
        l.d("sQLiteDatabase.rawQueryW…ationSignal\n            )", cursorRawQueryWithFactory);
        return cursorRawQueryWithFactory;
    }

    @Override // p092y1.a
    public final boolean y() {
        return this.f12724d.inTransaction();
    }
}
