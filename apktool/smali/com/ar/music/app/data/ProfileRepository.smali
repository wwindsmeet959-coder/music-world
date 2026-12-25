.class public final Lcom/ar/music/app/data/ProfileRepository;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final context:Landroid/content/Context;

.field private final dao:Lcom/ar/music/app/data/db/ProfileDao;

.field private final profiles:LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/f;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ar/music/app/data/db/ProfileDao;)V
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "dao"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileRepository;->dao:Lcom/ar/music/app/data/db/ProfileDao;

    invoke-interface {p2}, Lcom/ar/music/app/data/db/ProfileDao;->observeAll()LT2/f;

    move-result-object p1

    new-instance p2, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1;

    invoke-direct {p2, p1}, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1;-><init>(LT2/f;)V

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileRepository;->profiles:LT2/f;

    return-void
.end method

.method public static final synthetic access$getContext$p(Lcom/ar/music/app/data/ProfileRepository;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/ProfileRepository;->context:Landroid/content/Context;

    return-object p0
.end method

.method public static final synthetic access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/ProfileRepository;->dao:Lcom/ar/music/app/data/db/ProfileDao;

    return-object p0
.end method

.method public static final synthetic access$getPicturesDir(Lcom/ar/music/app/data/ProfileRepository;)Ljava/io/File;
    .locals 0

    invoke-direct {p0}, Lcom/ar/music/app/data/ProfileRepository;->getPicturesDir()Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$newId(Lcom/ar/music/app/data/ProfileRepository;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0}, Lcom/ar/music/app/data/ProfileRepository;->newId()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final getPicturesDir()Ljava/io/File;
    .locals 3

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "profile_pics"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    return-object v0
.end method

.method private final newId()Ljava/lang/String;
    .locals 4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const/16 v2, 0x24

    invoke-static {v2}, Lp3/d;->q(I)V

    invoke-static {v0, v1, v2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, LI2/e;->d:LI2/d;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LI2/e;->e:LI2/a;

    invoke-virtual {v3}, LI2/e;->b()I

    move-result v3

    invoke-static {v2}, Lp3/d;->q(I)V

    invoke-static {v3, v2}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "pf-"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "-"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final avatarFile(Ljava/lang/String;)Ljava/io/File;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/io/File;

    invoke-direct {p0}, Lcom/ar/music/app/data/ProfileRepository;->getPicturesDir()Ljava/io/File;

    move-result-object v2

    invoke-direct {v1, v2, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_1

    move-object v0, v1

    :cond_1
    :goto_0
    return-object v0
.end method

.method public final delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/ProfileRepository$delete$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/ProfileRepository$delete$2;-><init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final deleteAvatarFile(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_1

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-direct {p0}, Lcom/ar/music/app/data/ProfileRepository;->getPicturesDir()Ljava/io/File;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_0
    return-void
.end method

.method public final discardStaged(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    const-string v1, "staging-"

    invoke-static {p1, v0, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-direct {p0}, Lcom/ar/music/app/data/ProfileRepository;->getPicturesDir()Ljava/io/File;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_0
    :goto_0
    return-void
.end method

.method public final find(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/ar/music/app/data/ProfileRepository$find$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/ProfileRepository$find$1;

    iget v1, v0, Lcom/ar/music/app/data/ProfileRepository$find$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ar/music/app/data/ProfileRepository$find$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ar/music/app/data/ProfileRepository$find$1;

    invoke-direct {v0, p0, p2}, Lcom/ar/music/app/data/ProfileRepository$find$1;-><init>(Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lcom/ar/music/app/data/ProfileRepository$find$1;->result:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/ProfileRepository$find$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/ar/music/app/data/ProfileRepository;->dao:Lcom/ar/music/app/data/db/ProfileDao;

    iput v3, v0, Lcom/ar/music/app/data/ProfileRepository$find$1;->label:I

    invoke-interface {p2, p1, v0}, Lcom/ar/music/app/data/db/ProfileDao;->findById(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, Lcom/ar/music/app/data/db/ProfileEntity;

    if-eqz p2, :cond_4

    invoke-static {p2}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object p1

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    :goto_2
    return-object p1
.end method

.method public final findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;

    iget v1, v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;

    invoke-direct {v0, p0, p2}, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;-><init>(Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->result:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/ar/music/app/data/ProfileRepository;->dao:Lcom/ar/music/app/data/db/ProfileDao;

    invoke-static {p1}, Lcom/ar/music/app/data/ProfileKt;->normalizeUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput v3, v0, Lcom/ar/music/app/data/ProfileRepository$findByUsername$1;->label:I

    invoke-interface {p2, p1, v0}, Lcom/ar/music/app/data/db/ProfileDao;->findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, Lcom/ar/music/app/data/db/ProfileEntity;

    if-eqz p2, :cond_4

    invoke-static {p2}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object p1

    goto :goto_2

    :cond_4
    const/4 p1, 0x0

    :goto_2
    return-object p1
.end method

.method public final getProfiles()LT2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileRepository;->profiles:LT2/f;

    return-object v0
.end method

.method public final reset(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/ProfileRepository$reset$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/ProfileRepository$reset$2;-><init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final save(Lcom/ar/music/app/data/ProfileDraft;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/ProfileDraft;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/ProfileRepository$save$2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, Lcom/ar/music/app/data/ProfileRepository$save$2;-><init>(Lcom/ar/music/app/data/ProfileDraft;Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final stageAvatar(Landroid/net/Uri;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/data/ProfileRepository$stageAvatar$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/ProfileRepository$stageAvatar$2;-><init>(Lcom/ar/music/app/data/ProfileRepository;Landroid/net/Uri;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
