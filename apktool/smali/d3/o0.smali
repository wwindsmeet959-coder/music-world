.class public final Ld3/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Ld3/o0;

.field public static final b:Ld3/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld3/o0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld3/o0;->a:Ld3/o0;

    new-instance v0, Ld3/T;

    sget-object v1, Lb3/d;->r:Lb3/d;

    const-string v2, "kotlin.uuid.Uuid"

    invoke-direct {v0, v2, v1}, Ld3/T;-><init>(Ljava/lang/String;Lb3/e;)V

    sput-object v0, Ld3/o0;->b:Ld3/T;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 11

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->z()Ljava/lang/String;

    move-result-object p1

    const-string v0, "uuidString"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x24

    if-ne v0, v1, :cond_1

    const/4 v0, 0x0

    const/16 v2, 0x8

    invoke-static {v0, v2, p1}, LN2/d;->b(IILjava/lang/String;)J

    move-result-wide v3

    invoke-static {v2, p1}, LG2/a;->g(ILjava/lang/String;)V

    const/16 v0, 0x9

    const/16 v2, 0xd

    invoke-static {v0, v2, p1}, LN2/d;->b(IILjava/lang/String;)J

    move-result-wide v5

    invoke-static {v2, p1}, LG2/a;->g(ILjava/lang/String;)V

    const/16 v0, 0xe

    const/16 v2, 0x12

    invoke-static {v0, v2, p1}, LN2/d;->b(IILjava/lang/String;)J

    move-result-wide v7

    invoke-static {v2, p1}, LG2/a;->g(ILjava/lang/String;)V

    const/16 v0, 0x13

    const/16 v2, 0x17

    invoke-static {v0, v2, p1}, LN2/d;->b(IILjava/lang/String;)J

    move-result-wide v9

    invoke-static {v2, p1}, LG2/a;->g(ILjava/lang/String;)V

    const/16 v0, 0x18

    invoke-static {v0, v1, p1}, LN2/d;->b(IILjava/lang/String;)J

    move-result-wide v0

    const/16 p1, 0x20

    shl-long v2, v3, p1

    const/16 p1, 0x10

    shl-long v4, v5, p1

    or-long/2addr v2, v4

    or-long/2addr v2, v7

    const/16 p1, 0x30

    shl-long v4, v9, p1

    or-long/2addr v0, v4

    const-wide/16 v4, 0x0

    cmp-long p1, v2, v4

    if-nez p1, :cond_0

    cmp-long p1, v0, v4

    if-nez p1, :cond_0

    sget-object p1, LP2/a;->f:LP2/a;

    goto :goto_0

    :cond_0
    new-instance p1, LP2/a;

    invoke-direct {p1, v2, v3, v0, v1}, LP2/a;-><init>(JJ)V

    :goto_0
    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Expected a 36-char string in the standard uuid format."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Ld3/o0;->b:Ld3/T;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LP2/a;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, LP2/a;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->p(Ljava/lang/String;)V

    return-void
.end method
