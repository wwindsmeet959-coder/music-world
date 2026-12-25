.class public final Ld3/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Ld3/m0;

.field public static final b:Ld3/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld3/m0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld3/m0;->a:Ld3/m0;

    sget-object v0, Ld3/Z;->a:Ld3/Z;

    const-string v1, "kotlin.UShort"

    invoke-static {v1, v0}, Ld3/M;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ld3/x;

    move-result-object v0

    sput-object v0, Ld3/m0;->b:Ld3/x;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ld3/m0;->b:Ld3/x;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Decoder;->r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->y()S

    move-result p1

    new-instance v0, Lq2/w;

    invoke-direct {v0, p1}, Lq2/w;-><init>(S)V

    return-object v0
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Ld3/m0;->b:Ld3/x;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lq2/w;

    iget-short p2, p2, Lq2/w;->d:S

    sget-object v0, Ld3/m0;->b:Ld3/x;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;

    move-result-object p1

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->f(S)V

    return-void
.end method
