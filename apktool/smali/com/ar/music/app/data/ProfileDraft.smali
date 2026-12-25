.class public final Lcom/ar/music/app/data/ProfileDraft;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final bio:Ljava/lang/String;

.field private final displayName:Ljava/lang/String;

.field private final existingAvatarFile:Ljava/lang/String;

.field private final favoriteArtists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final genres:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final id:Ljava/lang/String;

.field private final isPrivate:Z

.field private final location:Ljava/lang/String;

.field private final pendingAvatarFile:Ljava/lang/String;

.field private final removeAvatar:Z

.field private final showListeningHistory:Z

.field private final showProfilePicture:Z

.field private final showRecentlyPlayed:Z

.field private final themeKey:Ljava/lang/String;

.field private final username:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    const/16 v16, 0x7fff

    const/16 v17, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v0 .. v17}, Lcom/ar/music/app/data/ProfileDraft;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZILE2/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZ)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZZZ)V"
        }
    .end annotation

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object/from16 v5, p9

    move-object/from16 v6, p10

    move-object/from16 v7, p11

    const-string v8, "username"

    invoke-static {v8, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "displayName"

    invoke-static {v8, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "bio"

    invoke-static {v8, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "location"

    invoke-static {v8, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "themeKey"

    invoke-static {v8, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "genres"

    invoke-static {v8, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v8, "favoriteArtists"

    invoke-static {v8, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v8, p1

    .line 3
    iput-object v8, v0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    .line 4
    iput-object v1, v0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    .line 5
    iput-object v2, v0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    .line 6
    iput-object v3, v0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    .line 7
    iput-object v4, v0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    move-object v1, p6

    .line 8
    iput-object v1, v0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    move-object/from16 v1, p7

    .line 9
    iput-object v1, v0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    move/from16 v1, p8

    .line 10
    iput-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    .line 11
    iput-object v5, v0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    .line 12
    iput-object v6, v0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    .line 13
    iput-object v7, v0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    move/from16 v1, p12

    .line 14
    iput-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    move/from16 v1, p13

    .line 15
    iput-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    move/from16 v1, p14

    .line 16
    iput-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    move/from16 v1, p15

    .line 17
    iput-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZILE2/g;)V
    .locals 16

    move/from16 v0, p16

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 18
    const-string v4, ""

    if-eqz v3, :cond_1

    move-object v3, v4

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_2

    move-object v5, v4

    goto :goto_2

    :cond_2
    move-object/from16 v5, p3

    :goto_2
    and-int/lit8 v6, v0, 0x8

    if-eqz v6, :cond_3

    move-object v6, v4

    goto :goto_3

    :cond_3
    move-object/from16 v6, p4

    :goto_3
    and-int/lit8 v7, v0, 0x10

    if-eqz v7, :cond_4

    goto :goto_4

    :cond_4
    move-object/from16 v4, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    move-object v7, v2

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    goto :goto_6

    :cond_6
    move-object/from16 v2, p7

    :goto_6
    and-int/lit16 v8, v0, 0x80

    const/4 v9, 0x0

    if-eqz v8, :cond_7

    move v8, v9

    goto :goto_7

    :cond_7
    move/from16 v8, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    .line 19
    const-string v10, "ember"

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    .line 20
    sget-object v12, Lr2/t;->d:Lr2/t;

    if-eqz v11, :cond_9

    move-object v11, v12

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v13, v0, 0x400

    if-eqz v13, :cond_a

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    goto :goto_b

    :cond_b
    move/from16 v9, p12

    :goto_b
    and-int/lit16 v13, v0, 0x1000

    const/4 v14, 0x1

    if-eqz v13, :cond_c

    move v13, v14

    goto :goto_c

    :cond_c
    move/from16 v13, p13

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_d

    move v15, v14

    goto :goto_d

    :cond_d
    move/from16 v15, p14

    :goto_d
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_e

    goto :goto_e

    :cond_e
    move/from16 v14, p15

    :goto_e
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p3, v3

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v4

    move-object/from16 p7, v7

    move-object/from16 p8, v2

    move/from16 p9, v8

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move/from16 p13, v9

    move/from16 p14, v13

    move/from16 p15, v15

    move/from16 p16, v14

    invoke-direct/range {p1 .. p16}, Lcom/ar/music/app/data/ProfileDraft;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ProfileDraft;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZILjava/lang/Object;)Lcom/ar/music/app/data/ProfileDraft;
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-boolean v9, v0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-boolean v13, v0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    goto :goto_b

    :cond_b
    move/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-boolean v14, v0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    goto :goto_c

    :cond_c
    move/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-boolean v15, v0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    goto :goto_d

    :cond_d
    move/from16 v15, p14

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    if-eqz v1, :cond_e

    iget-boolean v1, v0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    goto :goto_e

    :cond_e
    move/from16 v1, p15

    :goto_e
    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move-object/from16 p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move/from16 p8, v9

    move-object/from16 p9, v10

    move-object/from16 p10, v11

    move-object/from16 p11, v12

    move/from16 p12, v13

    move/from16 p13, v14

    move/from16 p14, v15

    move/from16 p15, v1

    invoke-virtual/range {p0 .. p15}, Lcom/ar/music/app/data/ProfileDraft;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZ)Lcom/ar/music/app/data/ProfileDraft;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    return-object v0
.end method

.method public final component11()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    return-object v0
.end method

.method public final component12()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    return v0
.end method

.method public final component13()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    return v0
.end method

.method public final component14()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    return v0
.end method

.method public final component15()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    return v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final component8()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    return v0
.end method

.method public final component9()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZ)Lcom/ar/music/app/data/ProfileDraft;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZZZ)",
            "Lcom/ar/music/app/data/ProfileDraft;"
        }
    .end annotation

    const-string v0, "username"

    move-object/from16 v3, p2

    invoke-static {v0, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "displayName"

    move-object/from16 v4, p3

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "bio"

    move-object/from16 v5, p4

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "location"

    move-object/from16 v6, p5

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "themeKey"

    move-object/from16 v10, p9

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "genres"

    move-object/from16 v11, p10

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "favoriteArtists"

    move-object/from16 v12, p11

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/ProfileDraft;

    move-object v1, v0

    move-object/from16 v2, p1

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v13, p12

    move/from16 v14, p13

    move/from16 v15, p14

    move/from16 v16, p15

    invoke-direct/range {v1 .. v16}, Lcom/ar/music/app/data/ProfileDraft;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZ)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ProfileDraft;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ProfileDraft;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    if-eq v1, v3, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    if-eq v1, v3, :cond_d

    return v2

    :cond_d
    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    if-eq v1, v3, :cond_f

    return v2

    :cond_f
    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    iget-boolean p1, p1, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    if-eq v1, p1, :cond_10

    return v2

    :cond_10
    return v0
.end method

.method public final getBio()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    return-object v0
.end method

.method public final getDisplayName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    return-object v0
.end method

.method public final getExistingAvatarFile()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final getFavoriteArtists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    return-object v0
.end method

.method public final getGenres()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getLocation()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    return-object v0
.end method

.method public final getPendingAvatarFile()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final getRemoveAvatar()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    return v0
.end method

.method public final getShowListeningHistory()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    return v0
.end method

.method public final getShowProfilePicture()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    return v0
.end method

.method public final getShowRecentlyPlayed()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    return v0
.end method

.method public final getThemeKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getUsername()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    const/16 v2, 0x1f

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    invoke-static {v0, v2, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    invoke-static {v0, v2, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    invoke-static {v0, v2, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    invoke-static {v0, v2, v3}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    if-nez v3, :cond_1

    move v3, v1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    invoke-static {v0, v2, v1}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    invoke-static {v0, v2, v1}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    invoke-static {v1, v0, v2}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    invoke-static {v1, v0, v2}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    invoke-static {v0, v2, v1}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    invoke-static {v0, v2, v1}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    invoke-static {v0, v2, v1}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final isPrivate()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ar/music/app/data/ProfileDraft;->id:Ljava/lang/String;

    iget-object v2, v0, Lcom/ar/music/app/data/ProfileDraft;->username:Ljava/lang/String;

    iget-object v3, v0, Lcom/ar/music/app/data/ProfileDraft;->displayName:Ljava/lang/String;

    iget-object v4, v0, Lcom/ar/music/app/data/ProfileDraft;->bio:Ljava/lang/String;

    iget-object v5, v0, Lcom/ar/music/app/data/ProfileDraft;->location:Ljava/lang/String;

    iget-object v6, v0, Lcom/ar/music/app/data/ProfileDraft;->existingAvatarFile:Ljava/lang/String;

    iget-object v7, v0, Lcom/ar/music/app/data/ProfileDraft;->pendingAvatarFile:Ljava/lang/String;

    iget-boolean v8, v0, Lcom/ar/music/app/data/ProfileDraft;->removeAvatar:Z

    iget-object v9, v0, Lcom/ar/music/app/data/ProfileDraft;->themeKey:Ljava/lang/String;

    iget-object v10, v0, Lcom/ar/music/app/data/ProfileDraft;->genres:Ljava/util/List;

    iget-object v11, v0, Lcom/ar/music/app/data/ProfileDraft;->favoriteArtists:Ljava/util/List;

    iget-boolean v12, v0, Lcom/ar/music/app/data/ProfileDraft;->isPrivate:Z

    iget-boolean v13, v0, Lcom/ar/music/app/data/ProfileDraft;->showListeningHistory:Z

    iget-boolean v14, v0, Lcom/ar/music/app/data/ProfileDraft;->showRecentlyPlayed:Z

    iget-boolean v15, v0, Lcom/ar/music/app/data/ProfileDraft;->showProfilePicture:Z

    const-string v0, "ProfileDraft(id="

    move/from16 v16, v15

    const-string v15, ", username="

    move/from16 v17, v14

    const-string v14, ", displayName="

    invoke-static {v0, v1, v15, v2, v14}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", bio="

    const-string v2, ", location="

    invoke-static {v0, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", existingAvatarFile="

    const-string v2, ", pendingAvatarFile="

    invoke-static {v0, v5, v1, v6, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", removeAvatar="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", themeKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", genres="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", favoriteArtists="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isPrivate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showListeningHistory="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showRecentlyPlayed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showProfilePicture="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
