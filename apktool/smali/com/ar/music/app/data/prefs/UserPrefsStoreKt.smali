.class public final Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final synthetic $$delegatedProperties:[LL2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LL2/e;"
        }
    .end annotation
.end field

.field private static final arDataStore$delegate:LH2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LE2/q;

    const-string v1, "arDataStore"

    const-string v2, "getArDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;"

    const-class v3, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;

    invoke-direct {v0, v3, v1, v2}, LE2/q;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, LE2/x;->a:LE2/y;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    new-array v1, v1, [LL2/e;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->$$delegatedProperties:[LL2/e;

    sget-object v0, Lk1/a;->e:Lk1/a;

    sget-object v1, LQ2/F;->a:LX2/e;

    sget-object v1, LX2/d;->f:LX2/d;

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object v1

    invoke-static {v1}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v1

    new-instance v2, Lk1/b;

    invoke-direct {v2, v0, v1}, Lk1/b;-><init>(LD2/c;LQ2/w;)V

    sput-object v2, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->arDataStore$delegate:LH2/a;

    return-void
.end method

.method public static final synthetic access$getArDataStore(Landroid/content/Context;)Lh1/h;
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->getArDataStore(Landroid/content/Context;)Lh1/h;

    move-result-object p0

    return-object p0
.end method

.method private static final getArDataStore(Landroid/content/Context;)Lh1/h;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lh1/h;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->arDataStore$delegate:LH2/a;

    sget-object v1, Lcom/ar/music/app/data/prefs/UserPrefsStoreKt;->$$delegatedProperties:[LL2/e;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    check-cast v0, Lk1/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "thisRef"

    invoke-static {v2, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "property"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v0, Lk1/b;->d:Ll1/d;

    if-nez v1, :cond_1

    iget-object v1, v0, Lk1/b;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lk1/b;->d:Ll1/d;

    if-nez v2, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    iget-object v2, v0, Lk1/b;->a:LD2/c;

    const-string v3, "applicationContext"

    invoke-static {v3, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v2, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    iget-object v3, v0, Lk1/b;->b:LQ2/w;

    new-instance v4, LC/c0;

    const/4 v5, 0x4

    invoke-direct {v4, p0, v0, v5}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const-string p0, "migrations"

    invoke-static {p0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p0, Lj1/f;

    sget-object v5, Lu3/o;->a:Lu3/v;

    new-instance v6, LA/z;

    const/16 v7, 0x17

    invoke-direct {v6, v7, v4}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0, v5, v6}, Lj1/f;-><init>(Lu3/v;LA/z;)V

    new-instance v4, Ll1/d;

    new-instance v5, LI0/E;

    const/16 v6, 0x13

    invoke-direct {v5, v6}, LI0/E;-><init>(I)V

    new-instance v6, Lh1/d;

    const/4 v7, 0x0

    invoke-direct {v6, v2, v7}, Lh1/d;-><init>(Ljava/util/List;Lu2/d;)V

    invoke-static {v6}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    new-instance v6, Lh1/P;

    invoke-direct {v6, p0, v2, v5, v3}, Lh1/P;-><init>(Lj1/f;Ljava/util/List;LI0/E;LQ2/w;)V

    invoke-direct {v4, v6}, Ll1/d;-><init>(Lh1/h;)V

    new-instance p0, Ll1/d;

    invoke-direct {p0, v4}, Ll1/d;-><init>(Lh1/h;)V

    iput-object p0, v0, Lk1/b;->d:Ll1/d;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object p0, v0, Lk1/b;->d:Ll1/d;

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    move-object v1, p0

    goto :goto_2

    :goto_1
    monitor-exit v1

    throw p0

    :cond_1
    :goto_2
    return-object v1
.end method
