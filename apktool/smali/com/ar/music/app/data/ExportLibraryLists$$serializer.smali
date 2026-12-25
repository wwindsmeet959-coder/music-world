.class public final synthetic Lcom/ar/music/app/data/ExportLibraryLists$$serializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/ExportLibraryLists;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld3/w;"
    }
.end annotation

.annotation runtime Lq2/c;
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

.field private static final descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

    invoke-direct {v0}, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

    const/16 v1, 0x8

    sput v1, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->$stable:I

    new-instance v1, Ld3/O;

    const-string v2, "com.ar.music.app.data.ExportLibraryLists"

    const/4 v3, 0x7

    invoke-direct {v1, v2, v0, v3}, Ld3/O;-><init>(Ljava/lang/String;Ld3/w;I)V

    const-string v0, "likedTrackIds"

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "savedAlbumIds"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "followedArtistIds"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "downloadedTrackIds"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "userPlaylists"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "recentlyPlayedIds"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "recentSearches"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    sput-object v1, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/ExportLibraryLists;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v2, v0, v1

    const/4 v3, 0x1

    aget-object v4, v0, v3

    const/4 v5, 0x2

    aget-object v6, v0, v5

    const/4 v7, 0x3

    aget-object v8, v0, v7

    const/4 v9, 0x4

    aget-object v10, v0, v9

    const/4 v11, 0x5

    aget-object v12, v0, v11

    const/4 v13, 0x6

    aget-object v0, v0, v13

    const/4 v14, 0x7

    new-array v14, v14, [Lkotlinx/serialization/KSerializer;

    aput-object v2, v14, v1

    aput-object v4, v14, v3

    aput-object v6, v14, v5

    aput-object v8, v14, v7

    aput-object v10, v14, v9

    aput-object v12, v14, v11

    aput-object v0, v14, v13

    return-object v14
.end method

.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ExportLibraryLists;
    .locals 16

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v1, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {v0, v1}, Lkotlinx/serialization/encoding/Decoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;

    move-result-object v0

    invoke-static {}, Lcom/ar/music/app/data/ExportLibraryLists;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    move v7, v4

    move-object v8, v5

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move v5, v3

    :goto_0
    if-eqz v5, :cond_0

    invoke-interface {v0, v1}, Lc3/a;->m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v6

    packed-switch v6, :pswitch_data_0

    new-instance v0, LZ2/d;

    invoke-direct {v0, v6}, LZ2/d;-><init>(I)V

    throw v0

    :pswitch_0
    const/4 v6, 0x6

    aget-object v15, v2, v6

    invoke-interface {v0, v1, v6, v15, v14}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v14, v6

    check-cast v14, Ljava/util/List;

    or-int/lit8 v7, v7, 0x40

    goto :goto_0

    :pswitch_1
    const/4 v6, 0x5

    aget-object v15, v2, v6

    invoke-interface {v0, v1, v6, v15, v13}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v13, v6

    check-cast v13, Ljava/util/List;

    or-int/lit8 v7, v7, 0x20

    goto :goto_0

    :pswitch_2
    const/4 v6, 0x4

    aget-object v15, v2, v6

    invoke-interface {v0, v1, v6, v15, v12}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v12, v6

    check-cast v12, Ljava/util/List;

    or-int/lit8 v7, v7, 0x10

    goto :goto_0

    :pswitch_3
    const/4 v6, 0x3

    aget-object v15, v2, v6

    invoke-interface {v0, v1, v6, v15, v11}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v11, v6

    check-cast v11, Ljava/util/List;

    or-int/lit8 v7, v7, 0x8

    goto :goto_0

    :pswitch_4
    const/4 v6, 0x2

    aget-object v15, v2, v6

    invoke-interface {v0, v1, v6, v15, v10}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v10, v6

    check-cast v10, Ljava/util/List;

    or-int/lit8 v7, v7, 0x4

    goto :goto_0

    :pswitch_5
    aget-object v6, v2, v3

    invoke-interface {v0, v1, v3, v6, v9}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v9, v6

    check-cast v9, Ljava/util/List;

    or-int/lit8 v7, v7, 0x2

    goto :goto_0

    :pswitch_6
    aget-object v6, v2, v4

    invoke-interface {v0, v1, v4, v6, v8}, Lc3/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Ljava/util/List;

    or-int/lit8 v7, v7, 0x1

    goto :goto_0

    :pswitch_7
    move v5, v4

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lc3/a;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v0, Lcom/ar/music/app/data/ExportLibraryLists;

    const/4 v15, 0x0

    move-object v6, v0

    invoke-direct/range {v6 .. v15}, Lcom/ar/music/app/data/ExportLibraryLists;-><init>(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ld3/W;)V

    return-object v0

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ExportLibraryLists;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ExportLibraryLists;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/ar/music/app/data/ExportLibraryLists;->write$Self$app_release(Lcom/ar/music/app/data/ExportLibraryLists;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {p1, v0}, Lc3/b;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    return-void
.end method

.method public bridge synthetic serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/ar/music/app/data/ExportLibraryLists;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ExportLibraryLists;)V

    return-void
.end method

.method public typeParametersSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Ld3/M;->b:[Lkotlinx/serialization/KSerializer;

    return-object v0
.end method
