.class public final Lcom/ar/music/app/data/Track;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/Track$$serializer;,
        Lcom/ar/music/app/data/Track$Companion;
    }
.end annotation


# static fields
.field private static final $childSerializers:[Lkotlinx/serialization/KSerializer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation
.end field

.field public static final $stable:I

.field public static final Companion:Lcom/ar/music/app/data/Track$Companion;


# instance fields
.field private final albumTitle:Ljava/lang/String;

.field private final artStyle:Ljava/lang/String;

.field private final artistLine:Ljava/lang/String;

.field private final artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lcom/ar/music/app/data/Track$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/Track$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/Track;->Companion:Lcom/ar/music/app/data/Track$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/Track;->$stable:I

    new-instance v2, Ld3/c;

    sget-object v3, Ld3/a0;->a:Ld3/a0;

    invoke-direct {v2, v3}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/16 v3, 0xf

    new-array v3, v3, [Lkotlinx/serialization/KSerializer;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v4, 0x1

    aput-object v1, v3, v4

    const/4 v4, 0x2

    aput-object v1, v3, v4

    const/4 v4, 0x3

    aput-object v2, v3, v4

    const/4 v2, 0x4

    aput-object v1, v3, v2

    const/4 v2, 0x5

    aput-object v1, v3, v2

    const/4 v2, 0x6

    aput-object v1, v3, v2

    const/4 v2, 0x7

    aput-object v1, v3, v2

    aput-object v1, v3, v0

    const/16 v0, 0x9

    aput-object v1, v3, v0

    const/16 v0, 0xa

    aput-object v1, v3, v0

    const/16 v0, 0xb

    aput-object v1, v3, v0

    const/16 v0, 0xc

    aput-object v1, v3, v0

    const/16 v0, 0xd

    aput-object v1, v3, v0

    const/16 v0, 0xe

    aput-object v1, v3, v0

    sput-object v3, Lcom/ar/music/app/data/Track;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLd3/W;)V
    .locals 5

    move-object v0, p0

    move v1, p1

    and-int/lit8 v2, v1, 0x5

    const/4 v3, 0x0

    const/4 v4, 0x5

    if-ne v4, v2, :cond_d

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v2, p2

    iput-object v2, v0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    and-int/lit8 v2, v1, 0x2

    if-nez v2, :cond_0

    iput-object v3, v0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    :goto_0
    move-object v2, p4

    goto :goto_1

    :cond_0
    move-object v2, p3

    iput-object v2, v0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    goto :goto_0

    :goto_1
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    and-int/lit8 v2, v1, 0x8

    if-nez v2, :cond_1

    .line 2
    sget-object v2, Lr2/t;->d:Lr2/t;

    .line 3
    :goto_2
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    goto :goto_3

    :cond_1
    move-object v2, p5

    goto :goto_2

    :goto_3
    and-int/lit8 v2, v1, 0x10

    if-nez v2, :cond_2

    .line 4
    const-string v2, ""

    .line 5
    :goto_4
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    goto :goto_5

    :cond_2
    move-object v2, p6

    goto :goto_4

    :goto_5
    and-int/lit8 v2, v1, 0x20

    if-nez v2, :cond_3

    .line 6
    const-string v2, "Single"

    .line 7
    :goto_6
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    goto :goto_7

    :cond_3
    move-object v2, p7

    goto :goto_6

    :goto_7
    and-int/lit8 v2, v1, 0x40

    const/4 v4, 0x0

    if-nez v2, :cond_4

    iput v4, v0, Lcom/ar/music/app/data/Track;->durationSec:I

    goto :goto_8

    :cond_4
    move v2, p8

    iput v2, v0, Lcom/ar/music/app/data/Track;->durationSec:I

    :goto_8
    and-int/lit16 v2, v1, 0x80

    if-nez v2, :cond_5

    iput-object v3, v0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    goto :goto_9

    :cond_5
    move-object v2, p9

    iput-object v2, v0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    :goto_9
    and-int/lit16 v2, v1, 0x100

    if-nez v2, :cond_6

    iput-object v3, v0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    goto :goto_a

    :cond_6
    move-object v2, p10

    iput-object v2, v0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    :goto_a
    and-int/lit16 v2, v1, 0x200

    if-nez v2, :cond_7

    iput-boolean v4, v0, Lcom/ar/music/app/data/Track;->explicit:Z

    goto :goto_b

    :cond_7
    move/from16 v2, p11

    iput-boolean v2, v0, Lcom/ar/music/app/data/Track;->explicit:Z

    :goto_b
    and-int/lit16 v2, v1, 0x400

    if-nez v2, :cond_8

    .line 8
    const-string v2, "normal"

    .line 9
    :goto_c
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    goto :goto_d

    :cond_8
    move-object/from16 v2, p12

    goto :goto_c

    :goto_d
    and-int/lit16 v2, v1, 0x800

    if-nez v2, :cond_9

    .line 10
    const-string v2, "aether"

    .line 11
    :goto_e
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    goto :goto_f

    :cond_9
    move-object/from16 v2, p13

    goto :goto_e

    :goto_f
    and-int/lit16 v2, v1, 0x1000

    if-nez v2, :cond_a

    .line 12
    const-string v2, "slate"

    .line 13
    :goto_10
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    goto :goto_11

    :cond_a
    move-object/from16 v2, p14

    goto :goto_10

    :goto_11
    and-int/lit16 v2, v1, 0x2000

    if-nez v2, :cond_b

    .line 14
    const-string v2, "orbit"

    .line 15
    :goto_12
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    goto :goto_13

    :cond_b
    move-object/from16 v2, p15

    goto :goto_12

    :goto_13
    and-int/lit16 v1, v1, 0x4000

    if-nez v1, :cond_c

    iput-boolean v4, v0, Lcom/ar/music/app/data/Track;->isDemo:Z

    goto :goto_14

    :cond_c
    move/from16 v1, p16

    iput-boolean v1, v0, Lcom/ar/music/app/data/Track;->isDemo:Z

    :goto_14
    return-void

    :cond_d
    sget-object v2, Lcom/ar/music/app/data/Track$$serializer;->INSTANCE:Lcom/ar/music/app/data/Track$$serializer;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track$$serializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v2

    invoke-static {p1, v4, v2}, Ld3/M;->e(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    throw v3
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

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

    const-string v10, "artists"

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

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object v1, v0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    move-object v1, p2

    .line 18
    iput-object v1, v0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    .line 19
    iput-object v2, v0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    .line 20
    iput-object v3, v0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    .line 21
    iput-object v4, v0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    .line 22
    iput-object v5, v0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    move/from16 v1, p7

    .line 23
    iput v1, v0, Lcom/ar/music/app/data/Track;->durationSec:I

    move-object/from16 v1, p8

    .line 24
    iput-object v1, v0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    move-object/from16 v1, p9

    .line 25
    iput-object v1, v0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    move/from16 v1, p10

    .line 26
    iput-boolean v1, v0, Lcom/ar/music/app/data/Track;->explicit:Z

    .line 27
    iput-object v6, v0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    .line 28
    iput-object v7, v0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    .line 29
    iput-object v8, v0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    .line 30
    iput-object v9, v0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    move/from16 v1, p15

    .line 31
    iput-boolean v1, v0, Lcom/ar/music/app/data/Track;->isDemo:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILE2/g;)V
    .locals 19

    move/from16 v0, p16

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v5, v2

    goto :goto_0

    :cond_0
    move-object/from16 v5, p2

    :goto_0
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_1

    .line 32
    sget-object v1, Lr2/t;->d:Lr2/t;

    move-object v7, v1

    goto :goto_1

    :cond_1
    move-object/from16 v7, p4

    :goto_1
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_2

    .line 33
    const-string v1, ""

    move-object v8, v1

    goto :goto_2

    :cond_2
    move-object/from16 v8, p5

    :goto_2
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_3

    .line 34
    const-string v1, "Single"

    move-object v9, v1

    goto :goto_3

    :cond_3
    move-object/from16 v9, p6

    :goto_3
    and-int/lit8 v1, v0, 0x40

    const/4 v3, 0x0

    if-eqz v1, :cond_4

    move v10, v3

    goto :goto_4

    :cond_4
    move/from16 v10, p7

    :goto_4
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_5

    move-object v11, v2

    goto :goto_5

    :cond_5
    move-object/from16 v11, p8

    :goto_5
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_6

    move-object v12, v2

    goto :goto_6

    :cond_6
    move-object/from16 v12, p9

    :goto_6
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_7

    move v13, v3

    goto :goto_7

    :cond_7
    move/from16 v13, p10

    :goto_7
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_8

    .line 35
    const-string v1, "normal"

    move-object v14, v1

    goto :goto_8

    :cond_8
    move-object/from16 v14, p11

    :goto_8
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_9

    .line 36
    const-string v1, "aether"

    move-object v15, v1

    goto :goto_9

    :cond_9
    move-object/from16 v15, p12

    :goto_9
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_a

    .line 37
    const-string v1, "slate"

    move-object/from16 v16, v1

    goto :goto_a

    :cond_a
    move-object/from16 v16, p13

    :goto_a
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_b

    .line 38
    const-string v1, "orbit"

    move-object/from16 v17, v1

    goto :goto_b

    :cond_b
    move-object/from16 v17, p14

    :goto_b
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_c

    move/from16 v18, v3

    goto :goto_c

    :cond_c
    move/from16 v18, p15

    :goto_c
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v6, p3

    .line 39
    invoke-direct/range {v3 .. v18}, Lcom/ar/music/app/data/Track;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/Track;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Lcom/ar/music/app/data/Track;
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget v8, v0, Lcom/ar/music/app/data/Track;->durationSec:I

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-boolean v11, v0, Lcom/ar/music/app/data/Track;->explicit:Z

    goto :goto_9

    :cond_9
    move/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-object v14, v0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-object v15, v0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    if-eqz v1, :cond_e

    iget-boolean v1, v0, Lcom/ar/music/app/data/Track;->isDemo:Z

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

    invoke-virtual/range {p0 .. p15}, Lcom/ar/music/app/data/Track;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/ar/music/app/data/Track;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/Track;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 4

    sget-object v0, Lcom/ar/music/app/data/Track;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    iget-object v1, p0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    check-cast p1, Lf3/r;

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v2, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    if-eqz v1, :cond_1

    :goto_0
    sget-object v1, Ld3/a0;->a:Ld3/a0;

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-interface {p1, p2, v3, v1, v2}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_1
    const/4 v1, 0x2

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    invoke-virtual {p1, p2, v1, v2}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    sget-object v2, Lr2/t;->d:Lr2/t;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_1
    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    const-string v1, ""

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    const/4 v1, 0x4

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_5
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    const-string v1, "Single"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :goto_3
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    const/4 v1, 0x5

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_7
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_4

    :cond_8
    iget v0, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    if-eqz v0, :cond_9

    :goto_4
    iget v0, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    const/4 v1, 0x6

    invoke-virtual {p1, v1, v0, p2}, Lf3/r;->w(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    :cond_9
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_5

    :cond_a
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    if-eqz v0, :cond_b

    :goto_5
    sget-object v0, Ld3/a0;->a:Ld3/a0;

    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    const/4 v2, 0x7

    invoke-interface {p1, p2, v2, v0, v1}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_b
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_6

    :cond_c
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    if-eqz v0, :cond_d

    :goto_6
    sget-object v0, Ld3/a0;->a:Ld3/a0;

    iget-object v1, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    const/16 v2, 0x8

    invoke-interface {p1, p2, v2, v0, v1}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_d
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_e

    goto :goto_7

    :cond_e
    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    if-eqz v0, :cond_f

    :goto_7
    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    const/16 v1, 0x9

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_f
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_10

    goto :goto_8

    :cond_10
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    const-string v1, "normal"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    :goto_8
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    const/16 v1, 0xa

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_11
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_12

    goto :goto_9

    :cond_12
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    const-string v1, "aether"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    :goto_9
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    const/16 v1, 0xb

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_13
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_a

    :cond_14
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    const-string v1, "slate"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    :goto_a
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    const/16 v1, 0xc

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_15
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_16

    goto :goto_b

    :cond_16
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    const-string v1, "orbit"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    :goto_b
    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    const/16 v1, 0xd

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_17
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_18

    goto :goto_c

    :cond_18
    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    if-eqz v0, :cond_19

    :goto_c
    iget-boolean p0, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    const/16 v0, 0xe

    invoke-virtual {p1, p2, v0, p0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_19
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    return v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    return-object v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    return-object v0
.end method

.method public final component13()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component14()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final component15()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    return v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    return v0
.end method

.method public final component8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final component9()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/ar/music/app/data/Track;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Lcom/ar/music/app/data/Track;"
        }
    .end annotation

    const-string v0, "id"

    move-object/from16 v2, p1

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    move-object/from16 v4, p3

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artists"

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

    new-instance v0, Lcom/ar/music/app/data/Track;

    move-object v1, v0

    move-object/from16 v3, p2

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    move/from16 v16, p15

    invoke-direct/range {v1 .. v16}, Lcom/ar/music/app/data/Track;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/Track;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/Track;

    iget-object v1, p0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    iget v3, p1, Lcom/ar/music/app/data/Track;->durationSec:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-boolean v1, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/Track;->explicit:Z

    if-eq v1, v3, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    return v2

    :cond_e
    iget-object v1, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-boolean v1, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    iget-boolean p1, p1, Lcom/ar/music/app/data/Track;->isDemo:Z

    if-eq v1, p1, :cond_10

    return v2

    :cond_10
    return v0
.end method

.method public final getAlbumId()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toLowerCase(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "|"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->hash36(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ytm-album-"

    invoke-static {v1, v0}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getAlbumTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistId()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toLowerCase(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->hash36(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ytm-artist-"

    invoke-static {v1, v0}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getArtistLine()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtistLineDisplay()Ljava/lang/String;
    .locals 8

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-string v3, ", "

    const/4 v4, 0x0

    const/16 v7, 0x3e

    invoke-static/range {v2 .. v7}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, "Unknown artist"

    :cond_0
    return-object v0
.end method

.method public final getArtists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    return-object v0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final getDurationSec()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    return v0
.end method

.method public final getExplicit()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getMood()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    return-object v0
.end method

.method public final getMoodLabel()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getPalette()Lcom/ar/music/app/data/Palette;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v0

    return-object v0
.end method

.method public final getPaletteKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getPlays()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    return-object v0
.end method

.method public final getPrimaryArtist()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    invoke-static {v0}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "Unknown artist"

    :cond_0
    return-object v0
.end method

.method public final getProviderId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final getVideoId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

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

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget v2, p0, Lcom/ar/music/app/data/Track;->durationSec:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    if-nez v2, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_2
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/ar/music/app/data/Track;->explicit:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v1, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final isDemo()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/Track;->isDemo:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ar/music/app/data/Track;->id:Ljava/lang/String;

    iget-object v2, v0, Lcom/ar/music/app/data/Track;->videoId:Ljava/lang/String;

    iget-object v3, v0, Lcom/ar/music/app/data/Track;->title:Ljava/lang/String;

    iget-object v4, v0, Lcom/ar/music/app/data/Track;->artists:Ljava/util/List;

    iget-object v5, v0, Lcom/ar/music/app/data/Track;->artistLine:Ljava/lang/String;

    iget-object v6, v0, Lcom/ar/music/app/data/Track;->albumTitle:Ljava/lang/String;

    iget v7, v0, Lcom/ar/music/app/data/Track;->durationSec:I

    iget-object v8, v0, Lcom/ar/music/app/data/Track;->artworkUrl:Ljava/lang/String;

    iget-object v9, v0, Lcom/ar/music/app/data/Track;->plays:Ljava/lang/String;

    iget-boolean v10, v0, Lcom/ar/music/app/data/Track;->explicit:Z

    iget-object v11, v0, Lcom/ar/music/app/data/Track;->mood:Ljava/lang/String;

    iget-object v12, v0, Lcom/ar/music/app/data/Track;->providerId:Ljava/lang/String;

    iget-object v13, v0, Lcom/ar/music/app/data/Track;->paletteKey:Ljava/lang/String;

    iget-object v14, v0, Lcom/ar/music/app/data/Track;->artStyle:Ljava/lang/String;

    iget-boolean v15, v0, Lcom/ar/music/app/data/Track;->isDemo:Z

    const-string v0, "Track(id="

    move/from16 v16, v15

    const-string v15, ", videoId="

    move-object/from16 v17, v13

    const-string v13, ", title="

    invoke-static {v0, v1, v15, v2, v13}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", artists="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", artistLine="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
