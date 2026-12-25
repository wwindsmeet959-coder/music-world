.class public final Lcom/ar/music/app/data/UserProfile;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final avatarFile:Ljava/lang/String;

.field private final bio:Ljava/lang/String;

.field private final createdAt:J

.field private final displayName:Ljava/lang/String;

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

.field private final showListeningHistory:Z

.field private final showProfilePicture:Z

.field private final showRecentlyPlayed:Z

.field private final themeKey:Ljava/lang/String;

.field private final updatedAt:J

.field private final username:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)V
    .locals 10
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
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZZZJJ)V"
        }
    .end annotation

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    const-string v9, "id"

    invoke-static {v9, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "username"

    invoke-static {v9, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "displayName"

    invoke-static {v9, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "bio"

    invoke-static {v9, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "location"

    invoke-static {v9, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "themeKey"

    invoke-static {v9, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "genres"

    invoke-static {v9, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "favoriteArtists"

    invoke-static {v9, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    .line 3
    iput-object v2, v0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    .line 4
    iput-object v3, v0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    .line 5
    iput-object v4, v0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    .line 6
    iput-object v5, v0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    move-object/from16 v1, p6

    .line 7
    iput-object v1, v0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    .line 8
    iput-object v6, v0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    .line 9
    iput-object v7, v0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    .line 10
    iput-object v8, v0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    move/from16 v1, p10

    .line 11
    iput-boolean v1, v0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    move/from16 v1, p11

    .line 12
    iput-boolean v1, v0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    move/from16 v1, p12

    .line 13
    iput-boolean v1, v0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    move/from16 v1, p13

    .line 14
    iput-boolean v1, v0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    move-wide/from16 v1, p14

    .line 15
    iput-wide v1, v0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    move-wide/from16 v1, p16

    .line 16
    iput-wide v1, v0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJILE2/g;)V
    .locals 21

    move/from16 v0, p18

    and-int/lit8 v1, v0, 0x8

    .line 17
    const-string v2, ""

    if-eqz v1, :cond_0

    move-object v7, v2

    goto :goto_0

    :cond_0
    move-object/from16 v7, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_1

    move-object v8, v2

    goto :goto_1

    :cond_1
    move-object/from16 v8, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    move-object v9, v1

    goto :goto_2

    :cond_2
    move-object/from16 v9, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_3

    .line 18
    const-string v1, "ember"

    move-object v10, v1

    goto :goto_3

    :cond_3
    move-object/from16 v10, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 19
    sget-object v2, Lr2/t;->d:Lr2/t;

    if-eqz v1, :cond_4

    move-object v11, v2

    goto :goto_4

    :cond_4
    move-object/from16 v11, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_5

    move-object v12, v2

    goto :goto_5

    :cond_5
    move-object/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    const/4 v1, 0x0

    move v13, v1

    goto :goto_6

    :cond_6
    move/from16 v13, p10

    :goto_6
    and-int/lit16 v1, v0, 0x400

    const/4 v2, 0x1

    if-eqz v1, :cond_7

    move v14, v2

    goto :goto_7

    :cond_7
    move/from16 v14, p11

    :goto_7
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_8

    move v15, v2

    goto :goto_8

    :cond_8
    move/from16 v15, p12

    :goto_8
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_9

    move/from16 v16, v2

    goto :goto_9

    :cond_9
    move/from16 v16, p13

    :goto_9
    and-int/lit16 v1, v0, 0x2000

    const-wide/16 v2, 0x0

    if-eqz v1, :cond_a

    move-wide/from16 v17, v2

    goto :goto_a

    :cond_a
    move-wide/from16 v17, p14

    :goto_a
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_b

    move-wide/from16 v19, v2

    goto :goto_b

    :cond_b
    move-wide/from16 v19, p16

    :goto_b
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    invoke-direct/range {v3 .. v20}, Lcom/ar/music/app/data/UserProfile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/UserProfile;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJILjava/lang/Object;)Lcom/ar/music/app/data/UserProfile;
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p18

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-boolean v11, v0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-boolean v12, v0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    goto :goto_a

    :cond_a
    move/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-boolean v13, v0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    goto :goto_b

    :cond_b
    move/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-boolean v14, v0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    goto :goto_c

    :cond_c
    move/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    move/from16 p13, v14

    if-eqz v15, :cond_d

    iget-wide v14, v0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    goto :goto_d

    :cond_d
    move-wide/from16 v14, p14

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    move-wide/from16 p14, v14

    if-eqz v1, :cond_e

    iget-wide v14, v0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    goto :goto_e

    :cond_e
    move-wide/from16 v14, p16

    :goto_e
    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move-object/from16 p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v9

    move-object/from16 p9, v10

    move/from16 p10, v11

    move/from16 p11, v12

    move/from16 p12, v13

    move-wide/from16 p16, v14

    invoke-virtual/range {p0 .. p17}, Lcom/ar/music/app/data/UserProfile;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)Lcom/ar/music/app/data/UserProfile;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    return v0
.end method

.method public final component11()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    return v0
.end method

.method public final component12()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    return v0
.end method

.method public final component13()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    return v0
.end method

.method public final component14()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    return-wide v0
.end method

.method public final component15()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    return-wide v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component8()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    return-object v0
.end method

.method public final component9()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)Lcom/ar/music/app/data/UserProfile;
    .locals 20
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
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZZZJJ)",
            "Lcom/ar/music/app/data/UserProfile;"
        }
    .end annotation

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move/from16 v10, p10

    move/from16 v11, p11

    move/from16 v12, p12

    move/from16 v13, p13

    move-wide/from16 v14, p14

    move-wide/from16 v16, p16

    const-string v0, "id"

    move-object/from16 v18, v1

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "username"

    move-object/from16 v1, p2

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "displayName"

    move-object/from16 v1, p3

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "bio"

    move-object/from16 v1, p4

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "location"

    move-object/from16 v1, p5

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "themeKey"

    move-object/from16 v1, p7

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "genres"

    move-object/from16 v1, p8

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "favoriteArtists"

    move-object/from16 v1, p9

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v19, Lcom/ar/music/app/data/UserProfile;

    move-object/from16 v0, v19

    move-object/from16 v1, v18

    invoke-direct/range {v0 .. v17}, Lcom/ar/music/app/data/UserProfile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)V

    return-object v19
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/UserProfile;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/UserProfile;

    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-boolean v1, p0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget-boolean v1, p0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    if-eq v1, v3, :cond_c

    return v2

    :cond_c
    iget-boolean v1, p0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    if-eq v1, v3, :cond_d

    return v2

    :cond_d
    iget-boolean v1, p0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget-wide v3, p0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    iget-wide v5, p1, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_f

    return v2

    :cond_f
    iget-wide v3, p0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    iget-wide v5, p1, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_10

    return v2

    :cond_10
    return v0
.end method

.method public final getAvatarFile()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    return-object v0
.end method

.method public final getBio()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    return-object v0
.end method

.method public final getCreatedAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    return-wide v0
.end method

.method public final getDisplayName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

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

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getLocation()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    return-object v0
.end method

.method public final getShowListeningHistory()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    return v0
.end method

.method public final getShowProfilePicture()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    return v0
.end method

.method public final getShowRecentlyPlayed()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    return v0
.end method

.method public final getThemeKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getUpdatedAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    return-wide v0
.end method

.method public final getUsername()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-wide v2, p0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v1, p0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final isPrivate()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ar/music/app/data/UserProfile;->id:Ljava/lang/String;

    iget-object v2, v0, Lcom/ar/music/app/data/UserProfile;->username:Ljava/lang/String;

    iget-object v3, v0, Lcom/ar/music/app/data/UserProfile;->displayName:Ljava/lang/String;

    iget-object v4, v0, Lcom/ar/music/app/data/UserProfile;->bio:Ljava/lang/String;

    iget-object v5, v0, Lcom/ar/music/app/data/UserProfile;->location:Ljava/lang/String;

    iget-object v6, v0, Lcom/ar/music/app/data/UserProfile;->avatarFile:Ljava/lang/String;

    iget-object v7, v0, Lcom/ar/music/app/data/UserProfile;->themeKey:Ljava/lang/String;

    iget-object v8, v0, Lcom/ar/music/app/data/UserProfile;->genres:Ljava/util/List;

    iget-object v9, v0, Lcom/ar/music/app/data/UserProfile;->favoriteArtists:Ljava/util/List;

    iget-boolean v10, v0, Lcom/ar/music/app/data/UserProfile;->isPrivate:Z

    iget-boolean v11, v0, Lcom/ar/music/app/data/UserProfile;->showListeningHistory:Z

    iget-boolean v12, v0, Lcom/ar/music/app/data/UserProfile;->showRecentlyPlayed:Z

    iget-boolean v13, v0, Lcom/ar/music/app/data/UserProfile;->showProfilePicture:Z

    iget-wide v14, v0, Lcom/ar/music/app/data/UserProfile;->createdAt:J

    move-wide/from16 v16, v14

    iget-wide v14, v0, Lcom/ar/music/app/data/UserProfile;->updatedAt:J

    const-string v0, "UserProfile(id="

    move-wide/from16 v18, v14

    const-string v14, ", username="

    const-string v15, ", displayName="

    invoke-static {v0, v1, v14, v2, v15}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", bio="

    const-string v2, ", location="

    invoke-static {v0, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", avatarFile="

    const-string v2, ", themeKey="

    invoke-static {v0, v5, v1, v6, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", genres="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", favoriteArtists="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isPrivate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showListeningHistory="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showRecentlyPlayed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", showProfilePicture="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", createdAt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v16

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", updatedAt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v18

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
