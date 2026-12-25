.class public final synthetic Lcom/ar/music/app/data/ImportedPlaylist$$serializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/ImportedPlaylist;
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

.field public static final INSTANCE:Lcom/ar/music/app/data/ImportedPlaylist$$serializer;

.field private static final descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;

    invoke-direct {v0}, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedPlaylist$$serializer;

    const/16 v1, 0x8

    sput v1, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->$stable:I

    new-instance v1, Ld3/O;

    const-string v2, "com.ar.music.app.data.ImportedPlaylist"

    const/4 v3, 0x5

    invoke-direct {v1, v2, v0, v3}, Ld3/O;-><init>(Ljava/lang/String;Ld3/w;I)V

    const-string v0, "name"

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "description"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "trackIds"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "artStyle"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "createdAt"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    sput-object v1, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    invoke-static {}, Lcom/ar/music/app/data/ImportedPlaylist;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v0

    sget-object v1, Ld3/a0;->a:Ld3/a0;

    invoke-static {v1}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v2

    const/4 v3, 0x2

    aget-object v0, v0, v3

    invoke-static {v0}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v0

    invoke-static {v1}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v4

    const/4 v5, 0x5

    new-array v5, v5, [Lkotlinx/serialization/KSerializer;

    const/4 v6, 0x0

    aput-object v1, v5, v6

    const/4 v1, 0x1

    aput-object v2, v5, v1

    aput-object v0, v5, v3

    const/4 v0, 0x3

    aput-object v4, v5, v0

    sget-object v0, Ld3/H;->a:Ld3/H;

    const/4 v1, 0x4

    aput-object v0, v5, v1

    return-object v5
.end method

.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ImportedPlaylist;
    .locals 17

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v1, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {v0, v1}, Lkotlinx/serialization/encoding/Decoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;

    move-result-object v0

    invoke-static {}, Lcom/ar/music/app/data/ImportedPlaylist;->access$get$childSerializers$cp()[Lkotlinx/serialization/KSerializer;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    move v9, v4

    move-object v10, v5

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-wide v14, v6

    move v5, v3

    :goto_0
    if-eqz v5, :cond_6

    invoke-interface {v0, v1}, Lc3/a;->m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v6

    const/4 v7, -0x1

    if-eq v6, v7, :cond_5

    if-eqz v6, :cond_4

    if-eq v6, v3, :cond_3

    const/4 v7, 0x2

    if-eq v6, v7, :cond_2

    const/4 v7, 0x3

    if-eq v6, v7, :cond_1

    const/4 v7, 0x4

    if-ne v6, v7, :cond_0

    invoke-interface {v0, v1, v7}, Lc3/a;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J

    move-result-wide v14

    or-int/lit8 v9, v9, 0x10

    goto :goto_0

    :cond_0
    new-instance v0, LZ2/d;

    invoke-direct {v0, v6}, LZ2/d;-><init>(I)V

    throw v0

    :cond_1
    sget-object v6, Ld3/a0;->a:Ld3/a0;

    invoke-interface {v0, v1, v7, v6, v13}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v13, v6

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x8

    goto :goto_0

    :cond_2
    aget-object v6, v2, v7

    invoke-interface {v0, v1, v7, v6, v12}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v12, v6

    check-cast v12, Ljava/util/List;

    or-int/lit8 v9, v9, 0x4

    goto :goto_0

    :cond_3
    sget-object v6, Ld3/a0;->a:Ld3/a0;

    invoke-interface {v0, v1, v3, v6, v11}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v11, v6

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x2

    goto :goto_0

    :cond_4
    invoke-interface {v0, v1, v4}, Lc3/a;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;

    move-result-object v10

    or-int/lit8 v9, v9, 0x1

    goto :goto_0

    :cond_5
    move v5, v4

    goto :goto_0

    :cond_6
    invoke-interface {v0, v1}, Lc3/a;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance v0, Lcom/ar/music/app/data/ImportedPlaylist;

    const/16 v16, 0x0

    move-object v8, v0

    invoke-direct/range {v8 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLd3/W;)V

    return-object v0
.end method

.method public bridge synthetic deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ImportedPlaylist;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ImportedPlaylist;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v0, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/ar/music/app/data/ImportedPlaylist;->write$Self$app_release(Lcom/ar/music/app/data/ImportedPlaylist;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {p1, v0}, Lc3/b;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    return-void
.end method

.method public bridge synthetic serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/ar/music/app/data/ImportedPlaylist;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ImportedPlaylist$$serializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ImportedPlaylist;)V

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
