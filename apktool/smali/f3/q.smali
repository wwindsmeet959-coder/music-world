.class public final Lf3/q;
.super La/a;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/encoding/Decoder;
.implements Lc3/a;


# instance fields
.field public final l:Le3/c;

.field public final m:Lf3/w;

.field public final n:Lf3/t;

.field public final o:LI0/E;

.field public p:I

.field public final q:Le3/h;

.field public final r:Lf3/k;


# direct methods
.method public constructor <init>(Le3/c;Lf3/w;Lf3/t;Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 1

    const-string v0, "json"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "descriptor"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/q;->l:Le3/c;

    iput-object p2, p0, Lf3/q;->m:Lf3/w;

    iput-object p3, p0, Lf3/q;->n:Lf3/t;

    iget-object p2, p1, Le3/c;->b:LI0/E;

    iput-object p2, p0, Lf3/q;->o:LI0/E;

    const/4 p2, -0x1

    iput p2, p0, Lf3/q;->p:I

    iget-object p1, p1, Le3/c;->a:Le3/h;

    iput-object p1, p0, Lf3/q;->q:Le3/h;

    iget-boolean p1, p1, Le3/h;->f:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance p1, Lf3/k;

    invoke-direct {p1, p4}, Lf3/k;-><init>(Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    :goto_0
    iput-object p1, p0, Lf3/q;->r:Lf3/k;

    return-void
.end method


# virtual methods
.method public final A()F
    .locals 5

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v3, p0, Lf3/q;->l:Le3/c;

    iget-object v3, v3, Le3/c;->a:Le3/h;

    iget-boolean v3, v3, Le3/h;->k:Z

    if-nez v3, :cond_1

    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v0, v1}, Lf3/l;->m(Lf3/t;Ljava/lang/Number;)V

    throw v2

    :cond_1
    :goto_0
    return v1

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'float\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final C0()Lkotlinx/serialization/json/b;
    .locals 3

    new-instance v0, Lf3/p;

    iget-object v1, p0, Lf3/q;->l:Le3/c;

    iget-object v1, v1, Le3/c;->a:Le3/h;

    iget-object v2, p0, Lf3/q;->n:Lf3/t;

    invoke-direct {v0, v1, v2}, Lf3/p;-><init>(Le3/h;Lf3/t;)V

    invoke-virtual {v0}, Lf3/p;->c()Lkotlinx/serialization/json/b;

    move-result-object v0

    return-object v0
.end method

.method public final E()D
    .locals 5

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v1, p0, Lf3/q;->l:Le3/c;

    iget-object v1, v1, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->k:Z

    if-nez v1, :cond_1

    invoke-static {v3, v4}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v0, v1}, Lf3/l;->m(Lf3/t;Ljava/lang/Number;)V

    throw v2

    :cond_1
    :goto_0
    return-wide v3

    :catch_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse type \'double\' for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x6

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;
    .locals 9

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/q;->l:Le3/c;

    invoke-static {v0, p1}, Lf3/l;->l(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lf3/w;

    move-result-object v1

    iget-object v2, p0, Lf3/q;->n:Lf3/t;

    iget-object v3, v2, Lf3/t;->b:LC/l;

    iget v4, v3, LC/l;->e:I

    const/4 v5, 0x1

    add-int/2addr v4, v5

    iput v4, v3, LC/l;->e:I

    iget-object v6, v3, LC/l;->f:Ljava/lang/Object;

    check-cast v6, [Ljava/lang/Object;

    array-length v7, v6

    if-ne v4, v7, :cond_0

    mul-int/lit8 v7, v4, 0x2

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    const-string v8, "copyOf(...)"

    invoke-static {v8, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v6, v3, LC/l;->f:Ljava/lang/Object;

    iget-object v6, v3, LC/l;->g:Ljava/lang/Object;

    check-cast v6, [I

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v6

    invoke-static {v8, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v6, v3, LC/l;->g:Ljava/lang/Object;

    :cond_0
    iget-object v3, v3, LC/l;->f:Ljava/lang/Object;

    check-cast v3, [Ljava/lang/Object;

    aput-object p1, v3, v4

    iget-char v3, v1, Lf3/w;->d:C

    invoke-virtual {v2, v3}, Lf3/t;->g(C)V

    invoke-virtual {v2}, Lf3/t;->r()B

    move-result v3

    const/4 v4, 0x4

    if-eq v3, v4, :cond_3

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eq v3, v5, :cond_2

    const/4 v4, 0x2

    if-eq v3, v4, :cond_2

    const/4 v4, 0x3

    if-eq v3, v4, :cond_2

    iget-object v3, p0, Lf3/q;->m:Lf3/w;

    if-ne v3, v1, :cond_1

    iget-object v3, v0, Le3/c;->a:Le3/h;

    iget-boolean v3, v3, Le3/h;->f:Z

    if-eqz v3, :cond_1

    move-object v3, p0

    goto :goto_0

    :cond_1
    new-instance v3, Lf3/q;

    invoke-direct {v3, v0, v1, v2, p1}, Lf3/q;-><init>(Le3/c;Lf3/w;Lf3/t;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    goto :goto_0

    :cond_2
    new-instance v3, Lf3/q;

    invoke-direct {v3, v0, v1, v2, p1}, Lf3/q;-><init>(Le3/c;Lf3/w;Lf3/t;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    :goto_0
    return-object v3

    :cond_3
    const-string p1, "Unexpected leading comma"

    const/4 v0, 0x6

    const/4 v1, 0x0

    const/4 v3, 0x0

    invoke-static {v2, p1, v1, v3, v0}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 5

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/q;->l:Le3/c;

    iget-object v1, v0, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->b:Z

    const/4 v2, -0x1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->e()I

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    invoke-virtual {p0, p1}, Lf3/q;->m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v1

    if-ne v1, v2, :cond_0

    :cond_1
    iget-object p1, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {p1}, Lf3/t;->v()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v0, v0, Le3/c;->a:Le3/h;

    iget-boolean v0, v0, Le3/h;->n:Z

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, ""

    invoke-static {p1, v0}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_3
    :goto_0
    iget-object v0, p0, Lf3/q;->m:Lf3/w;

    iget-char v0, v0, Lf3/w;->e:C

    invoke-virtual {p1, v0}, Lf3/t;->g(C)V

    iget-object p1, p1, Lf3/t;->b:LC/l;

    iget v0, p1, LC/l;->e:I

    iget-object v1, p1, LC/l;->g:Ljava/lang/Object;

    check-cast v1, [I

    aget v3, v1, v0

    const/4 v4, -0x2

    if-ne v3, v4, :cond_4

    aput v2, v1, v0

    add-int/2addr v0, v2

    iput v0, p1, LC/l;->e:I

    :cond_4
    iget v0, p1, LC/l;->e:I

    if-eq v0, v2, :cond_5

    add-int/2addr v0, v2

    iput v0, p1, LC/l;->e:I

    :cond_5
    return-void
.end method

.method public final c()LI0/E;
    .locals 1

    iget-object v0, p0, Lf3/q;->o:LI0/E;

    return-object v0
.end method

.method public final d()J
    .locals 2

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->h()J

    move-result-wide v0

    return-wide v0
.end method

.method public final f(Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lf3/q;->l:Le3/c;

    iget-object v1, p0, Lf3/q;->n:Lf3/t;

    iget-object v2, v1, Lf3/t;->b:LC/l;

    const-string v3, "Expected "

    const-string v4, "deserializer"

    invoke-static {v4, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v4, 0x0

    :try_start_0
    instance-of v5, p1, LZ2/b;

    if-eqz v5, :cond_7

    iget-object v5, v0, Le3/c;->a:Le3/h;

    iget-boolean v5, v5, Le3/h;->i:Z

    if-eqz v5, :cond_0

    goto/16 :goto_3

    :cond_0
    move-object v5, p1

    check-cast v5, LZ2/b;

    invoke-interface {v5}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v5

    invoke-static {v0, v5}, Lf3/l;->f(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lf3/q;->q:Le3/h;

    iget-boolean v6, v6, Le3/h;->c:Z

    invoke-virtual {v1, v5, v6}, Lf3/t;->q(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    if-nez v5, :cond_6

    instance-of v1, p1, LZ2/b;

    if-eqz v1, :cond_5

    iget-object v1, v0, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->i:Z

    if-eqz v1, :cond_1

    goto/16 :goto_2

    :cond_1
    move-object v1, p1

    check-cast v1, LZ2/b;

    invoke-interface {v1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v1

    invoke-static {v0, v1}, Lf3/l;->f(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lf3/q;->C0()Lkotlinx/serialization/json/b;

    move-result-object v1

    move-object v5, p1

    check-cast v5, LZ2/b;

    invoke-interface {v5}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v5

    invoke-interface {v5}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v5

    instance-of v7, v1, Lkotlinx/serialization/json/c;

    const/4 v8, -0x1

    if-eqz v7, :cond_4

    check-cast v1, Lkotlinx/serialization/json/c;

    invoke-virtual {v1, v0}, Lkotlinx/serialization/json/c;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlinx/serialization/json/b;

    if-eqz v0, :cond_3

    invoke-static {v0}, Le3/i;->a(Lkotlinx/serialization/json/b;)Lkotlinx/serialization/json/d;

    move-result-object v0

    instance-of v3, v0, Lkotlinx/serialization/json/JsonNull;

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Lkotlinx/serialization/json/d;->a()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch LZ2/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto/16 :goto_4

    :cond_3
    :goto_0
    move-object v0, v6

    :goto_1
    :try_start_1
    check-cast p1, LZ2/b;

    invoke-static {p1, p0, v0}, Lm0/d;->L(LZ2/b;Lc3/a;Ljava/lang/String;)V

    throw v6
    :try_end_1
    .catch LZ2/c; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lkotlinx/serialization/json/c;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v8}, Lf3/l;->b(Ljava/lang/String;Ljava/lang/CharSequence;I)Lf3/i;

    move-result-object p1

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-class v0, Lkotlinx/serialization/json/c;

    invoke-static {v0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v0

    invoke-virtual {v0}, LE2/f;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", but had "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v0

    invoke-virtual {v0}, LE2/f;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " as the serialized body of "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " at element: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, LC/l;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v8}, Lf3/l;->b(Ljava/lang/String;Ljava/lang/CharSequence;I)Lf3/i;

    move-result-object p1

    throw p1

    :cond_5
    :goto_2
    invoke-interface {p1, p0}, Lkotlinx/serialization/KSerializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch LZ2/a; {:try_start_2 .. :try_end_2} :catch_0

    return-object p1

    :cond_6
    :try_start_3
    check-cast p1, LZ2/b;

    invoke-static {p1, p0, v5}, Lm0/d;->L(LZ2/b;Lc3/a;Ljava/lang/String;)V

    throw v6
    :try_end_3
    .catch LZ2/c; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    move-exception p1

    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    const/16 v3, 0xa

    invoke-static {v0, v3}, LN2/o;->Y0(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    const-string v5, "."

    invoke-static {v0, v5}, LN2/o;->P0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    const-string v5, ""

    invoke-static {p1, v3, v5}, LN2/o;->V0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v3, 0x2

    invoke-static {v1, v0, v4, p1, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v6

    :cond_7
    :goto_3
    invoke-interface {p1, p0}, Lkotlinx/serialization/KSerializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catch LZ2/a; {:try_start_4 .. :try_end_4} :catch_0

    return-object p1

    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    const-string v1, "at path"

    invoke-static {v0, v1, v4}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    throw p1

    :cond_8
    new-instance v0, LZ2/a;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " at path: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, LC/l;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, LZ2/a;->d:Ljava/util/ArrayList;

    invoke-direct {v0, v2, v1, p1}, LZ2/a;-><init>(Ljava/util/ArrayList;Ljava/lang/String;LZ2/a;)V

    throw v0
.end method

.method public final g()Z
    .locals 12

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->u()I

    move-result v1

    iget-object v2, v0, Lf3/t;->e:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const-string v4, "EOF"

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    if-eq v1, v3, :cond_7

    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/4 v8, 0x1

    const/16 v9, 0x22

    if-ne v3, v9, :cond_0

    add-int/lit8 v1, v1, 0x1

    move v3, v8

    goto :goto_0

    :cond_0
    move v3, v6

    :goto_0
    invoke-virtual {v0, v1}, Lf3/t;->t(I)I

    move-result v1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v10

    if-ge v1, v10, :cond_6

    const/4 v10, -0x1

    if-eq v1, v10, :cond_6

    add-int/lit8 v10, v1, 0x1

    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    or-int/lit8 v1, v1, 0x20

    const/16 v11, 0x66

    if-eq v1, v11, :cond_2

    const/16 v11, 0x74

    if-ne v1, v11, :cond_1

    const-string v1, "rue"

    invoke-virtual {v0, v10, v1}, Lf3/t;->c(ILjava/lang/String;)V

    move v1, v8

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Expected valid boolean literal prefix, but had \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x27

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v6, v7, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_2
    const-string v1, "alse"

    invoke-virtual {v0, v10, v1}, Lf3/t;->c(ILjava/lang/String;)V

    move v1, v6

    :goto_1
    if-eqz v3, :cond_5

    iget v3, v0, Lf3/t;->a:I

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v10

    if-eq v3, v10, :cond_4

    iget v3, v0, Lf3/t;->a:I

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v2, v9, :cond_3

    iget v2, v0, Lf3/t;->a:I

    add-int/2addr v2, v8

    iput v2, v0, Lf3/t;->a:I

    goto :goto_2

    :cond_3
    const-string v1, "Expected closing quotation mark"

    invoke-static {v0, v1, v6, v7, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_4
    invoke-static {v0, v4, v6, v7, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_5
    :goto_2
    return v1

    :cond_6
    invoke-static {v0, v4, v6, v7, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7

    :cond_7
    invoke-static {v0, v4, v6, v7, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v7
.end method

.method public final i()Z
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, Lf3/q;->r:Lf3/k;

    if-eqz v1, :cond_0

    iget-boolean v1, v1, Lf3/k;->b:Z

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    if-nez v1, :cond_1

    iget-object v1, p0, Lf3/q;->n:Lf3/t;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lf3/t;->w(Z)Z

    move-result v1

    if-nez v1, :cond_1

    move v0, v2

    :cond_1
    return v0
.end method

.method public final k()C
    .locals 5

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->j()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-ne v2, v3, :cond_0

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    return v0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expected single char, but got \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-static {v0, v1, v4, v3, v2}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final m(Lkotlinx/serialization/descriptors/SerialDescriptor;)I
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "descriptor"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, Lf3/q;->m:Lf3/w;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    iget-object v4, v0, Lf3/q;->n:Lf3/t;

    const-string v5, "object"

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/16 v10, 0x3a

    iget-object v11, v0, Lf3/q;->l:Le3/c;

    const/4 v12, -0x1

    iget-object v13, v4, Lf3/t;->b:LC/l;

    if-eqz v3, :cond_e

    const/4 v1, 0x2

    if-eq v3, v1, :cond_4

    invoke-virtual {v4}, Lf3/t;->v()Z

    move-result v1

    invoke-virtual {v4}, Lf3/t;->b()Z

    move-result v3

    if-eqz v3, :cond_2

    iget v3, v0, Lf3/q;->p:I

    if-eq v3, v12, :cond_1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "Expected end of the array or comma"

    invoke-static {v4, v1, v7, v9, v8}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v9

    :cond_1
    :goto_0
    add-int/lit8 v12, v3, 0x1

    iput v12, v0, Lf3/q;->p:I

    goto/16 :goto_15

    :cond_2
    if-eqz v1, :cond_2f

    iget-object v1, v11, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->n:Z

    if-eqz v1, :cond_3

    goto/16 :goto_15

    :cond_3
    const-string v1, "array"

    invoke-static {v4, v1}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v9

    :cond_4
    iget v1, v0, Lf3/q;->p:I

    rem-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_5

    move v3, v6

    goto :goto_1

    :cond_5
    move v3, v7

    :goto_1
    if-eqz v3, :cond_6

    if-eq v1, v12, :cond_7

    invoke-virtual {v4}, Lf3/t;->v()Z

    move-result v7

    goto :goto_2

    :cond_6
    invoke-virtual {v4, v10}, Lf3/t;->g(C)V

    :cond_7
    :goto_2
    invoke-virtual {v4}, Lf3/t;->b()Z

    move-result v1

    if-eqz v1, :cond_c

    if-eqz v3, :cond_b

    iget v1, v0, Lf3/q;->p:I

    const/4 v3, 0x4

    if-ne v1, v12, :cond_9

    iget v1, v4, Lf3/t;->a:I

    if-nez v7, :cond_8

    goto :goto_3

    :cond_8
    const-string v2, "Unexpected leading comma"

    invoke-static {v4, v2, v1, v9, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v9

    :cond_9
    iget v1, v4, Lf3/t;->a:I

    if-eqz v7, :cond_a

    goto :goto_3

    :cond_a
    const-string v2, "Expected comma after the key-value pair"

    invoke-static {v4, v2, v1, v9, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v9

    :cond_b
    :goto_3
    iget v1, v0, Lf3/q;->p:I

    add-int/lit8 v12, v1, 0x1

    iput v12, v0, Lf3/q;->p:I

    goto/16 :goto_15

    :cond_c
    if-eqz v7, :cond_2f

    iget-object v1, v11, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->n:Z

    if-eqz v1, :cond_d

    goto/16 :goto_15

    :cond_d
    invoke-static {v4, v5}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v9

    :cond_e
    invoke-virtual {v4}, Lf3/t;->v()Z

    move-result v3

    :goto_4
    invoke-virtual {v4}, Lf3/t;->b()Z

    move-result v14

    const-wide/16 v16, 0x1

    iget-object v12, v0, Lf3/q;->r:Lf3/k;

    if-eqz v14, :cond_27

    iget-object v3, v0, Lf3/q;->q:Le3/h;

    iget-boolean v14, v3, Le3/h;->c:Z

    if-eqz v14, :cond_f

    invoke-virtual {v4}, Lf3/t;->k()Ljava/lang/String;

    move-result-object v18

    :goto_5
    move-object/from16 v9, v18

    goto :goto_6

    :cond_f
    invoke-virtual {v4}, Lf3/t;->d()Ljava/lang/String;

    move-result-object v18

    goto :goto_5

    :goto_6
    invoke-virtual {v4, v10}, Lf3/t;->g(C)V

    invoke-static {v1, v11, v9}, Lf3/l;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;Le3/c;Ljava/lang/String;)I

    move-result v10

    const/4 v8, -0x3

    if-eq v10, v8, :cond_18

    iget-boolean v15, v3, Le3/h;->h:Z

    if-eqz v15, :cond_15

    invoke-interface {v1, v10}, Lkotlinx/serialization/descriptors/SerialDescriptor;->l(I)Z

    move-result v15

    invoke-interface {v1, v10}, Lkotlinx/serialization/descriptors/SerialDescriptor;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v8

    if-eqz v15, :cond_10

    invoke-interface {v8}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result v19

    if-nez v19, :cond_10

    invoke-virtual {v4, v6}, Lf3/t;->w(Z)Z

    move-result v19

    if-eqz v19, :cond_10

    goto :goto_9

    :cond_10
    invoke-interface {v8}, Lkotlinx/serialization/descriptors/SerialDescriptor;->c()Lp3/d;

    move-result-object v6

    sget-object v7, Lb3/g;->k:Lb3/g;

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v8}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result v6

    if-eqz v6, :cond_11

    const/4 v6, 0x0

    invoke-virtual {v4, v6}, Lf3/t;->w(Z)Z

    move-result v7

    if-eqz v7, :cond_11

    goto :goto_a

    :cond_11
    invoke-virtual {v4, v14}, Lf3/t;->s(Z)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_12

    goto :goto_a

    :cond_12
    invoke-static {v8, v11, v6}, Lf3/l;->h(Lkotlinx/serialization/descriptors/SerialDescriptor;Le3/c;Ljava/lang/String;)I

    move-result v6

    iget-object v7, v11, Le3/c;->a:Le3/h;

    iget-boolean v7, v7, Le3/h;->f:Z

    if-nez v7, :cond_13

    invoke-interface {v8}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result v7

    if-eqz v7, :cond_13

    const/4 v7, 0x1

    :goto_7
    const/4 v8, -0x3

    goto :goto_8

    :cond_13
    const/4 v7, 0x0

    goto :goto_7

    :goto_8
    if-ne v6, v8, :cond_15

    if-nez v15, :cond_14

    if-eqz v7, :cond_15

    :cond_14
    invoke-virtual {v4}, Lf3/t;->i()Ljava/lang/String;

    :goto_9
    invoke-virtual {v4}, Lf3/t;->v()Z

    move-result v6

    const/4 v7, 0x0

    goto :goto_c

    :cond_15
    :goto_a
    if-eqz v12, :cond_17

    iget-object v1, v12, Lf3/k;->a:Ld3/s;

    const/16 v3, 0x40

    if-ge v10, v3, :cond_16

    iget-wide v3, v1, Ld3/s;->c:J

    shl-long v5, v16, v10

    or-long/2addr v3, v5

    iput-wide v3, v1, Ld3/s;->c:J

    goto :goto_b

    :cond_16
    ushr-int/lit8 v3, v10, 0x6

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    and-int/lit8 v4, v10, 0x3f

    iget-object v1, v1, Ld3/s;->d:[J

    aget-wide v5, v1, v3

    shl-long v7, v16, v4

    or-long v4, v5, v7

    aput-wide v4, v1, v3

    :cond_17
    :goto_b
    move v12, v10

    goto/16 :goto_15

    :cond_18
    const/4 v6, 0x0

    const/4 v7, 0x1

    :goto_c
    if-eqz v7, :cond_26

    iget-boolean v3, v3, Le3/h;->b:Z

    iget-object v6, v4, Lf3/t;->e:Ljava/lang/String;

    if-eqz v3, :cond_25

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Lf3/t;->r()B

    move-result v7

    const/16 v8, 0x8

    if-eq v7, v8, :cond_19

    const/4 v9, 0x6

    if-eq v7, v9, :cond_19

    invoke-virtual {v4}, Lf3/t;->j()Ljava/lang/String;

    const/4 v10, 0x1

    goto/16 :goto_10

    :cond_19
    :goto_d
    invoke-virtual {v4}, Lf3/t;->r()B

    move-result v7

    const/4 v10, 0x1

    if-ne v7, v10, :cond_1b

    if-eqz v14, :cond_1a

    invoke-virtual {v4}, Lf3/t;->j()Ljava/lang/String;

    goto :goto_d

    :cond_1a
    invoke-virtual {v4}, Lf3/t;->d()Ljava/lang/String;

    goto :goto_d

    :cond_1b
    if-eq v7, v8, :cond_24

    const/4 v9, 0x6

    if-ne v7, v9, :cond_1c

    goto/16 :goto_e

    :cond_1c
    const-string v9, "List is empty."

    const/16 v12, 0x9

    if-ne v7, v12, :cond_1f

    invoke-static {v3}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->byteValue()B

    move-result v7

    if-ne v7, v8, :cond_1e

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1d

    invoke-static {v3}, Lr2/m;->t(Ljava/util/List;)I

    move-result v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_f

    :cond_1d
    new-instance v1, Ljava/util/NoSuchElementException;

    invoke-direct {v1, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    iget v1, v4, Lf3/t;->a:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "found ] instead of } at path: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6, v1}, Lf3/l;->b(Ljava/lang/String;Ljava/lang/CharSequence;I)Lf3/i;

    move-result-object v1

    throw v1

    :cond_1f
    const/4 v12, 0x7

    if-ne v7, v12, :cond_22

    invoke-static {v3}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->byteValue()B

    move-result v7

    const/4 v12, 0x6

    if-ne v7, v12, :cond_21

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_20

    invoke-static {v3}, Lr2/m;->t(Ljava/util/List;)I

    move-result v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_f

    :cond_20
    new-instance v1, Ljava/util/NoSuchElementException;

    invoke-direct {v1, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_21
    iget v1, v4, Lf3/t;->a:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "found } instead of ] at path: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6, v1}, Lf3/l;->b(Ljava/lang/String;Ljava/lang/CharSequence;I)Lf3/i;

    move-result-object v1

    throw v1

    :cond_22
    const/16 v9, 0xa

    if-eq v7, v9, :cond_23

    goto :goto_f

    :cond_23
    const-string v1, "Unexpected end of input due to malformed JSON during ignoring unknown keys"

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v5, 0x0

    invoke-static {v4, v1, v2, v5, v3}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v5

    :cond_24
    :goto_e
    invoke-static {v7}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_f
    invoke-virtual {v4}, Lf3/t;->e()B

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-nez v7, :cond_19

    :goto_10
    invoke-virtual {v4}, Lf3/t;->v()Z

    move-result v3

    move v6, v10

    :goto_11
    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/16 v10, 0x3a

    const/4 v12, -0x1

    goto/16 :goto_4

    :cond_25
    iget v1, v4, Lf3/t;->a:I

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v8, 0x6

    invoke-static {v1, v9, v8}, LN2/o;->J0(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Encountered an unknown key \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x27

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Use \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys."

    invoke-virtual {v4, v2, v3, v1}, Lf3/t;->m(Ljava/lang/String;Ljava/lang/String;I)V

    const/4 v9, 0x0

    throw v9

    :cond_26
    move v3, v6

    const/4 v6, 0x1

    goto :goto_11

    :cond_27
    if-eqz v3, :cond_29

    iget-object v1, v11, Le3/c;->a:Le3/h;

    iget-boolean v1, v1, Le3/h;->n:Z

    if-eqz v1, :cond_28

    goto :goto_12

    :cond_28
    invoke-static {v4, v5}, Lf3/l;->i(Lf3/t;Ljava/lang/String;)V

    throw v9

    :cond_29
    :goto_12
    if-eqz v12, :cond_2e

    iget-object v1, v12, Lf3/k;->a:Ld3/s;

    iget-object v3, v1, Ld3/s;->a:Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-interface {v3}, Lkotlinx/serialization/descriptors/SerialDescriptor;->e()I

    move-result v4

    :cond_2a
    iget-wide v5, v1, Ld3/s;->c:J

    const-wide/16 v8, -0x1

    cmp-long v10, v5, v8

    iget-object v11, v1, Ld3/s;->b:Lf3/j;

    if-eqz v10, :cond_2b

    not-long v5, v5

    invoke-static {v5, v6}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v5

    iget-wide v8, v1, Ld3/s;->c:J

    shl-long v14, v16, v5

    or-long/2addr v8, v14

    iput-wide v8, v1, Ld3/s;->c:J

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v11, v3, v6}, Lf3/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_2a

    move v12, v5

    goto :goto_15

    :cond_2b
    const/16 v5, 0x40

    if-le v4, v5, :cond_2e

    iget-object v1, v1, Ld3/s;->d:[J

    array-length v4, v1

    :goto_13
    if-ge v7, v4, :cond_2e

    add-int/lit8 v5, v7, 0x1

    mul-int/lit8 v6, v5, 0x40

    aget-wide v14, v1, v7

    :goto_14
    cmp-long v10, v14, v8

    if-eqz v10, :cond_2d

    not-long v8, v14

    invoke-static {v8, v9}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v8

    shl-long v9, v16, v8

    or-long/2addr v14, v9

    add-int/2addr v8, v6

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v11, v3, v9}, Lf3/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_2c

    aput-wide v14, v1, v7

    move v12, v8

    goto :goto_15

    :cond_2c
    const-wide/16 v8, -0x1

    goto :goto_14

    :cond_2d
    aput-wide v14, v1, v7

    move v7, v5

    const-wide/16 v8, -0x1

    goto :goto_13

    :cond_2e
    const/4 v12, -0x1

    :cond_2f
    :goto_15
    sget-object v1, Lf3/w;->h:Lf3/w;

    if-eq v2, v1, :cond_30

    iget-object v1, v13, LC/l;->g:Ljava/lang/Object;

    check-cast v1, [I

    iget v2, v13, LC/l;->e:I

    aput v12, v1, v2

    :cond_30
    return v12
.end method

.method public final r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;
    .locals 2

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lf3/s;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lf3/h;

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    iget-object v1, p0, Lf3/q;->l:Le3/c;

    invoke-direct {p1, v0, v1}, Lf3/h;-><init>(Lf3/t;Le3/c;)V

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    return-object p1
.end method

.method public final t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "deserializer"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lf3/w;->h:Lf3/w;

    iget-object v1, p0, Lf3/q;->m:Lf3/w;

    const/4 v2, 0x1

    if-ne v1, v0, :cond_0

    and-int/lit8 v0, p2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lf3/q;->n:Lf3/t;

    const/4 v3, -0x2

    iget-object v1, v1, Lf3/t;->b:LC/l;

    if-eqz v0, :cond_1

    iget-object v4, v1, LC/l;->g:Ljava/lang/Object;

    check-cast v4, [I

    iget v5, v1, LC/l;->e:I

    aget v4, v4, v5

    if-ne v4, v3, :cond_1

    iget-object v4, v1, LC/l;->f:Ljava/lang/Object;

    check-cast v4, [Ljava/lang/Object;

    sget-object v6, Lf3/m;->a:Lf3/m;

    aput-object v6, v4, v5

    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, La/a;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz v0, :cond_3

    iget-object p2, v1, LC/l;->g:Ljava/lang/Object;

    check-cast p2, [I

    iget p3, v1, LC/l;->e:I

    aget p2, p2, p3

    if-eq p2, v3, :cond_2

    add-int/2addr p3, v2

    iput p3, v1, LC/l;->e:I

    iget-object p2, v1, LC/l;->f:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Object;

    array-length p4, p2

    if-ne p3, p4, :cond_2

    mul-int/lit8 p3, p3, 0x2

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    const-string p4, "copyOf(...)"

    invoke-static {p4, p2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p2, v1, LC/l;->f:Ljava/lang/Object;

    iget-object p2, v1, LC/l;->g:Ljava/lang/Object;

    check-cast p2, [I

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object p2

    invoke-static {p4, p2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p2, v1, LC/l;->g:Ljava/lang/Object;

    :cond_2
    iget-object p2, v1, LC/l;->f:Ljava/lang/Object;

    check-cast p2, [Ljava/lang/Object;

    iget p3, v1, LC/l;->e:I

    aput-object p1, p2, p3

    iget-object p2, v1, LC/l;->g:Ljava/lang/Object;

    check-cast p2, [I

    aput v3, p2, p3

    :cond_3
    return-object p1
.end method

.method public final u()I
    .locals 6

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->h()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse int for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v2, v3, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final w()B
    .locals 6

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->h()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-byte v3, v3

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse byte for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v2, v3, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final y()S
    .locals 6

    iget-object v0, p0, Lf3/q;->n:Lf3/t;

    invoke-virtual {v0}, Lf3/t;->h()J

    move-result-wide v1

    long-to-int v3, v1

    int-to-short v3, v3

    int-to-long v4, v3

    cmp-long v4, v1, v4

    if-nez v4, :cond_0

    return v3

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Failed to parse short for input \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v0, v1, v2, v3, v4}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v3
.end method

.method public final z()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lf3/q;->q:Le3/h;

    iget-boolean v0, v0, Le3/h;->c:Z

    iget-object v1, p0, Lf3/q;->n:Lf3/t;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Lf3/t;->k()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lf3/t;->i()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method
