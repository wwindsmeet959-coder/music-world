.class public final Ld3/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Ld3/j0;

.field public static final b:Ld3/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld3/j0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld3/j0;->a:Ld3/j0;

    sget-object v0, Ld3/H;->a:Ld3/H;

    const-string v1, "kotlin.ULong"

    invoke-static {v1, v0}, Ld3/M;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ld3/x;

    move-result-object v0

    sput-object v0, Ld3/j0;->b:Ld3/x;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Ld3/j0;->b:Ld3/x;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Decoder;->r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->d()J

    move-result-wide v0

    new-instance p1, Lq2/t;

    invoke-direct {p1, v0, v1}, Lq2/t;-><init>(J)V

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Ld3/j0;->b:Ld3/x;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Lq2/t;

    iget-wide v0, p2, Lq2/t;->d:J

    sget-object p2, Ld3/j0;->b:Ld3/x;

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;

    move-result-object p1

    invoke-interface {p1, v0, v1}, Lkotlinx/serialization/encoding/Encoder;->m(J)V

    return-void
.end method
