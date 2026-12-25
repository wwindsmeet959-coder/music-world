.class public final Lcom/ar/music/app/data/LyricsDoc;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final attributionName:Ljava/lang/String;

.field private final attributionUrl:Ljava/lang/String;

.field private final hasWordSync:Z

.field private final instrumental:Z

.field private final lines:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;"
        }
    .end annotation
.end field

.field private final message:Ljava/lang/String;

.field private final plain:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final provider:Ljava/lang/String;

.field private final source:Ljava/lang/String;

.field private final status:Ljava/lang/String;

.field private final trackId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZ",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "trackId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "status"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "source"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "provider"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lines"

    invoke-static {v0, p7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "plain"

    invoke-static {v0, p8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    .line 9
    iput-object p8, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    .line 10
    iput-boolean p9, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    .line 11
    iput-boolean p10, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    .line 12
    iput-object p11, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V
    .locals 14

    move/from16 v0, p12

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_0

    .line 13
    const-string v1, "LRCLIB"

    move-object v6, v1

    goto :goto_0

    :cond_0
    move-object/from16 v6, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object v7, v2

    goto :goto_1

    :cond_1
    move-object/from16 v7, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_2

    move-object v8, v2

    goto :goto_2

    :cond_2
    move-object/from16 v8, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    .line 14
    sget-object v3, Lr2/t;->d:Lr2/t;

    if-eqz v1, :cond_3

    move-object v9, v3

    goto :goto_3

    :cond_3
    move-object/from16 v9, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    move-object v10, v3

    goto :goto_4

    :cond_4
    move-object/from16 v10, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    const/4 v3, 0x0

    if-eqz v1, :cond_5

    move v11, v3

    goto :goto_5

    :cond_5
    move/from16 v11, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    move v12, v3

    goto :goto_6

    :cond_6
    move/from16 v12, p10

    :goto_6
    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_7

    move-object v13, v2

    goto :goto_7

    :cond_7
    move-object/from16 v13, p11

    :goto_7
    move-object v2, p0

    move-object v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    invoke-direct/range {v2 .. v13}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/LyricsDoc;
    .locals 12

    move-object v0, p0

    move/from16 v1, p12

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-boolean v10, v0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    goto :goto_8

    :cond_8
    move/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-boolean v11, v0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v1, v1, 0x400

    if-eqz v1, :cond_a

    iget-object v1, v0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v1, p11

    :goto_a
    move-object p1, v2

    move-object p2, v3

    move-object p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v9

    move/from16 p9, v10

    move/from16 p10, v11

    move-object/from16 p11, v1

    invoke-virtual/range {p0 .. p11}, Lcom/ar/music/app/data/LyricsDoc;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)Lcom/ar/music/app/data/LyricsDoc;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    return v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    return-object v0
.end method

.method public final component9()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    return v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)Lcom/ar/music/app/data/LyricsDoc;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZ",
            "Ljava/lang/String;",
            ")",
            "Lcom/ar/music/app/data/LyricsDoc;"
        }
    .end annotation

    const-string v0, "trackId"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "status"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "source"

    move-object/from16 v4, p3

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "provider"

    move-object/from16 v5, p4

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lines"

    move-object/from16 v8, p7

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "plain"

    move-object/from16 v9, p8

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/LyricsDoc;

    move-object v1, v0

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    invoke-direct/range {v1 .. v12}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/LyricsDoc;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/LyricsDoc;

    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-boolean v1, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    if-eq v1, v3, :cond_a

    return v2

    :cond_a
    iget-boolean v1, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    return v2

    :cond_c
    return v0
.end method

.method public final getAttributionName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    return-object v0
.end method

.method public final getAttributionUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final getHasWordSync()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    return v0
.end method

.method public final getInstrumental()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    return v0
.end method

.method public final getLines()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricCue;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    return-object v0
.end method

.method public final getPlain()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    return-object v0
.end method

.method public final getProvider()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    return-object v0
.end method

.method public final getSource()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    return-object v0
.end method

.method public final getStatus()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    return-object v0
.end method

.method public final getTrackId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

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

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    if-nez v2, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_2
    add-int/2addr v0, v3

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    iget-object v0, p0, Lcom/ar/music/app/data/LyricsDoc;->trackId:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/LyricsDoc;->status:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/LyricsDoc;->source:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/LyricsDoc;->provider:Ljava/lang/String;

    iget-object v4, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionName:Ljava/lang/String;

    iget-object v5, p0, Lcom/ar/music/app/data/LyricsDoc;->attributionUrl:Ljava/lang/String;

    iget-object v6, p0, Lcom/ar/music/app/data/LyricsDoc;->lines:Ljava/util/List;

    iget-object v7, p0, Lcom/ar/music/app/data/LyricsDoc;->plain:Ljava/util/List;

    iget-boolean v8, p0, Lcom/ar/music/app/data/LyricsDoc;->hasWordSync:Z

    iget-boolean v9, p0, Lcom/ar/music/app/data/LyricsDoc;->instrumental:Z

    iget-object v10, p0, Lcom/ar/music/app/data/LyricsDoc;->message:Ljava/lang/String;

    const-string v11, "LyricsDoc(trackId="

    const-string v12, ", status="

    const-string v13, ", source="

    invoke-static {v11, v0, v12, v1, v13}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", provider="

    const-string v11, ", attributionName="

    invoke-static {v0, v2, v1, v3, v11}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", attributionUrl="

    const-string v2, ", lines="

    invoke-static {v0, v4, v1, v5, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", plain="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", hasWordSync="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", instrumental="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-static {v0, v10, v1}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
