.class public final Le3/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Le3/p;

.field public static final b:Lb3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Le3/p;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Le3/p;->a:Le3/p;

    sget-object v0, Lb3/g;->k:Lb3/g;

    const/4 v1, 0x0

    new-array v1, v1, [Lkotlinx/serialization/descriptors/SerialDescriptor;

    new-instance v2, LG1/c;

    const/16 v3, 0x11

    invoke-direct {v2, v3}, LG1/c;-><init>(I)V

    const-string v3, "kotlinx.serialization.json.JsonNull"

    invoke-static {v3, v0, v1, v2}, Lm0/d;->v(Ljava/lang/String;Lp3/d;[Lkotlinx/serialization/descriptors/SerialDescriptor;LD2/c;)Lb3/f;

    move-result-object v0

    sput-object v0, Le3/p;->b:Lb3/f;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lr2/x;->e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->i()Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Lkotlinx/serialization/json/JsonNull;->INSTANCE:Lkotlinx/serialization/json/JsonNull;

    return-object p1

    :cond_0
    new-instance p1, Lf3/i;

    const-string v0, "Expected \'null\' literal"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Le3/p;->b:Lb3/f;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lkotlinx/serialization/json/JsonNull;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/x;->c(Lkotlinx/serialization/encoding/Encoder;)V

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Encoder;->d()V

    return-void
.end method
