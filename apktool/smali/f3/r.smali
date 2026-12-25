.class public final Lf3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/serialization/encoding/Encoder;
.implements Lc3/b;


# instance fields
.field public final a:Lf3/d;

.field public final b:Le3/c;

.field public final c:Lf3/w;

.field public final d:[Lf3/r;

.field public final e:LI0/E;

.field public final f:Le3/h;

.field public g:Z

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lf3/d;Le3/c;Lf3/w;[Lf3/r;)V
    .locals 1

    const-string v0, "composer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "json"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf3/r;->a:Lf3/d;

    iput-object p2, p0, Lf3/r;->b:Le3/c;

    iput-object p3, p0, Lf3/r;->c:Lf3/w;

    iput-object p4, p0, Lf3/r;->d:[Lf3/r;

    iget-object p1, p2, Le3/c;->b:LI0/E;

    iput-object p1, p0, Lf3/r;->e:LI0/E;

    iget-object p1, p2, Le3/c;->a:Le3/h;

    iput-object p1, p0, Lf3/r;->f:Le3/h;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p4, :cond_1

    aget-object p2, p4, p1

    if-nez p2, :cond_0

    if-eq p2, p0, :cond_1

    :cond_0
    aput-object p0, p4, p1

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;
    .locals 5

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/r;->b:Le3/c;

    invoke-static {v0, p1}, Lf3/l;->l(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lf3/w;

    move-result-object v1

    iget-char v2, v1, Lf3/w;->d:C

    iget-object v3, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v3, v2}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->a()V

    iget-object v2, p0, Lf3/r;->h:Ljava/lang/String;

    if-eqz v2, :cond_1

    iget-object v4, p0, Lf3/r;->i:Ljava/lang/String;

    if-nez v4, :cond_0

    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v4

    :cond_0
    invoke-virtual {v3}, Lf3/d;->b()V

    invoke-virtual {p0, v2}, Lf3/r;->p(Ljava/lang/String;)V

    const/16 p1, 0x3a

    invoke-virtual {v3, p1}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->l()V

    invoke-virtual {p0, v4}, Lf3/r;->p(Ljava/lang/String;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lf3/r;->h:Ljava/lang/String;

    iput-object p1, p0, Lf3/r;->i:Ljava/lang/String;

    :cond_1
    iget-object p1, p0, Lf3/r;->c:Lf3/w;

    if-ne p1, v1, :cond_2

    return-object p0

    :cond_2
    iget-object p1, p0, Lf3/r;->d:[Lf3/r;

    if-eqz p1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget-object v2, p1, v2

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    new-instance v2, Lf3/r;

    invoke-direct {v2, v3, v0, v1, p1}, Lf3/r;-><init>(Lf3/d;Le3/c;Lf3/w;[Lf3/r;)V

    :goto_0
    return-object v2
.end method

.method public final b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lf3/r;->c:Lf3/w;

    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0}, Lf3/d;->m()V

    invoke-virtual {v0}, Lf3/d;->c()V

    iget-char p1, p1, Lf3/w;->e:C

    invoke-virtual {v0, p1}, Lf3/d;->f(C)V

    return-void
.end method

.method public final c()LI0/E;
    .locals 1

    iget-object v0, p0, Lf3/r;->e:LI0/E;

    return-object v0
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    const-string v1, "null"

    invoke-virtual {v0, v1}, Lf3/d;->i(Ljava/lang/String;)V

    return-void
.end method

.method public final e(D)V
    .locals 3

    iget-boolean v0, p0, Lf3/r;->g:Z

    iget-object v1, p0, Lf3/r;->a:Lf3/d;

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v0

    iget-object v2, v1, Lf3/d;->b:Ljava/lang/Object;

    check-cast v2, LN1/h;

    invoke-virtual {v2, v0}, LN1/h;->l(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, Lf3/r;->f:Le3/h;

    iget-boolean v0, v0, Le3/h;->k:Z

    if-nez v0, :cond_2

    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iget-object p2, v1, Lf3/d;->b:Ljava/lang/Object;

    check-cast p2, LN1/h;

    invoke-virtual {p2}, LN1/h;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lf3/l;->a(Ljava/lang/Number;Ljava/lang/String;)Lf3/i;

    move-result-object p1

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method public final f(S)V
    .locals 1

    iget-boolean v0, p0, Lf3/r;->g:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0, p1}, Lf3/d;->j(S)V

    :goto_0
    return-void
.end method

.method public final g(B)V
    .locals 1

    iget-boolean v0, p0, Lf3/r;->g:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0, p1}, Lf3/d;->e(B)V

    :goto_0
    return-void
.end method

.method public final h(Z)V
    .locals 1

    iget-boolean v0, p0, Lf3/r;->g:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    iget-object v0, v0, Lf3/d;->b:Ljava/lang/Object;

    check-cast v0, LN1/h;

    invoke-virtual {v0, p1}, LN1/h;->l(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final i(I)V
    .locals 1

    iget-boolean v0, p0, Lf3/r;->g:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0, p1}, Lf3/d;->g(I)V

    :goto_0
    return-void
.end method

.method public final j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;
    .locals 5

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lf3/s;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z

    move-result v0

    iget-object v1, p0, Lf3/r;->c:Lf3/w;

    const/4 v2, 0x0

    iget-object v3, p0, Lf3/r;->b:Le3/c;

    iget-object v4, p0, Lf3/r;->a:Lf3/d;

    if-eqz v0, :cond_1

    instance-of p1, v4, Lf3/f;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, v4, Lf3/d;->b:Ljava/lang/Object;

    check-cast p1, LN1/h;

    iget-boolean v0, p0, Lf3/r;->g:Z

    new-instance v4, Lf3/f;

    invoke-direct {v4, p1, v0}, Lf3/f;-><init>(LN1/h;Z)V

    :goto_0
    new-instance p1, Lf3/r;

    invoke-direct {p1, v4, v3, v1, v2}, Lf3/r;-><init>(Lf3/d;Le3/c;Lf3/w;[Lf3/r;)V

    goto :goto_2

    :cond_1
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->g()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Le3/i;->a:Ld3/x;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    instance-of p1, v4, Lf3/e;

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object p1, v4, Lf3/d;->b:Ljava/lang/Object;

    check-cast p1, LN1/h;

    iget-boolean v0, p0, Lf3/r;->g:Z

    new-instance v4, Lf3/e;

    invoke-direct {v4, p1, v0}, Lf3/e;-><init>(LN1/h;Z)V

    :goto_1
    new-instance p1, Lf3/r;

    invoke-direct {p1, v4, v3, v1, v2}, Lf3/r;-><init>(Lf3/d;Le3/c;Lf3/w;[Lf3/r;)V

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lf3/r;->h:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lf3/r;->i:Ljava/lang/String;

    :cond_4
    move-object p1, p0

    :goto_2
    return-object p1
.end method

.method public final k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V
    .locals 5

    const-string v0, "serializer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/r;->b:Le3/c;

    iget-object v1, v0, Le3/c;->a:Le3/h;

    iget-boolean v2, v1, Le3/h;->i:Z

    if-eqz v2, :cond_0

    invoke-interface {p1, p0, p2}, Lkotlinx/serialization/KSerializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    instance-of v2, p1, LZ2/b;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v1, v1, Le3/h;->p:Le3/a;

    sget-object v4, Le3/a;->d:Le3/a;

    if-eq v1, v4, :cond_5

    goto :goto_0

    :cond_1
    iget-object v1, v1, Le3/h;->p:Le3/a;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_5

    const/4 v4, 0x1

    if-eq v1, v4, :cond_3

    const/4 v0, 0x2

    if-ne v1, v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_3
    invoke-interface {p1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v1

    invoke-interface {v1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->c()Lp3/d;

    move-result-object v1

    sget-object v4, Lb3/h;->j:Lb3/h;

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    sget-object v4, Lb3/h;->m:Lb3/h;

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    :cond_4
    :goto_0
    invoke-interface {p1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v1

    invoke-static {v0, v1}, Lf3/l;->f(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/String;

    move-result-object v3

    :cond_5
    :goto_1
    if-eqz v2, :cond_7

    check-cast p1, LZ2/b;

    if-nez p2, :cond_6

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Value for serializer "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {p1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " should always be non-null. Please report issue to the kotlinx.serialization tracker."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Lkotlinx/serialization/encoding/Encoder;->c()LI0/E;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "baseClass"

    const/4 v0, 0x0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1

    :cond_7
    if-eqz v3, :cond_8

    invoke-interface {p1}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v3, p0, Lf3/r;->h:Ljava/lang/String;

    iput-object v0, p0, Lf3/r;->i:Ljava/lang/String;

    :cond_8
    invoke-interface {p1, p0, p2}, Lkotlinx/serialization/KSerializer;->serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V

    :goto_2
    return-void
.end method

.method public final l(F)V
    .locals 3

    iget-boolean v0, p0, Lf3/r;->g:Z

    iget-object v1, p0, Lf3/r;->a:Lf3/d;

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v0

    iget-object v2, v1, Lf3/d;->b:Ljava/lang/Object;

    check-cast v2, LN1/h;

    invoke-virtual {v2, v0}, LN1/h;->l(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, Lf3/r;->f:Le3/h;

    iget-boolean v0, v0, Le3/h;->k:Z

    if-nez v0, :cond_2

    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object v0, v1, Lf3/d;->b:Ljava/lang/Object;

    check-cast v0, LN1/h;

    invoke-virtual {v0}, LN1/h;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lf3/l;->a(Ljava/lang/Number;Ljava/lang/String;)Lf3/i;

    move-result-object p1

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method public final m(J)V
    .locals 1

    iget-boolean v0, p0, Lf3/r;->g:Z

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0, p1, p2}, Lf3/d;->h(J)V

    :goto_0
    return-void
.end method

.method public final n(C)V
    .locals 0

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    return-void
.end method

.method public final o(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lf3/r;->f:Le3/h;

    iget-boolean p1, p1, Le3/h;->a:Z

    return p1
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/r;->a:Lf3/d;

    invoke-virtual {v0, p1}, Lf3/d;->k(Ljava/lang/String;)V

    return-void
.end method

.method public final q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "serializer"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez p4, :cond_0

    iget-object v0, p0, Lf3/r;->f:Le3/h;

    iget-boolean v0, v0, Le3/h;->f:Z

    if-eqz v0, :cond_3

    :cond_0
    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "serializer"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-interface {p3}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-interface {p0, p3, p4}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    if-nez p4, :cond_2

    invoke-interface {p0}, Lkotlinx/serialization/encoding/Encoder;->d()V

    goto :goto_0

    :cond_2
    invoke-interface {p0, p3, p4}, Lkotlinx/serialization/encoding/Encoder;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    :cond_3
    :goto_0
    return-void
.end method

.method public final r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0, p1}, Lkotlinx/serialization/encoding/Encoder;->a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/b;

    move-result-object p1

    return-object p1
.end method

.method public final s(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p0, p3}, Lf3/r;->h(Z)V

    return-void
.end method

.method public final t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V
    .locals 7

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf3/r;->c:Lf3/w;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/16 v1, 0x2c

    const/4 v2, 0x1

    iget-object v3, p0, Lf3/r;->a:Lf3/d;

    if-eq v0, v2, :cond_6

    const/16 v4, 0x3a

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eq v0, v6, :cond_3

    const/4 v6, 0x3

    if-eq v0, v6, :cond_1

    iget-boolean v0, v3, Lf3/d;->a:Z

    if-nez v0, :cond_0

    invoke-virtual {v3, v1}, Lf3/d;->f(C)V

    :cond_0
    invoke-virtual {v3}, Lf3/d;->b()V

    iget-object v0, p0, Lf3/r;->b:Le3/c;

    const-string v1, "json"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, p1}, Lf3/l;->k(Le3/c;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-interface {p1, p2}, Lkotlinx/serialization/descriptors/SerialDescriptor;->f(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->p(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->l()V

    goto :goto_1

    :cond_1
    if-nez p2, :cond_2

    iput-boolean v2, p0, Lf3/r;->g:Z

    :cond_2
    if-ne p2, v2, :cond_8

    invoke-virtual {v3, v1}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->l()V

    iput-boolean v5, p0, Lf3/r;->g:Z

    goto :goto_1

    :cond_3
    iget-boolean p1, v3, Lf3/d;->a:Z

    if-nez p1, :cond_5

    rem-int/2addr p2, v6

    if-nez p2, :cond_4

    invoke-virtual {v3, v1}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->b()V

    goto :goto_0

    :cond_4
    invoke-virtual {v3, v4}, Lf3/d;->f(C)V

    invoke-virtual {v3}, Lf3/d;->l()V

    move v2, v5

    :goto_0
    iput-boolean v2, p0, Lf3/r;->g:Z

    goto :goto_1

    :cond_5
    iput-boolean v2, p0, Lf3/r;->g:Z

    invoke-virtual {v3}, Lf3/d;->b()V

    goto :goto_1

    :cond_6
    iget-boolean p1, v3, Lf3/d;->a:Z

    if-nez p1, :cond_7

    invoke-virtual {v3, v1}, Lf3/d;->f(C)V

    :cond_7
    invoke-virtual {v3}, Lf3/d;->b()V

    :cond_8
    :goto_1
    return-void
.end method

.method public final u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p0, p3}, Lf3/r;->l(F)V

    return-void
.end method

.method public final v(Ld3/Q;I)Lkotlinx/serialization/encoding/Encoder;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p1, p2}, Ld3/E;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf3/r;->j(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;

    move-result-object p1

    return-object p1
.end method

.method public final w(IILkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p3, p1}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p0, p2}, Lf3/r;->i(I)V

    return-void
.end method

.method public final x(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "serializer"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p0, p3, p4}, Lf3/r;->k(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    return-void
.end method

.method public final y(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "value"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {p0, p3}, Lf3/r;->p(Ljava/lang/String;)V

    return-void
.end method
