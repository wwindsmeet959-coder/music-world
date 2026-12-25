.class public final synthetic Lcom/ar/music/app/data/ImportedPayload$$serializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/ImportedPayload;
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

.field public static final INSTANCE:Lcom/ar/music/app/data/ImportedPayload$$serializer;

.field private static final descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ar/music/app/data/ImportedPayload$$serializer;

    invoke-direct {v0}, Lcom/ar/music/app/data/ImportedPayload$$serializer;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/ImportedPayload$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedPayload$$serializer;

    const/16 v1, 0x8

    sput v1, Lcom/ar/music/app/data/ImportedPayload$$serializer;->$stable:I

    new-instance v1, Ld3/O;

    const-string v2, "com.ar.music.app.data.ImportedPayload"

    const/4 v3, 0x3

    invoke-direct {v1, v2, v0, v3}, Ld3/O;-><init>(Ljava/lang/String;Ld3/w;I)V

    const-string v0, "settings"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "library"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    const-string v0, "queue"

    invoke-virtual {v1, v0, v2}, Ld3/O;->m(Ljava/lang/String;Z)V

    sput-object v1, Lcom/ar/music/app/data/ImportedPayload$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[Lkotlinx/serialization/KSerializer;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    invoke-static {v0}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v0

    sget-object v1, Lcom/ar/music/app/data/ImportedLibrary$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedLibrary$$serializer;

    invoke-static {v1}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v1

    sget-object v2, Lcom/ar/music/app/data/ImportedQueue$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedQueue$$serializer;

    invoke-static {v2}, Lp3/d;->E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;

    move-result-object v2

    const/4 v3, 0x3

    new-array v3, v3, [Lkotlinx/serialization/KSerializer;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const/4 v0, 0x1

    aput-object v1, v3, v0

    const/4 v0, 0x2

    aput-object v2, v3, v0

    return-object v3
.end method

.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ImportedPayload;
    .locals 10

    const-string v0, "decoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v0, Lcom/ar/music/app/data/ImportedPayload$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Decoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v2

    move-object v6, v3

    move-object v7, v6

    move-object v8, v7

    move v3, v1

    :goto_0
    if-eqz v3, :cond_4

    invoke-interface {p1, v0}, Lc3/a;->m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v4

    const/4 v9, -0x1

    if-eq v4, v9, :cond_3

    if-eqz v4, :cond_2

    if-eq v4, v1, :cond_1

    const/4 v9, 0x2

    if-ne v4, v9, :cond_0

    sget-object v4, Lcom/ar/music/app/data/ImportedQueue$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedQueue$$serializer;

    invoke-interface {p1, v0, v9, v4, v8}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Lcom/ar/music/app/data/ImportedQueue;

    or-int/lit8 v5, v5, 0x4

    goto :goto_0

    :cond_0
    new-instance p1, LZ2/d;

    invoke-direct {p1, v4}, LZ2/d;-><init>(I)V

    throw p1

    :cond_1
    sget-object v4, Lcom/ar/music/app/data/ImportedLibrary$$serializer;->INSTANCE:Lcom/ar/music/app/data/ImportedLibrary$$serializer;

    invoke-interface {p1, v0, v1, v4, v7}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, Lcom/ar/music/app/data/ImportedLibrary;

    or-int/lit8 v5, v5, 0x2

    goto :goto_0

    :cond_2
    sget-object v4, Lcom/ar/music/app/data/Settings$$serializer;->INSTANCE:Lcom/ar/music/app/data/Settings$$serializer;

    invoke-interface {p1, v0, v2, v4, v6}, Lc3/a;->q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Lcom/ar/music/app/data/Settings;

    or-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    move v3, v2

    goto :goto_0

    :cond_4
    invoke-interface {p1, v0}, Lc3/a;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    new-instance p1, Lcom/ar/music/app/data/ImportedPayload;

    const/4 v9, 0x0

    move-object v4, p1

    invoke-direct/range {v4 .. v9}, Lcom/ar/music/app/data/ImportedPayload;-><init>(ILcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ImportedLibrary;Lcom/ar/music/app/data/ImportedQueue;Ld3/W;)V

    return-object p1
.end method

.method public bridge synthetic deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/ImportedPayload$$serializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Lcom/ar/music/app/data/ImportedPayload;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/ImportedPayload$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ImportedPayload;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    sget-object v0, Lcom/ar/music/app/data/ImportedPayload$$serializer;->descriptor:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/ar/music/app/data/ImportedPayload;->write$Self$app_release(Lcom/ar/music/app/data/ImportedPayload;Lc3/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {p1, v0}, Lc3/b;->b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    return-void
.end method

.method public bridge synthetic serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/ar/music/app/data/ImportedPayload;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/ImportedPayload$$serializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Lcom/ar/music/app/data/ImportedPayload;)V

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
