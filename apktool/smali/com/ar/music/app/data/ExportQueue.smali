.class public final Lcom/ar/music/app/data/ExportQueue;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/ExportQueue$$serializer;,
        Lcom/ar/music/app/data/ExportQueue$Companion;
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

.field public static final Companion:Lcom/ar/music/app/data/ExportQueue$Companion;


# instance fields
.field private final index:I

.field private final repeat:Ljava/lang/String;

.field private final shuffle:Z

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

    new-instance v0, Lcom/ar/music/app/data/ExportQueue$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/ExportQueue$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/ExportQueue;->Companion:Lcom/ar/music/app/data/ExportQueue$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/ExportQueue;->$stable:I

    new-instance v0, Ld3/c;

    sget-object v2, Ld3/a0;->a:Ld3/a0;

    invoke-direct {v0, v2}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/4 v2, 0x4

    new-array v2, v2, [Lkotlinx/serialization/KSerializer;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    const/4 v0, 0x3

    aput-object v1, v2, v0

    sput-object v2, Lcom/ar/music/app/data/ExportQueue;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;IZLjava/lang/String;Ld3/W;)V
    .locals 1

    and-int/lit8 p6, p1, 0xf

    const/16 v0, 0xf

    if-ne v0, p6, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    iput p3, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    iput-boolean p4, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    iput-object p5, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    return-void

    :cond_0
    sget-object p2, Lcom/ar/music/app/data/ExportQueue$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportQueue$$serializer;

    invoke-virtual {p2}, Lcom/ar/music/app/data/ExportQueue$$serializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p2

    invoke-static {p1, v0, p2}, Ld3/M;->e(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public constructor <init>(Ljava/util/List;IZLjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;IZ",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "trackIds"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    .line 4
    iput p2, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    .line 5
    iput-boolean p3, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    .line 6
    iput-object p4, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ExportQueue;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ExportQueue;Ljava/util/List;IZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/ExportQueue;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget p2, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-boolean p3, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/ExportQueue;->copy(Ljava/util/List;IZLjava/lang/String;)Lcom/ar/music/app/data/ExportQueue;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/ExportQueue;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 3

    sget-object v0, Lcom/ar/music/app/data/ExportQueue;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    check-cast p1, Lf3/r;

    invoke-virtual {p1, p2, v1, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v0, 0x1

    iget v1, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    invoke-virtual {p1, v0, v1, p2}, Lf3/r;->w(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    const/4 v0, 0x2

    iget-boolean v1, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    invoke-virtual {p1, p2, v0, v1}, Lf3/r;->s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V

    const/4 v0, 0x3

    iget-object p0, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    invoke-virtual {p1, p2, v0, p0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    return v0
.end method

.method public final component3()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    return v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/util/List;IZLjava/lang/String;)Lcom/ar/music/app/data/ExportQueue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;IZ",
            "Ljava/lang/String;",
            ")",
            "Lcom/ar/music/app/data/ExportQueue;"
        }
    .end annotation

    const-string v0, "trackIds"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "repeat"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/ExportQueue;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ar/music/app/data/ExportQueue;-><init>(Ljava/util/List;IZLjava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ExportQueue;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ExportQueue;

    iget-object v1, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    iget v3, p1, Lcom/ar/music/app/data/ExportQueue;->index:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    iget-boolean v3, p1, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getIndex()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    return v0
.end method

.method public final getRepeat()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    return-object v0
.end method

.method public final getShuffle()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    return v0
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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-boolean v2, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    invoke-static {v0, v1, v2}, Lm0/a;->b(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ar/music/app/data/ExportQueue;->trackIds:Ljava/util/List;

    iget v1, p0, Lcom/ar/music/app/data/ExportQueue;->index:I

    iget-boolean v2, p0, Lcom/ar/music/app/data/ExportQueue;->shuffle:Z

    iget-object v3, p0, Lcom/ar/music/app/data/ExportQueue;->repeat:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "ExportQueue(trackIds="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", index="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", shuffle="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", repeat="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
