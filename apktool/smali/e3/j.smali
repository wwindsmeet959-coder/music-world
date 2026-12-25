.class public final Le3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Le3/j;

.field public static final b:Lb3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Le3/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Le3/j;->a:Le3/j;

    sget-object v0, Lb3/c;->j:Lb3/c;

    const/4 v1, 0x0

    new-array v1, v1, [Lkotlinx/serialization/descriptors/SerialDescriptor;

    new-instance v2, LG1/c;

    const/16 v3, 0x12

    invoke-direct {v2, v3}, LG1/c;-><init>(I)V

    const-string v3, "kotlinx.serialization.json.JsonElement"

    invoke-static {v3, v0, v1, v2}, Lm0/d;->v(Ljava/lang/String;Lp3/d;[Lkotlinx/serialization/descriptors/SerialDescriptor;LD2/c;)Lb3/f;

    move-result-object v0

    sput-object v0, Le3/j;->b:Lb3/f;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, Lr2/x;->e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;

    move-result-object p1

    invoke-virtual {p1}, Lf3/q;->C0()Lkotlinx/serialization/json/b;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Le3/j;->b:Lb3/f;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lkotlinx/serialization/json/b;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/x;->c(Lkotlinx/serialization/encoding/Encoder;)V

    instance-of v0, p2, Lkotlinx/serialization/json/d;

    if-eqz v0, :cond_0

    sget-object v0, Le3/s;->a:Le3/s;

    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    instance-of v0, p2, Lkotlinx/serialization/json/c;

    if-eqz v0, :cond_1

    sget-object v0, Le3/r;->a:Le3/r;

    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    instance-of v0, p2, Lkotlinx/serialization/json/a;

    if-eqz v0, :cond_2

    sget-object v0, Le3/e;->a:Le3/e;

    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :goto_0
    return-void

    :cond_2
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
