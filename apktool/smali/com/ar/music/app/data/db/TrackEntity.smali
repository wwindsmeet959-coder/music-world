.class public final Lcom/ar/music/app/data/db/TrackEntity;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final albumTitle:Ljava/lang/String;

.field private final artStyle:Ljava/lang/String;

.field private final artistLine:Ljava/lang/String;

.field private final artistsJson:Ljava/lang/String;

.field private final artworkUrl:Ljava/lang/String;

.field private final durationSec:I

.field private final explicit:Z

.field private final id:Ljava/lang/String;

.field private final isDemo:Z

.field private final mood:Ljava/lang/String;

.field private final paletteKey:Ljava/lang/String;

.field private final plays:Ljava/lang/String;

.field private final providerId:Ljava/lang/String;

.field private final title:Ljava/lang/String;

.field private final videoId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p11

    move-object/from16 v7, p12

    move-object/from16 v8, p13

    move-object/from16 v9, p14

    const-string v10, "id"

    invoke-static {v10, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "title"

    invoke-static {v10, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "artistsJson"

    invoke-static {v10, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "artistLine"

    invoke-static {v10, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "albumTitle"

    invoke-static {v10, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "mood"

    invoke-static {v10, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "providerId"

    invoke-static {v10, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "paletteKey"

    invoke-static {v10, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "artStyle"

    invoke-static {v10, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    move-object v1, p2

    iput-object v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    iput-object v2, v0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    iput-object v3, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    iput-object v4, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    iput-object v5, v0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    move/from16 v1, p7

    iput v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    move-object/from16 v1, p8

    iput-object v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    move-object/from16 v1, p9

    iput-object v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    move/from16 v1, p10

    iput-boolean v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    iput-object v6, v0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    iput-object v7, v0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    iput-object v8, v0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    iput-object v9, v0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    move/from16 v1, p15

    iput-boolean v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/db/TrackEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Lcom/ar/music/app/data/db/TrackEntity;
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget v8, v0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-boolean v11, v0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-object v14, v0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-object v15, v0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    if-eqz v1, :cond_e

    iget-boolean v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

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

    move/from16 p7, v8

    move-object/from16 p8, v9

    move-object/from16 p9, v10

    move/from16 p10, v11

    move-object/from16 p11, v12

    move-object/from16 p12, v13

    move-object/from16 p13, v14

    move-object/from16 p14, v15

    move/from16 p15, v1

    invoke-virtual/range {p0 .. p15}, Lcom/ar/music/app/data/db/TrackEntity;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/ar/music/app/data/db/TrackEntity;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    return v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    return-object v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    return-object v0
.end method

.method public final component13()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component14()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final component15()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    return v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    return v0
.end method

.method public final component8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final component9()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/ar/music/app/data/db/TrackEntity;
    .locals 17

    const-string v0, "id"

    move-object/from16 v2, p1

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    move-object/from16 v4, p3

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistsJson"

    move-object/from16 v5, p4

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artistLine"

    move-object/from16 v6, p5

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "albumTitle"

    move-object/from16 v7, p6

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "mood"

    move-object/from16 v12, p11

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "providerId"

    move-object/from16 v13, p12

    invoke-static {v0, v13}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    move-object/from16 v14, p13

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    move-object/from16 v15, p14

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/db/TrackEntity;

    move-object v1, v0

    move-object/from16 v3, p2

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    move/from16 v16, p15

    invoke-direct/range {v1 .. v16}, Lcom/ar/music/app/data/db/TrackEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/db/TrackEntity;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/db/TrackEntity;

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    iget v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-boolean v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    return v2

    :cond_e
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-boolean v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    iget-boolean p1, p1, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    if-eq v1, p1, :cond_10

    return v2

    :cond_10
    return v0
.end method

.method public final getAlbumTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistLine()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistsJson()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final getDurationSec()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    return v0
.end method

.method public final getExplicit()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getMood()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaletteKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getPlays()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    return-object v0
.end method

.method public final getProviderId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final getVideoId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    if-nez v2, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_2
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final isDemo()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ar/music/app/data/db/TrackEntity;->id:Ljava/lang/String;

    iget-object v2, v0, Lcom/ar/music/app/data/db/TrackEntity;->videoId:Ljava/lang/String;

    iget-object v3, v0, Lcom/ar/music/app/data/db/TrackEntity;->title:Ljava/lang/String;

    iget-object v4, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistsJson:Ljava/lang/String;

    iget-object v5, v0, Lcom/ar/music/app/data/db/TrackEntity;->artistLine:Ljava/lang/String;

    iget-object v6, v0, Lcom/ar/music/app/data/db/TrackEntity;->albumTitle:Ljava/lang/String;

    iget v7, v0, Lcom/ar/music/app/data/db/TrackEntity;->durationSec:I

    iget-object v8, v0, Lcom/ar/music/app/data/db/TrackEntity;->artworkUrl:Ljava/lang/String;

    iget-object v9, v0, Lcom/ar/music/app/data/db/TrackEntity;->plays:Ljava/lang/String;

    iget-boolean v10, v0, Lcom/ar/music/app/data/db/TrackEntity;->explicit:Z

    iget-object v11, v0, Lcom/ar/music/app/data/db/TrackEntity;->mood:Ljava/lang/String;

    iget-object v12, v0, Lcom/ar/music/app/data/db/TrackEntity;->providerId:Ljava/lang/String;

    iget-object v13, v0, Lcom/ar/music/app/data/db/TrackEntity;->paletteKey:Ljava/lang/String;

    iget-object v14, v0, Lcom/ar/music/app/data/db/TrackEntity;->artStyle:Ljava/lang/String;

    iget-boolean v15, v0, Lcom/ar/music/app/data/db/TrackEntity;->isDemo:Z

    const-string v0, "TrackEntity(id="

    move/from16 v16, v15

    const-string v15, ", videoId="

    move-object/from16 v17, v13

    const-string v13, ", title="

    invoke-static {v0, v1, v15, v2, v13}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", artistsJson="

    const-string v2, ", artistLine="

    invoke-static {v0, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", albumTitle="

    const-string v2, ", durationSec="

    invoke-static {v0, v5, v1, v6, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", artworkUrl="

    const-string v2, ", plays="

    invoke-static {v0, v7, v1, v8, v2}, LB/j;->x(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", explicit="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", mood="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", providerId="

    const-string v2, ", paletteKey="

    invoke-static {v0, v11, v1, v12, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", artStyle="

    const-string v2, ", isDemo="

    move-object/from16 v3, v17

    invoke-static {v0, v3, v1, v14, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
