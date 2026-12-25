.class final Lcom/ar/music/app/data/ProfileRepository$reset$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/ProfileRepository;->reset(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw2/i;",
        "LD2/e;"
    }
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.ProfileRepository$reset$2"
    f = "ProfileRepository.kt"
    l = {
        0xa3,
        0xb2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $id:Ljava/lang/String;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/ProfileRepository;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/ProfileRepository;",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->$id:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/ProfileRepository$reset$2;

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->$id:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, Lcom/ar/music/app/data/ProfileRepository$reset$2;-><init>(Lcom/ar/music/app/data/ProfileRepository;Ljava/lang/String;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/w;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$reset$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/ProfileRepository$reset$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/ProfileRepository$reset$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$reset$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v1, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/UserProfile;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v2, p1

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v2}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v2

    iget-object v5, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->$id:Ljava/lang/String;

    iput v4, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->label:I

    invoke-interface {v2, v5, v0}, Lcom/ar/music/app/data/db/ProfileDao;->findById(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_0
    check-cast v2, Lcom/ar/music/app/data/db/ProfileEntity;

    if-eqz v2, :cond_6

    invoke-static {v2}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v4

    if-nez v4, :cond_4

    goto :goto_2

    :cond_4
    iget-object v2, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v4}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/ar/music/app/data/ProfileRepository;->deleteAvatarFile(Ljava/lang/String;)V

    sget-object v13, Lr2/t;->d:Lr2/t;

    move-object v12, v13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v20

    const/16 v22, 0x2007

    const/16 v23, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v8, ""

    const-string v9, ""

    const/4 v10, 0x0

    const-string v11, "ember"

    const/4 v14, 0x0

    const/4 v15, 0x1

    const/16 v16, 0x1

    const/16 v17, 0x1

    const-wide/16 v18, 0x0

    invoke-static/range {v4 .. v23}, Lcom/ar/music/app/data/UserProfile;->copy$default(Lcom/ar/music/app/data/UserProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJILjava/lang/Object;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v2

    iget-object v4, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v4}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v4

    invoke-static {v2}, Lcom/ar/music/app/data/db/DbKt;->toEntity(Lcom/ar/music/app/data/UserProfile;)Lcom/ar/music/app/data/db/ProfileEntity;

    move-result-object v5

    iput-object v2, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/ar/music/app/data/ProfileRepository$reset$2;->label:I

    invoke-interface {v4, v5, v0}, Lcom/ar/music/app/data/db/ProfileDao;->upsert(Lcom/ar/music/app/data/db/ProfileEntity;Lu2/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_5

    return-object v1

    :cond_5
    move-object v1, v2

    :goto_1
    return-object v1

    :cond_6
    :goto_2
    const/4 v1, 0x0

    return-object v1
.end method
