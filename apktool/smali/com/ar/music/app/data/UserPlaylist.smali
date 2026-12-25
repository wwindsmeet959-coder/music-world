.class public final Lcom/ar/music/app/data/UserPlaylist;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/UserPlaylist$$serializer;,
        Lcom/ar/music/app/data/UserPlaylist$Companion;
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

.field public static final Companion:Lcom/ar/music/app/data/UserPlaylist$Companion;


# instance fields
.field private final artStyle:Ljava/lang/String;

.field private final createdAt:J

.field private final description:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final name:Ljava/lang/String;

.field private final paletteKey:Ljava/lang/String;

.field private final trackIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/UserPlaylist$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/UserPlaylist$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/UserPlaylist;->Companion:Lcom/ar/music/app/data/UserPlaylist$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/UserPlaylist;->$stable:I

    new-instance v0, Ld3/c;

    sget-object v2, Ld3/a0;->a:Ld3/a0;

    invoke-direct {v0, v2}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/4 v2, 0x7

    new-array v2, v2, [Lkotlinx/serialization/KSerializer;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    const/4 v3, 0x1

    aput-object v1, v2, v3

    const/4 v3, 0x2

    aput-object v1, v2, v3

    const/4 v3, 0x3

    aput-object v0, v2, v3

    const/4 v0, 0x4

    aput-object v1, v2, v0

    const/4 v0, 0x5

    aput-object v1, v2, v0

    const/4 v0, 0x6

    aput-object v1, v2, v0

    sput-object v2, Lcom/ar/music/app/data/UserPlaylist;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JLd3/W;)V
    .locals 1

    and-int/lit8 p10, p1, 0x3

    const/4 v0, 0x3

    if-ne v0, p10, :cond_5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_0

    .line 2
    const-string p2, "Personal playlist"

    .line 3
    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p4, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_1

    .line 4
    sget-object p2, Lr2/t;->d:Lr2/t;

    .line 5
    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    goto :goto_1

    :cond_1
    iput-object p5, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    :goto_1
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_2

    .line 6
    const-string p2, "coral"

    .line 7
    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p6, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_3

    .line 8
    const-string p2, "ripple"

    .line 9
    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p7, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    :goto_3
    and-int/lit8 p1, p1, 0x40

    if-nez p1, :cond_4

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    goto :goto_4

    :cond_4
    iput-wide p8, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    :goto_4
    return-void

    :cond_5
    sget-object p2, Lcom/ar/music/app/data/UserPlaylist$$serializer;->INSTANCE:Lcom/ar/music/app/data/UserPlaylist$$serializer;

    invoke-virtual {p2}, Lcom/ar/music/app/data/UserPlaylist$$serializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p2

    invoke-static {p1, v0, p2}, Ld3/M;->e(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1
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
            "J)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "name"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "description"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "trackIds"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    .line 12
    iput-object p2, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    .line 13
    iput-object p3, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    .line 15
    iput-object p5, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    .line 16
    iput-object p6, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    .line 17
    iput-wide p7, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JILE2/g;)V
    .locals 10

    and-int/lit8 v0, p9, 0x4

    if-eqz v0, :cond_0

    .line 18
    const-string v0, "Personal playlist"

    move-object v4, v0

    goto :goto_0

    :cond_0
    move-object v4, p3

    :goto_0
    and-int/lit8 v0, p9, 0x8

    if-eqz v0, :cond_1

    .line 19
    sget-object v0, Lr2/t;->d:Lr2/t;

    move-object v5, v0

    goto :goto_1

    :cond_1
    move-object v5, p4

    :goto_1
    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_2

    .line 20
    const-string v0, "coral"

    move-object v6, v0

    goto :goto_2

    :cond_2
    move-object v6, p5

    :goto_2
    and-int/lit8 v0, p9, 0x20

    if-eqz v0, :cond_3

    .line 21
    const-string v0, "ripple"

    move-object v7, v0

    goto :goto_3

    :cond_3
    move-object/from16 v7, p6

    :goto_3
    and-int/lit8 v0, p9, 0x40

    if-eqz v0, :cond_4

    const-wide/16 v0, 0x0

    move-wide v8, v0

    goto :goto_4

    :cond_4
    move-wide/from16 v8, p7

    :goto_4
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    .line 22
    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/UserPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/UserPlaylist;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/UserPlaylist;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/ar/music/app/data/UserPlaylist;
    .locals 9

    move-object v0, p0

    and-int/lit8 v1, p9, 0x1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, p1

    :goto_0
    and-int/lit8 v2, p9, 0x2

    if-eqz v2, :cond_1

    iget-object v2, v0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v2, p2

    :goto_1
    and-int/lit8 v3, p9, 0x4

    if-eqz v3, :cond_2

    iget-object v3, v0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v3, p3

    :goto_2
    and-int/lit8 v4, p9, 0x8

    if-eqz v4, :cond_3

    iget-object v4, v0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    goto :goto_3

    :cond_3
    move-object v4, p4

    :goto_3
    and-int/lit8 v5, p9, 0x10

    if-eqz v5, :cond_4

    iget-object v5, v0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object v5, p5

    :goto_4
    and-int/lit8 v6, p9, 0x20

    if-eqz v6, :cond_5

    iget-object v6, v0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object v6, p6

    :goto_5
    and-int/lit8 v7, p9, 0x40

    if-eqz v7, :cond_6

    iget-wide v7, v0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    goto :goto_6

    :cond_6
    move-wide/from16 v7, p7

    :goto_6
    move-object p1, v1

    move-object p2, v2

    move-object p3, v3

    move-object p4, v4

    move-object p5, v5

    move-object p6, v6

    move-wide/from16 p7, v7

    invoke-virtual/range {p0 .. p8}, Lcom/ar/music/app/data/UserPlaylist;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)Lcom/ar/music/app/data/UserPlaylist;

    move-result-object v0

    return-object v0
.end method

.method public static final write$Self$app_release(Lcom/ar/music/app/data/UserPlaylist;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 4

    sget-object v0, Lcom/ar/music/app/data/UserPlaylist;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    check-cast p1, Lf3/r;

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v2, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    invoke-virtual {p1, p2, v1, v2}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    const-string v2, "Personal playlist"

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :goto_0
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-virtual {p1, p2, v2, v1}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    sget-object v2, Lr2/t;->d:Lr2/t;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_1
    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    const-string v1, "coral"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    const/4 v1, 0x4

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_5
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    const-string v1, "ripple"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :goto_3
    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    const/4 v1, 0x5

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_7
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_4

    :cond_8
    iget-wide v0, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_9

    :goto_4
    iget-wide v0, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    const/4 p0, 0x6

    invoke-virtual {p1, p2, p0}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p1, v0, v1}, Lf3/r;->m(J)V

    :cond_9
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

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

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)Lcom/ar/music/app/data/UserPlaylist;
    .locals 10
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
            "J)",
            "Lcom/ar/music/app/data/UserPlaylist;"
        }
    .end annotation

    const-string v0, "id"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "name"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "description"

    move-object v4, p3

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "trackIds"

    move-object v5, p4

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    move-object v6, p5

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    move-object/from16 v7, p6

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/UserPlaylist;

    move-object v1, v0

    move-wide/from16 v8, p7

    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/UserPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/UserPlaylist;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/UserPlaylist;

    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-wide v3, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    iget-wide v5, p1, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final getArtStyle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    return-object v0
.end method

.method public final getCreatedAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    return-wide v0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaletteKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getTrackIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-wide v1, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    iget-object v0, p0, Lcom/ar/music/app/data/UserPlaylist;->id:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/UserPlaylist;->name:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/UserPlaylist;->description:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/UserPlaylist;->trackIds:Ljava/util/List;

    iget-object v4, p0, Lcom/ar/music/app/data/UserPlaylist;->paletteKey:Ljava/lang/String;

    iget-object v5, p0, Lcom/ar/music/app/data/UserPlaylist;->artStyle:Ljava/lang/String;

    iget-wide v6, p0, Lcom/ar/music/app/data/UserPlaylist;->createdAt:J

    const-string v8, "UserPlaylist(id="

    const-string v9, ", name="

    const-string v10, ", description="

    invoke-static {v8, v0, v9, v1, v10}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", trackIds="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", paletteKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", artStyle="

    const-string v2, ", createdAt="

    invoke-static {v0, v4, v1, v5, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ")"

    invoke-static {v6, v7, v1, v0}, LB/j;->h(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
