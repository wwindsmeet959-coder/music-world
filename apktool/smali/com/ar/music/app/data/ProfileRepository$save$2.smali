.class final Lcom/ar/music/app/data/ProfileRepository$save$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/ProfileRepository;->save(Lcom/ar/music/app/data/ProfileDraft;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.ProfileRepository$save$2"
    f = "ProfileRepository.kt"
    l = {
        0x60,
        0x65,
        0x93
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $draft:Lcom/ar/music/app/data/ProfileDraft;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/ProfileRepository;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileDraft;Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/ProfileDraft;",
            "Lcom/ar/music/app/data/ProfileRepository;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/ProfileRepository$save$2;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    iget-object v2, p0, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-direct {v0, v1, v2, p2}, Lcom/ar/music/app/data/ProfileRepository$save$2;-><init>(Lcom/ar/music/app/data/ProfileDraft;Lcom/ar/music/app/data/ProfileRepository;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$save$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/ProfileRepository$save$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/ProfileRepository$save$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ProfileRepository$save$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v1, p0

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->label:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v5, :cond_2

    if-eq v0, v4, :cond_1

    if-ne v0, v3, :cond_0

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/ar/music/app/data/UserProfile;

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LE2/w;

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_16

    :catchall_0
    move-exception v0

    goto/16 :goto_18

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$4:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/UserProfile;

    iget-object v4, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$3:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    check-cast v8, LQ2/w;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v12, v4

    move-object v11, v5

    move-object v9, v7

    move-object/from16 v4, p1

    move-object v5, v0

    goto/16 :goto_3

    :cond_2
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$3:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    check-cast v8, LQ2/w;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v9, v8

    move-object v8, v7

    move-object v7, v5

    move-object/from16 v5, p1

    goto/16 :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, LQ2/w;

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getUsername()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileKt;->normalizeUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getDisplayName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileKt;->validateDisplayName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-eqz v12, :cond_4

    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x2

    const/4 v14, 0x0

    move-object v9, v0

    invoke-direct/range {v9 .. v14}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_4
    invoke-static {v7}, Lcom/ar/music/app/data/ProfileKt;->validateUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v8, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    move-object v2, v8

    move-object v5, v0

    invoke-direct/range {v2 .. v7}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v8

    :cond_5
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getBio()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v9

    const/16 v10, 0xa0

    if-le v9, v10, :cond_6

    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v13, 0x0

    const-string v14, "Bio can be at most 160 characters."

    const/4 v12, 0x0

    const/4 v15, 0x2

    const/16 v16, 0x0

    move-object v11, v0

    invoke-direct/range {v11 .. v16}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_6
    iget-object v9, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v9}, Lcom/ar/music/app/data/ProfileDraft;->getLocation()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    const/16 v11, 0x28

    if-le v10, v11, :cond_7

    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v14, 0x0

    const-string v15, "Location can be at most 40 characters."

    const/4 v13, 0x0

    const/16 v16, 0x2

    const/16 v17, 0x0

    move-object v12, v0

    invoke-direct/range {v12 .. v17}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_7
    iget-object v10, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v10}, Lcom/ar/music/app/data/ProfileDraft;->getId()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_9

    iget-object v11, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v11}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v11

    iput-object v8, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    iput-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    iput-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    iput-object v9, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$3:Ljava/lang/Object;

    iput v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->label:I

    invoke-interface {v11, v10, v1}, Lcom/ar/music/app/data/db/ProfileDao;->findById(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v2, :cond_8

    return-object v2

    :cond_8
    move-object/from16 v27, v7

    move-object v7, v0

    move-object v0, v9

    move-object v9, v8

    move-object/from16 v8, v27

    :goto_0
    check-cast v5, Lcom/ar/music/app/data/db/ProfileEntity;

    goto :goto_1

    :cond_9
    const/4 v5, 0x0

    move-object/from16 v27, v7

    move-object v7, v0

    move-object v0, v9

    move-object v9, v8

    move-object/from16 v8, v27

    :goto_1
    if-eqz v5, :cond_a

    invoke-static {v5}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v5

    goto :goto_2

    :cond_a
    const/4 v5, 0x0

    :goto_2
    iget-object v10, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v10}, Lcom/ar/music/app/data/ProfileDraft;->getId()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_b

    if-nez v5, :cond_b

    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v13, 0x0

    const-string v14, "That profile no longer exists."

    const/4 v12, 0x0

    const/4 v15, 0x2

    const/16 v16, 0x0

    move-object v11, v0

    invoke-direct/range {v11 .. v16}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_b
    iget-object v10, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v10}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v10

    iput-object v9, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    iput-object v8, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    iput-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    iput-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$3:Ljava/lang/Object;

    iput-object v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$4:Ljava/lang/Object;

    iput v4, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->label:I

    invoke-interface {v10, v8, v1}, Lcom/ar/music/app/data/db/ProfileDao;->findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v2, :cond_c

    return-object v2

    :cond_c
    move-object v12, v0

    move-object v11, v7

    move-object v9, v8

    :goto_3
    check-cast v4, Lcom/ar/music/app/data/db/ProfileEntity;

    if-eqz v4, :cond_f

    invoke-virtual {v4}, Lcom/ar/music/app/data/db/ProfileEntity;->getId()Ljava/lang/String;

    move-result-object v0

    if-eqz v5, :cond_d

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v7

    goto :goto_4

    :cond_d
    const/4 v7, 0x0

    :goto_4
    invoke-static {v0, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {v4}, Lcom/ar/music/app/data/db/ProfileEntity;->getDisplayName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_e

    const-string v0, "another profile"

    :cond_e
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\u201c@"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\u201d is already used by "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " on this device."

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v3, v0

    invoke-direct/range {v3 .. v8}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_f
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    if-eqz v5, :cond_11

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_10

    goto :goto_6

    :cond_10
    :goto_5
    move-object v8, v0

    goto :goto_7

    :cond_11
    :goto_6
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileRepository;->access$newId(Lcom/ar/music/app/data/ProfileRepository;)Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :goto_7
    if-eqz v5, :cond_12

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v0

    move-object v4, v0

    goto :goto_8

    :cond_12
    const/4 v4, 0x0

    :goto_8
    new-instance v13, LE2/w;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    iput-object v4, v13, LE2/w;->d:Ljava/lang/Object;

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getPendingAvatarFile()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_15

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v7, "avatar-"

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "-"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, ".jpg"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    iget-object v10, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    :try_start_1
    new-instance v3, Ljava/io/File;

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileRepository;->access$getPicturesDir(Lcom/ar/music/app/data/ProfileRepository;)Ljava/io/File;

    move-result-object v6

    invoke-virtual {v10}, Lcom/ar/music/app/data/ProfileDraft;->getPendingAvatarFile()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v3, v6, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v6, Ljava/io/File;

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileRepository;->access$getPicturesDir(Lcom/ar/music/app/data/ProfileRepository;)Ljava/io/File;

    move-result-object v0

    invoke-direct {v6, v0, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_9

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_9
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v6, v0, Lq2/k;

    if-eqz v6, :cond_13

    move-object v0, v3

    :cond_13
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_a

    :cond_14
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getPendingAvatarFile()Ljava/lang/String;

    move-result-object v7

    :goto_a
    iput-object v7, v13, LE2/w;->d:Ljava/lang/Object;

    goto :goto_b

    :cond_15
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getRemoveAvatar()Z

    move-result v0

    if-eqz v0, :cond_16

    const/4 v3, 0x0

    iput-object v3, v13, LE2/w;->d:Ljava/lang/Object;

    :cond_16
    :goto_b
    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ProfileDraft;->getGenres()Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_17
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_19

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Ljava/lang/String;

    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->getPROFILE_GENRES()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_18

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_18
    const/16 v6, 0xa

    goto :goto_d

    :cond_19
    invoke-static {v0}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    const/4 v3, 0x6

    invoke-static {v0, v3}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    iget-object v3, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v3}, Lcom/ar/music/app/data/ProfileDraft;->getFavoriteArtists()Ljava/util/List;

    move-result-object v3

    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v3, v7}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    const/16 v10, 0x1e

    invoke-static {v10, v7}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_1a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1b
    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1c

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_1b

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_1c
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object/from16 p1, v3

    move-object v3, v10

    check-cast v3, Ljava/lang/String;

    move-wide/from16 v16, v14

    sget-object v14, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v14}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v14, "toLowerCase(...)"

    invoke-static {v14, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1d

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    move-object/from16 v3, p1

    move-wide/from16 v14, v16

    goto :goto_10

    :cond_1e
    move-wide/from16 v16, v14

    const/16 v3, 0x8

    invoke-static {v7, v3}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v3

    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->getPROFILE_THEMES()Ljava/util/List;

    move-result-object v6

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_20

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v14, v10

    check-cast v14, Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v14}, Lcom/ar/music/app/data/ProfileTheme;->getKey()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->getThemeKey()Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1f

    goto :goto_11

    :cond_20
    const/4 v10, 0x0

    :goto_11
    check-cast v10, Lcom/ar/music/app/data/ProfileTheme;

    if-eqz v10, :cond_22

    invoke-virtual {v10}, Lcom/ar/music/app/data/ProfileTheme;->getKey()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_21

    goto :goto_13

    :cond_21
    :goto_12
    move-object v14, v6

    goto :goto_14

    :cond_22
    :goto_13
    const-string v6, "ember"

    goto :goto_12

    :goto_14
    new-instance v6, Lcom/ar/music/app/data/UserProfile;

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->getDisplayName()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v7, v13, LE2/w;->d:Ljava/lang/Object;

    move-object v15, v7

    check-cast v15, Ljava/lang/String;

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->isPrivate()Z

    move-result v18

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->getShowListeningHistory()Z

    move-result v19

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->getShowRecentlyPlayed()Z

    move-result v20

    iget-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileDraft;->getShowProfilePicture()Z

    move-result v21

    if-eqz v5, :cond_23

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getCreatedAt()J

    move-result-wide v22

    goto :goto_15

    :cond_23
    move-wide/from16 v22, v16

    :goto_15
    move-object v7, v6

    move-object v5, v13

    move-object v13, v15

    move-wide/from16 v25, v16

    move-object v15, v0

    move-object/from16 v16, v3

    move/from16 v17, v18

    move/from16 v18, v19

    move/from16 v19, v20

    move/from16 v20, v21

    move-wide/from16 v21, v22

    move-wide/from16 v23, v25

    invoke-direct/range {v7 .. v24}, Lcom/ar/music/app/data/UserProfile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)V

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    :try_start_2
    invoke-static {v0}, Lcom/ar/music/app/data/ProfileRepository;->access$getDao$p(Lcom/ar/music/app/data/ProfileRepository;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v0

    invoke-static {v6}, Lcom/ar/music/app/data/db/DbKt;->toEntity(Lcom/ar/music/app/data/UserProfile;)Lcom/ar/music/app/data/db/ProfileEntity;

    move-result-object v3

    iput-object v4, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$0:Ljava/lang/Object;

    iput-object v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$1:Ljava/lang/Object;

    iput-object v6, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$2:Ljava/lang/Object;

    const/4 v7, 0x0

    iput-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$3:Ljava/lang/Object;

    iput-object v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->L$4:Ljava/lang/Object;

    const/4 v7, 0x3

    iput v7, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->label:I

    invoke-interface {v0, v3, v1}, Lcom/ar/music/app/data/db/ProfileDao;->upsert(Lcom/ar/music/app/data/db/ProfileEntity;Lu2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v0, v2, :cond_24

    return-object v2

    :cond_24
    move-object v3, v5

    move-object v2, v6

    :goto_16
    :try_start_3
    sget-object v0, Lq2/y;->a:Lq2/y;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_17
    move-object/from16 v27, v4

    move-object v4, v2

    move-object/from16 v2, v27

    goto :goto_19

    :catchall_2
    move-exception v0

    move-object v3, v5

    move-object v2, v6

    :goto_18
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    goto :goto_17

    :goto_19
    iget-object v5, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->$draft:Lcom/ar/music/app/data/ProfileDraft;

    iget-object v6, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-static {v0}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_26

    invoke-virtual {v5}, Lcom/ar/music/app/data/ProfileDraft;->getPendingAvatarFile()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_25

    iget-object v0, v3, LE2/w;->d:Ljava/lang/Object;

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_25

    iget-object v0, v3, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v6, v0}, Lcom/ar/music/app/data/ProfileRepository;->deleteAvatarFile(Ljava/lang/String;)V

    :cond_25
    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v9, 0x0

    const-string v10, "Could not save this profile. Try again."

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/4 v12, 0x0

    move-object v7, v0

    invoke-direct/range {v7 .. v12}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0

    :cond_26
    if-eqz v2, :cond_27

    iget-object v0, v3, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    iget-object v0, v1, Lcom/ar/music/app/data/ProfileRepository$save$2;->this$0:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v0, v2}, Lcom/ar/music/app/data/ProfileRepository;->deleteAvatarFile(Ljava/lang/String;)V

    :cond_27
    new-instance v0, Lcom/ar/music/app/data/ProfileSaveResult;

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v7, 0x0

    move-object v2, v0

    invoke-direct/range {v2 .. v7}, Lcom/ar/music/app/data/ProfileSaveResult;-><init>(ZLcom/ar/music/app/data/UserProfile;Ljava/lang/String;ILE2/g;)V

    return-object v0
.end method
