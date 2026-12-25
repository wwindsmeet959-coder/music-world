.class public final Le3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/KSerializer;


# static fields
.field public static final a:Le3/n;

.field public static final b:Ld3/T;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Le3/n;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Le3/n;->a:Le3/n;

    sget-object v0, Lb3/d;->r:Lb3/d;

    const-string v1, "kotlinx.serialization.json.JsonLiteral"

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, Ld3/U;->a:Ls2/e;

    invoke-virtual {v2}, Ls2/e;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, LO/i;

    invoke-virtual {v2}, LO/i;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    move-object v3, v2

    check-cast v3, Ln1/c;

    invoke-virtual {v3}, Ln1/c;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    move-object v3, v2

    check-cast v3, Ls2/c;

    invoke-virtual {v3}, Ls2/c;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlinx/serialization/KSerializer;

    invoke-interface {v3}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v4

    invoke-interface {v4}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v2

    invoke-virtual {v2}, LE2/f;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LN2/p;->i0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v2, Ld3/T;

    invoke-direct {v2, v1, v0}, Ld3/T;-><init>(Ljava/lang/String;Lb3/e;)V

    sput-object v2, Le3/n;->b:Ld3/T;

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Blank serial names are prohibited"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lr2/x;->e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;

    move-result-object p1

    invoke-virtual {p1}, Lf3/q;->C0()Lkotlinx/serialization/json/b;

    move-result-object p1

    instance-of v0, p1, Le3/m;

    if-eqz v0, :cond_0

    check-cast p1, Le3/m;

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected JSON element, expected JsonLiteral, had "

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

    sget-object v0, Le3/n;->b:Ld3/T;

    return-object v0
.end method

.method public final serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Le3/m;

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/x;->c(Lkotlinx/serialization/encoding/Encoder;)V

    iget-boolean v0, p2, Le3/m;->d:Z

    iget-object v1, p2, Le3/m;->f:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/Encoder;->p(Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    iget-object p2, p2, Le3/m;->e:Lkotlinx/serialization/descriptors/SerialDescriptor;

    if-eqz p2, :cond_1

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;

    move-result-object p1

    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/Encoder;->p(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {v1}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-interface {p1, v0, v1}, Lkotlinx/serialization/encoding/Encoder;->m(J)V

    goto :goto_1

    :cond_2
    invoke-static {v1}, LG2/a;->P(Ljava/lang/String;)Lq2/t;

    move-result-object p2

    if-eqz p2, :cond_3

    sget-object v0, Ld3/j0;->b:Ld3/x;

    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/Encoder;->j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;

    move-result-object p1

    iget-wide v0, p2, Lq2/t;->d:J

    invoke-interface {p1, v0, v1}, Lkotlinx/serialization/encoding/Encoder;->m(J)V

    goto :goto_1

    :cond_3
    invoke-static {v1}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-interface {p1, v0, v1}, Lkotlinx/serialization/encoding/Encoder;->e(D)V

    goto :goto_1

    :cond_4
    const-string p2, "true"

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_5
    const-string p2, "false"

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_6
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_7

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/Encoder;->h(Z)V

    goto :goto_1

    :cond_7
    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/Encoder;->p(Ljava/lang/String;)V

    :goto_1
    return-void
.end method
