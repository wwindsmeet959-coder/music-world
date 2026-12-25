.class public final Lcom/ar/music/app/data/LibraryExport;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/LibraryExport$$serializer;,
        Lcom/ar/music/app/data/LibraryExport$Companion;
    }
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/ar/music/app/data/LibraryExport$Companion;


# instance fields
.field private final app:Ljava/lang/String;

.field private final exportedAt:Ljava/lang/String;

.field private final library:Lcom/ar/music/app/data/ExportLibraryLists;

.field private final profile:Lcom/ar/music/app/data/ExportProfile;

.field private final queue:Lcom/ar/music/app/data/ExportQueue;

.field private final settings:Lcom/ar/music/app/data/Settings;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/data/LibraryExport$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/LibraryExport$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/LibraryExport;->Companion:Lcom/ar/music/app/data/LibraryExport$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/LibraryExport;->$stable:I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;Ld3/W;)V
    .locals 2

    and-int/lit8 p8, p1, 0x39

    const/4 v0, 0x0

    const/16 v1, 0x39

    if-ne v1, p8, :cond_2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_0

    .line 2
    const-string p2, "AR MUSIC"

    .line 3
    iput-object p2, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p3, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    :goto_0
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_1

    .line 4
    new-instance p1, Lcom/ar/music/app/data/ExportProfile;

    const/4 p2, 0x3

    invoke-direct {p1, v0, v0, p2, v0}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;ILE2/g;)V

    .line 5
    iput-object p1, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    goto :goto_1

    :cond_1
    iput-object p4, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    :goto_1
    iput-object p5, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    iput-object p6, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    iput-object p7, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    return-void

    :cond_2
    sget-object p2, Lcom/ar/music/app/data/LibraryExport$$serializer;->INSTANCE:Lcom/ar/music/app/data/LibraryExport$$serializer;

    invoke-virtual {p2}, Lcom/ar/music/app/data/LibraryExport$$serializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p2

    invoke-static {p1, v1, p2}, Ld3/M;->e(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    throw v0
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;)V
    .locals 1

    const-string v0, "exportedAt"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "app"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "profile"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "settings"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "library"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queue"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    .line 8
    iput-object p2, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    .line 9
    iput-object p3, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    .line 10
    iput-object p4, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    .line 11
    iput-object p5, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    .line 12
    iput-object p6, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;ILE2/g;)V
    .locals 7

    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_0

    .line 13
    const-string p2, "AR MUSIC"

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p7, 0x4

    if-eqz p2, :cond_1

    .line 14
    new-instance p3, Lcom/ar/music/app/data/ExportProfile;

    const/4 p2, 0x3

    const/4 p7, 0x0

    invoke-direct {p3, p7, p7, p2, p7}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;ILE2/g;)V

    :cond_1
    move-object v3, p3

    move-object v0, p0

    move-object v1, p1

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/LibraryExport;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/LibraryExport;Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;ILjava/lang/Object;)Lcom/ar/music/app/data/LibraryExport;
    .locals 4

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    :cond_0
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    :cond_1
    move-object p8, p2

    and-int/lit8 p2, p7, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p7, 0x8

    if-eqz p2, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    :cond_3
    move-object v1, p4

    and-int/lit8 p2, p7, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    :cond_4
    move-object v2, p5

    and-int/lit8 p2, p7, 0x20

    if-eqz p2, :cond_5

    iget-object p6, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    :cond_5
    move-object v3, p6

    move-object p2, p0

    move-object p3, p1

    move-object p4, p8

    move-object p5, v0

    move-object p6, v1

    move-object p7, v2

    move-object p8, v3

    invoke-virtual/range {p2 .. p8}, Lcom/ar/music/app/data/LibraryExport;->copy(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;)Lcom/ar/music/app/data/LibraryExport;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/LibraryExport;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    check-cast p1, Lf3/r;

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    const-string v1, "AR MUSIC"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    const/4 v1, 0x1

    invoke-virtual {p1, p2, v1, v0}, Lf3/r;->y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    const/4 v1, 0x3

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    new-instance v2, Lcom/ar/music/app/data/ExportProfile;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v3, v1, v3}, Lcom/ar/music/app/data/ExportProfile;-><init>(Ljava/lang/String;Ljava/lang/String;ILE2/g;)V

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :goto_1
    sget-object v0, Lcom/ar/music/app/data/ExportProfile$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportProfile$$serializer;

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    const/4 v3, 0x2

    invoke-virtual {p1, p2, v3, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    invoke-virtual {p1, p2, v1, v0, v2}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    const/4 v2, 0x4

    invoke-virtual {p1, p2, v2, v0, v1}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/ExportQueue$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportQueue$$serializer;

    iget-object p0, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    const/4 v1, 0x5

    invoke-virtual {p1, p2, v1, v0, p0}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Lcom/ar/music/app/data/ExportProfile;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    return-object v0
.end method

.method public final component4()Lcom/ar/music/app/data/Settings;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    return-object v0
.end method

.method public final component5()Lcom/ar/music/app/data/ExportLibraryLists;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    return-object v0
.end method

.method public final component6()Lcom/ar/music/app/data/ExportQueue;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;)Lcom/ar/music/app/data/LibraryExport;
    .locals 8

    const-string v0, "exportedAt"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "app"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "profile"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "settings"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "library"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queue"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/LibraryExport;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/ar/music/app/data/LibraryExport;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/LibraryExport;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/LibraryExport;

    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    iget-object v3, p1, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    iget-object v3, p1, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    iget-object v3, p1, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    iget-object p1, p1, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    return v2

    :cond_7
    return v0
.end method

.method public final getApp()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    return-object v0
.end method

.method public final getExportedAt()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    return-object v0
.end method

.method public final getLibrary()Lcom/ar/music/app/data/ExportLibraryLists;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    return-object v0
.end method

.method public final getProfile()Lcom/ar/music/app/data/ExportProfile;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    return-object v0
.end method

.method public final getQueue()Lcom/ar/music/app/data/ExportQueue;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    return-object v0
.end method

.method public final getSettings()Lcom/ar/music/app/data/Settings;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ExportProfile;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ExportLibraryLists;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    invoke-virtual {v0}, Lcom/ar/music/app/data/ExportQueue;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    iget-object v0, p0, Lcom/ar/music/app/data/LibraryExport;->exportedAt:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/LibraryExport;->app:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/LibraryExport;->profile:Lcom/ar/music/app/data/ExportProfile;

    iget-object v3, p0, Lcom/ar/music/app/data/LibraryExport;->settings:Lcom/ar/music/app/data/Settings;

    iget-object v4, p0, Lcom/ar/music/app/data/LibraryExport;->library:Lcom/ar/music/app/data/ExportLibraryLists;

    iget-object v5, p0, Lcom/ar/music/app/data/LibraryExport;->queue:Lcom/ar/music/app/data/ExportQueue;

    const-string v6, "LibraryExport(exportedAt="

    const-string v7, ", app="

    const-string v8, ", profile="

    invoke-static {v6, v0, v7, v1, v8}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", settings="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", library="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", queue="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
