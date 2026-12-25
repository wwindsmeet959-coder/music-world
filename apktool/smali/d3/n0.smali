.class public final Ld3/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final b:Ld3/n0;


# instance fields
.field public final synthetic a:Ld3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ld3/n0;

    invoke-direct {v0}, Ld3/n0;-><init>()V

    sput-object v0, Ld3/n0;->b:Ld3/n0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld3/L;

    invoke-direct {v0}, Ld3/L;-><init>()V

    iput-object v0, p0, Ld3/n0;->a:Ld3/L;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ld3/n0;->a:Ld3/L;

    invoke-virtual {v0, p1}, Ld3/L;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    iget-object v0, p0, Ld3/n0;->a:Ld3/L;

    invoke-virtual {v0}, Ld3/L;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lq2/y;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ld3/n0;->a:Ld3/L;

    invoke-virtual {v0, p1, p2}, Ld3/L;->serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V

    return-void
.end method
