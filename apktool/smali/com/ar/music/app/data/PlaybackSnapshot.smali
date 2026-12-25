.class public final Lcom/ar/music/app/data/PlaybackSnapshot;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/PlaybackSnapshot$$serializer;,
        Lcom/ar/music/app/data/PlaybackSnapshot$Companion;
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

.field public static final Companion:Lcom/ar/music/app/data/PlaybackSnapshot$Companion;


# instance fields
.field private final currentTrackId:Ljava/lang/String;

.field private final queue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final queueIndex:I

.field private final radioActive:Z

.field private final radioMood:Ljava/lang/String;

.field private final repeat:Ljava/lang/String;

.field private final shuffle:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/PlaybackSnapshot$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/PlaybackSnapshot$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/PlaybackSnapshot;->Companion:Lcom/ar/music/app/data/PlaybackSnapshot$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/PlaybackSnapshot;->$stable:I

    new-instance v0, Ld3/c;

    sget-object v2, Ld3/a0;->a:Ld3/a0;

    invoke-direct {v0, v2}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/4 v2, 0x7

    new-array v2, v2, [Lkotlinx/serialization/KSerializer;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    const/4 v0, 0x3

    aput-object v1, v2, v0

    const/4 v0, 0x4

    aput-object v1, v2, v0

    const/4 v0, 0x5

    aput-object v1, v2, v0

    const/4 v0, 0x6

    aput-object v1, v2, v0

    sput-object v2, Lcom/ar/music/app/data/PlaybackSnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    const/16 v8, 0x7f

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ILE2/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ld3/W;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p9, p1, 0x1

    if-nez p9, :cond_0

    .line 3
    sget-object p2, Lr2/t;->d:Lr2/t;

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    and-int/lit8 p2, p1, 0x2

    const/4 p9, 0x0

    if-nez p2, :cond_1

    iput p9, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    goto :goto_0

    :cond_1
    iput p3, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    .line 5
    const-string p2, ""

    .line 6
    iput-object p2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    goto :goto_1

    :cond_2
    iput-object p4, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-boolean p9, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    goto :goto_2

    :cond_3
    iput-boolean p5, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    :goto_2
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    .line 7
    const-string p2, "off"

    .line 8
    iput-object p2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    goto :goto_3

    :cond_4
    iput-object p6, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-boolean p9, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    goto :goto_4

    :cond_5
    iput-boolean p7, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    :goto_4
    and-int/lit8 p1, p1, 0x40

    if-nez p1, :cond_6

    .line 9
    const-string p1, "normal"

    .line 10
    iput-object p1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    goto :goto_5

    :cond_6
    iput-object p8, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    :goto_5
    return-void
.end method

.method public constructor <init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "queue"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "currentTrackId"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "radioMood"

    invoke-static {v0, p7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    .line 13
    iput p2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    .line 14
    iput-object p3, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    .line 15
    iput-boolean p4, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    .line 16
    iput-object p5, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    .line 17
    iput-boolean p6, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    .line 18
    iput-object p7, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ILE2/g;)V
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    .line 19
    sget-object p1, Lr2/t;->d:Lr2/t;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    const/4 v0, 0x0

    if-eqz p9, :cond_1

    move p9, v0

    goto :goto_0

    :cond_1
    move p9, p2

    :goto_0
    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_2

    .line 20
    const-string p3, ""

    :cond_2
    move-object v1, p3

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    move v2, v0

    goto :goto_1

    :cond_3
    move v2, p4

    :goto_1
    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    .line 21
    const-string p5, "off"

    :cond_4
    move-object v3, p5

    and-int/lit8 p2, p8, 0x20

    if-eqz p2, :cond_5

    goto :goto_2

    :cond_5
    move v0, p6

    :goto_2
    and-int/lit8 p2, p8, 0x40

    if-eqz p2, :cond_6

    .line 22
    const-string p7, "normal"

    :cond_6
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move p4, p9

    move-object p5, v1

    move p6, v2

    move-object p7, v3

    move p8, v0

    move-object p9, v4

    .line 23
    invoke-direct/range {p2 .. p9}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/PlaybackSnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/PlaybackSnapshot;Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/PlaybackSnapshot;
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    iget p2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    :cond_1
    move p9, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    iget-boolean p4, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    :cond_3
    move v1, p4

    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    :cond_4
    move-object v2, p5

    and-int/lit8 p2, p8, 0x20

    if-eqz p2, :cond_5

    iget-boolean p6, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    :cond_5
    move v3, p6

    and-int/lit8 p2, p8, 0x40

    if-eqz p2, :cond_6

    iget-object p7, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    :cond_6
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move p4, p9

    move-object p5, v0

    move p6, v1

    move-object p7, v2

    move p8, v3

    move-object p9, v4

    invoke-virtual/range {p2 .. p9}, Lcom/ar/music/app/data/PlaybackSnapshot;->copy(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/PlaybackSnapshot;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/PlaybackSnapshot;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 4

    sget-object v0, Lcom/ar/music/app/data/PlaybackSnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    sget-object v2, Lr2/t;->d:Lr2/t;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :goto_0
    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    move-object v3, p1

    check-cast v3, Lf3/r;

    invoke-virtual {v3, p2, v1, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    if-eqz v0, :cond_3

    :goto_1
    iget v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x1

    invoke-virtual {v1, v2, v0, p2}, Lf3/r;->w(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    const-string v1, ""

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x2

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_5
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    if-eqz v0, :cond_7

    :goto_3
    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x3

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_7
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_4

    :cond_8
    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    const-string v1, "off"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :goto_4
    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x4

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_9
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_5

    :cond_a
    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    if-eqz v0, :cond_b

    :goto_5
    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    move-object v1, p1

    check-cast v1, Lf3/r;

    const/4 v2, 0x5

    invoke-virtual {v1, p2, v2, v0}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    :cond_b
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_6

    :cond_c
    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    const-string v1, "normal"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    :goto_6
    iget-object p0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    check-cast p1, Lf3/r;

    const/4 v0, 0x6

    invoke-virtual {p1, p2, v0, p0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_d
    return-void
.end method


# virtual methods
.method public final component1()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    return-object v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    return v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    return v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    return v0
.end method

.method public final component7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/PlaybackSnapshot;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            ")",
            "Lcom/ar/music/app/data/PlaybackSnapshot;"
        }
    .end annotation

    const-string v0, "queue"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "currentTrackId"

    move-object v4, p3

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    move-object v6, p5

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "radioMood"

    move-object/from16 v8, p7

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/PlaybackSnapshot;

    move-object v1, v0

    move v3, p2

    move v5, p4

    move v7, p6

    invoke-direct/range {v1 .. v8}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/PlaybackSnapshot;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/PlaybackSnapshot;

    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    iget v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-boolean v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    if-eq v1, v3, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final getCurrentTrackId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    return-object v0
.end method

.method public final getQueue()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    return-object v0
.end method

.method public final getQueueIndex()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    return v0
.end method

.method public final getRadioActive()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    return v0
.end method

.method public final getRadioMood()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    return-object v0
.end method

.method public final getRepeat()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    return-object v0
.end method

.method public final getShuffle()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    iget-object v0, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queue:Ljava/util/List;

    iget v1, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->queueIndex:I

    iget-object v2, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->currentTrackId:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->shuffle:Z

    iget-object v4, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->repeat:Ljava/lang/String;

    iget-boolean v5, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioActive:Z

    iget-object v6, p0, Lcom/ar/music/app/data/PlaybackSnapshot;->radioMood:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "PlaybackSnapshot(queue="

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", queueIndex="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", currentTrackId="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", shuffle="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", repeat="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", radioActive="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", radioMood="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-static {v7, v6, v0}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
