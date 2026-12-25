.class public final Lcom/ar/music/app/data/ExportLibraryLists;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/ExportLibraryLists$$serializer;,
        Lcom/ar/music/app/data/ExportLibraryLists$Companion;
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

.field public static final Companion:Lcom/ar/music/app/data/ExportLibraryLists$Companion;


# instance fields
.field private final downloadedTrackIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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

.field private final userPlaylists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/UserPlaylist;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lcom/ar/music/app/data/ExportLibraryLists$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/ExportLibraryLists$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/ExportLibraryLists;->Companion:Lcom/ar/music/app/data/ExportLibraryLists$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/ExportLibraryLists;->$stable:I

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

    sget-object v6, Lcom/ar/music/app/data/UserPlaylist$$serializer;->INSTANCE:Lcom/ar/music/app/data/UserPlaylist$$serializer;

    invoke-direct {v5, v6}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v6, Ld3/c;

    invoke-direct {v6, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    new-instance v7, Ld3/c;

    invoke-direct {v7, v1}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    const/4 v1, 0x7

    new-array v1, v1, [Lkotlinx/serialization/KSerializer;

    const/4 v8, 0x0

    aput-object v0, v1, v8

    const/4 v0, 0x1

    aput-object v2, v1, v0

    const/4 v0, 0x2

    aput-object v3, v1, v0

    const/4 v0, 0x3

    aput-object v4, v1, v0

    const/4 v0, 0x4

    aput-object v5, v1, v0

    const/4 v0, 0x5

    aput-object v6, v1, v0

    const/4 v0, 0x6

    aput-object v7, v1, v0

    sput-object v1, Lcom/ar/music/app/data/ExportLibraryLists;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ld3/W;)V
    .locals 1

    and-int/lit8 p9, p1, 0x7f

    const/16 v0, 0x7f

    if-ne v0, p9, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    iput-object p3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    iput-object p4, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    iput-object p5, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    iput-object p6, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    iput-object p7, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    iput-object p8, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    return-void

    :cond_0
    sget-object p2, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

    invoke-virtual {p2}, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p2

    invoke-static {p1, v0, p2}, Ld3/M;->e(IILkotlinx/serialization/descriptors/SerialDescriptor;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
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
            "Lcom/ar/music/app/data/UserPlaylist;",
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

    const-string v0, "downloadedTrackIds"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userPlaylists"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentlyPlayedIds"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentSearches"

    invoke-static {v0, p7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    .line 4
    iput-object p2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    .line 5
    iput-object p3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    .line 6
    iput-object p4, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    .line 7
    iput-object p5, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    .line 8
    iput-object p6, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    .line 9
    iput-object p7, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ExportLibraryLists;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/ExportLibraryLists;
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    :cond_1
    move-object p9, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    :cond_3
    move-object v1, p4

    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    :cond_4
    move-object v2, p5

    and-int/lit8 p2, p8, 0x20

    if-eqz p2, :cond_5

    iget-object p6, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    :cond_5
    move-object v3, p6

    and-int/lit8 p2, p8, 0x40

    if-eqz p2, :cond_6

    iget-object p7, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    :cond_6
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move-object p4, p9

    move-object p5, v0

    move-object p6, v1

    move-object p7, v2

    move-object p8, v3

    move-object p9, v4

    invoke-virtual/range {p2 .. p9}, Lcom/ar/music/app/data/ExportLibraryLists;->copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/ExportLibraryLists;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic write$Self$app_release(Lcom/ar/music/app/data/ExportLibraryLists;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 4

    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists;->$childSerializers:[Lkotlinx/serialization/KSerializer;

    const/4 v1, 0x0

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    check-cast p1, Lf3/r;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x1

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x2

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x3

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x4

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x5

    aget-object v2, v0, v1

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v2, v3}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    const/4 v1, 0x6

    aget-object v0, v0, v1

    iget-object p0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    invoke-virtual {p1, p2, v1, v0, p0}, Lf3/r;->x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    return-object v0
.end method

.method public final component5()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/UserPlaylist;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    return-object v0
.end method

.method public final component6()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    return-object v0
.end method

.method public final component7()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/ExportLibraryLists;
    .locals 9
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
            "Lcom/ar/music/app/data/UserPlaylist;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/ar/music/app/data/ExportLibraryLists;"
        }
    .end annotation

    const-string v0, "likedTrackIds"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "savedAlbumIds"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "followedArtistIds"

    move-object v4, p3

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadedTrackIds"

    move-object v5, p4

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userPlaylists"

    move-object v6, p5

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentlyPlayedIds"

    move-object v7, p6

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "recentSearches"

    move-object/from16 v8, p7

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/ExportLibraryLists;

    move-object v1, v0

    invoke-direct/range {v1 .. v8}, Lcom/ar/music/app/data/ExportLibraryLists;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ExportLibraryLists;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ExportLibraryLists;

    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    iget-object p1, p1, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final getDownloadedTrackIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    return-object v0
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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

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

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    return-object v0
.end method

.method public final getUserPlaylists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/UserPlaylist;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    iget-object v0, p0, Lcom/ar/music/app/data/ExportLibraryLists;->likedTrackIds:Ljava/util/List;

    iget-object v1, p0, Lcom/ar/music/app/data/ExportLibraryLists;->savedAlbumIds:Ljava/util/List;

    iget-object v2, p0, Lcom/ar/music/app/data/ExportLibraryLists;->followedArtistIds:Ljava/util/List;

    iget-object v3, p0, Lcom/ar/music/app/data/ExportLibraryLists;->downloadedTrackIds:Ljava/util/List;

    iget-object v4, p0, Lcom/ar/music/app/data/ExportLibraryLists;->userPlaylists:Ljava/util/List;

    iget-object v5, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentlyPlayedIds:Ljava/util/List;

    iget-object v6, p0, Lcom/ar/music/app/data/ExportLibraryLists;->recentSearches:Ljava/util/List;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "ExportLibraryLists(likedTrackIds="

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", savedAlbumIds="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", followedArtistIds="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", downloadedTrackIds="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", userPlaylists="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", recentlyPlayedIds="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", recentSearches="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
