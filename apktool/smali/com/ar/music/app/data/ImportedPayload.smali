.class public final Lcom/ar/music/app/data/ImportedPayload;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/ImportedPayload$$serializer;,
        Lcom/ar/music/app/data/ImportedPayload$Companion;
    }
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/ar/music/app/data/ImportedPayload$Companion;


# instance fields
.field private final library:Lcom/ar/music/app/data/ImportedLibrary;

.field private final queue:Lcom/ar/music/app/data/ImportedQueue;

.field private final settings:Lcom/ar/music/app/data/Settings;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/data/ImportedPayload$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/ImportedPayload$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/ImportedPayload;->Companion:Lcom/ar/music/app/data/ImportedPayload$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/ImportedPayload;->$stable:I

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/ImportedPayload;-><init>(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;ILE2/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;Ld3/W;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    :goto_2
    return-void
.end method

.method public constructor <init>(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    .line 5
    iput-object p2, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    .line 6
    iput-object p3, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;ILE2/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/ar/music/app/data/ImportedPayload;-><init>(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ImportedPayload;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;ILjava/lang/Object;)Lcom/ar/music/app/data/ImportedPayload;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/ImportedPayload;->copy(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;)Lcom/ar/music/app/data/ImportedPayload;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/ImportedPayload;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 3

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    if-eqz v0, :cond_1

    :goto_0
    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    const/4 v2, 0x0

    invoke-interface {p1, p2, v2, v0, v1}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    if-eqz v0, :cond_3

    :goto_1
    sget-object v0, Lcom/ar/music/app/data/ImportedLibrary$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedLibrary$$serializer;

    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    const/4 v2, 0x1

    invoke-interface {p1, p2, v2, v0, v1}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    if-eqz v0, :cond_5

    :goto_2
    sget-object v0, Lcom/ar/music/app/data/ImportedQueue$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedQueue$$serializer;

    iget-object p0, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    const/4 v1, 0x2

    invoke-interface {p1, p2, v1, v0, p0}, Lc3/b;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_5
    return-void
.end method


# virtual methods
.method public final component1()Lcom/ar/music/app/data/Settings;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    return-object v0
.end method

.method public final component2()Lcom/ar/music/app/data/ImportedLibrary;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    return-object v0
.end method

.method public final component3()Lcom/ar/music/app/data/ImportedQueue;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    return-object v0
.end method

.method public final copy(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;)Lcom/ar/music/app/data/ImportedPayload;
    .locals 1

    new-instance v0, Lcom/ar/music/app/data/ImportedPayload;

    invoke-direct {v0, p1, p2, p3}, Lcom/ar/music/app/data/ImportedPayload;-><init>(Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ImportedPayload;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ImportedPayload;

    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    iget-object v3, p1, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    iget-object v3, p1, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    iget-object p1, p1, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getLibrary()Lcom/ar/music/app/data/ImportedLibrary;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    return-object v0
.end method

.method public final getQueue()Lcom/ar/music/app/data/ImportedQueue;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    return-object v0
.end method

.method public final getSettings()Lcom/ar/music/app/data/Settings;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    if-nez v2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedQueue;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/ar/music/app/data/ImportedPayload;->settings:Lcom/ar/music/app/data/Settings;

    iget-object v1, p0, Lcom/ar/music/app/data/ImportedPayload;->library:Lcom/ar/music/app/data/ImportedLibrary;

    iget-object v2, p0, Lcom/ar/music/app/data/ImportedPayload;->queue:Lcom/ar/music/app/data/ImportedQueue;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "ImportedPayload(settings="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", library="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", queue="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
