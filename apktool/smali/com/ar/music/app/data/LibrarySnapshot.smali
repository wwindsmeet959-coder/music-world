.class public final Lcom/ar/music/app/data/LibrarySnapshot;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/LibrarySnapshot$$serializer;,
        Lcom/ar/music/app/data/LibrarySnapshot$Companion;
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

.field public static final Companion:Lcom/ar/music/app/data/LibrarySnapshot$Companion;


# instance fields
.field private final followedArtistIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final likedTrackIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final recentSearches:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final recentlyPlayedIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final savedAlbumIds:Ljava/util/List;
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
    .locals 7

    new-instance v0, Lcom/ar/music/app/data/LibrarySnapshot$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/LibrarySnapshot$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/LibrarySnapshot;->Companion:Lcom/ar/music/app/data/LibrarySnapshot$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/LibrarySnapshot;->$stable:I

    new-instance v0, Ld3/c;

    sget-object v1, Ld3/a0;->a:Ld3/a0;

    invoke-direct {v0, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v2, Ld3/c;

    invoke-direct {v2, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v3, Ld3/c;

    invoke-direct {v3, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v4, Ld3/c;

    invoke-direct {v4, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v5, Ld3/c;

    invoke-direct {v5, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/4 v1, 0x5

    new-array v1, v1, [Lkotlinx/serialization/KSerializer;

    const/4 v6, 0x0

    aput-object v0, v1, v6

    const/4 v0, 0x1

    aput-object v2, v1, v0

    const/4 v0, 0x2

    aput-object v3, v1, v0

    const/4 v0, 0x3

    aput-object v4, v1, v0

    const/4 v0, 0x4

    aput-object v5, v1, v0

    sput-object v1, Lcom/ar/music/app/data/LibrarySnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILE2/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ld3/W;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p7, p1, 0x1

    sget-object v0, Lr2/t;->d:Lr2/t;

    if-nez p7, :cond_0

    iput-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    :goto_3
    and-int/lit8 p1, p1, 0x10

    if-nez p1, :cond_4

    iput-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    :goto_4
    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "likedTrackIds"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "savedAlbumIds"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "followedArtistIds"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentlyPlayedIds"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentSearches"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    .line 5
    iput-object p2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    .line 6
    iput-object p3, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    .line 7
    iput-object p4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    .line 8
    iput-object p5, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILE2/g;)V
    .locals 4

    and-int/lit8 p7, p6, 0x1

    .line 9
    sget-object v0, Lr2/t;->d:Lr2/t;

    if-eqz p7, :cond_0

    move-object p7, v0

    goto :goto_0

    :cond_0
    move-object p7, p1

    :goto_0
    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    move-object v1, v0

    goto :goto_1

    :cond_1
    move-object v1, p2

    :goto_1
    and-int/lit8 p1, p6, 0x4

    if-eqz p1, :cond_2

    move-object v2, v0

    goto :goto_2

    :cond_2
    move-object v2, p3

    :goto_2
    and-int/lit8 p1, p6, 0x8

    if-eqz p1, :cond_3

    move-object v3, v0

    goto :goto_3

    :cond_3
    move-object v3, p4

    :goto_3
    and-int/lit8 p1, p6, 0x10

    if-eqz p1, :cond_4

    move-object p6, v0

    goto :goto_4

    :cond_4
    move-object p6, p5

    :goto_4
    move-object p1, p0

    move-object p2, p7

    move-object p3, v1

    move-object p4, v2

    move-object p5, v3

    invoke-direct/range {p1 .. p6}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/LibrarySnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/LibrarySnapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/LibrarySnapshot;
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    :cond_1
    move-object p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    :cond_3
    move-object v1, p4

    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    :cond_4
    move-object v2, p5

    move-object p2, p0

    move-object p3, p1

    move-object p4, p7

    move-object p5, v0

    move-object p6, v1

    move-object p7, v2

    invoke-virtual/range {p2 .. p7}, Lcom/ar/music/app/data/LibrarySnapshot;->copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/LibrarySnapshot;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 6

    sget-object v0, Lcom/ar/music/app/data/LibrarySnapshot;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    sget-object v2, Lr2/t;->d:Lr2/t;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :goto_0
    const/4 v1, 0x0

    aget-object v3, v0, v1

    iget-object v4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    move-object v5, p1

    check-cast v5, Lf3/r;

    invoke-virtual {v5, p2, v1, v3, v4}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_1
    const/4 v1, 0x1

    aget-object v3, v0, v1

    iget-object v4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    move-object v5, p1

    check-cast v5, Lf3/r;

    invoke-virtual {v5, p2, v1, v3, v4}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    :goto_2
    const/4 v1, 0x2

    aget-object v3, v0, v1

    iget-object v4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    move-object v5, p1

    check-cast v5, Lf3/r;

    invoke-virtual {v5, p2, v1, v3, v4}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_5
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_3

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    :goto_3
    const/4 v1, 0x3

    aget-object v3, v0, v1

    iget-object v4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    move-object v5, p1

    check-cast v5, Lf3/r;

    invoke-virtual {v5, p2, v1, v3, v4}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_7
    invoke-interface {p1, p2}, Lc3/b;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_4

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    :goto_4
    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object p0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    check-cast p1, Lf3/r;

    invoke-virtual {p1, p2, v1, v0, p0}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_9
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

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    return-object v0
.end method

.method public final component2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    return-object v0
.end method

.method public final component3()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    return-object v0
.end method

.method public final component5()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/LibrarySnapshot;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/ar/music/app/data/LibrarySnapshot;"
        }
    .end annotation

    const-string v0, "likedTrackIds"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "savedAlbumIds"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "followedArtistIds"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentlyPlayedIds"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentSearches"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/LibrarySnapshot;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/LibrarySnapshot;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/LibrarySnapshot;

    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    iget-object p1, p1, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getFollowedArtistIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    return-object v0
.end method

.method public final getLikedTrackIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    return-object v0
.end method

.method public final getRecentSearches()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    return-object v0
.end method

.method public final getRecentlyPlayedIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    return-object v0
.end method

.method public final getSavedAlbumIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/ar/music/app/data/LibrarySnapshot;->likedTrackIds:Ljava/util/List;

    iget-object v1, p0, Lcom/ar/music/app/data/LibrarySnapshot;->savedAlbumIds:Ljava/util/List;

    iget-object v2, p0, Lcom/ar/music/app/data/LibrarySnapshot;->followedArtistIds:Ljava/util/List;

    iget-object v3, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentlyPlayedIds:Ljava/util/List;

    iget-object v4, p0, Lcom/ar/music/app/data/LibrarySnapshot;->recentSearches:Ljava/util/List;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "LibrarySnapshot(likedTrackIds="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", savedAlbumIds="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", followedArtistIds="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", recentlyPlayedIds="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", recentSearches="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
