.class public final Le3/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Le3/s;

.field public static final b:Lb3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Le3/s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Le3/s;->a:Le3/s;

    sget-object v0, Lb3/d;->r:Lb3/d;

    const/4 v1, 0x0

    new-array v1, v1, [Lkotlinx/serialization/descriptors/SerialDescriptor;

    new-instance v2, LG1/c;

    const/16 v3, 0x11

    invoke-direct {v2, v3}, LG1/c;-><init>(I)V

    const-string v3, "kotlinx.serialization.json.JsonPrimitive"

    invoke-static {v3, v0, v1, v2}, Lm0/d;->v(Ljava/lang/String;Lp3/d;[Lkotlinx/serialization/descriptors/SerialDescriptor;LD2/c;)Lb3/f;

    move-result-object v0

    sput-object v0, Le3/s;->b:Lb3/f;

    return-void
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lr2/x;->e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;

    move-result-object p1

    invoke-virtual {p1}, Lf3/q;->C0()Lkotlinx/serialization/json/b;

    move-result-object p1

    instance-of v0, p1, Lkotlinx/serialization/json/d;

    if-eqz v0, :cond_0

    check-cast p1, Lkotlinx/serialization/json/d;

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected JSON element, expected JsonPrimitive, had "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, -0x1

    invoke-static {v0, p1, v1}, Lf3/l;->b(Ljava/lang/String;Ljava/lang/CharSequence;I)Lf3/i;

    move-result-object p1

    throw p1
.end method

.method public final getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;
    .locals 1

    sget-object v0, Le3/s;->b:Lb3/f;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lkotlinx/serialization/json/d;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/x;->c(Lkotlinx/serialization/encoding/Encoder;)V

    instance-of v0, p2, Lkotlinx/serialization/json/JsonNull;

    if-eqz v0, :cond_0

    sget-object p2, Le3/p;->a:Le3/p;

    sget-object v0, Lkotlinx/serialization/json/JsonNull;->INSTANCE:Lkotlinx/serialization/json/JsonNull;

    invoke-interface {p1, p2, v0}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget-object v0, Le3/n;->a:Le3/n;

    check-cast p2, Le3/m;

    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
