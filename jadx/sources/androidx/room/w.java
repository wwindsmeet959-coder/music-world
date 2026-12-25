package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public final int version;

    public w(int i4) {
        this.version = i4;
    }

    public abstract void createAllTables(p092y1.a aVar);

    public abstract void dropAllTables(p092y1.a aVar);

    public abstract void onCreate(p092y1.a aVar);

    public abstract void onOpen(p092y1.a aVar);

    public abstract void onPostMigrate(p092y1.a aVar);

    public abstract void onPreMigrate(p092y1.a aVar);

    public abstract x onValidateSchema(p092y1.a aVar);

    @p064q2.c
    public void validateMigration(p092y1.a aVar) {
        E2.l.e("db", aVar);
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
