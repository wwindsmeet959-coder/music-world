.class public final Lu/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lu/w;

.field public final b:Lu/g;

.field public final c:Lu/c;

.field public final d:LC/l;


# direct methods
.method public constructor <init>(Lu/w;Lu/g;Lu/c;LC/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu/i;->a:Lu/w;

    iput-object p2, p0, Lu/i;->b:Lu/g;

    iput-object p3, p0, Lu/i;->c:Lu/c;

    iput-object p4, p0, Lu/i;->d:LC/l;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;LJ/p;I)V
    .locals 8

    const v0, -0x1b900aca

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p1}, LJ/p;->e(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_5

    :cond_7
    :goto_4
    iget-object v1, p0, Lu/i;->a:Lu/w;

    iget-object v4, v1, Lu/w;->r:Lv/B;

    new-instance v1, LS0/q;

    const/4 v2, 0x3

    invoke-direct {v1, p0, p1, v2}, LS0/q;-><init>(Ljava/lang/Object;II)V

    const v2, -0x3128503e

    invoke-static {v2, v1, p3}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    shr-int/lit8 v1, v0, 0x3

    and-int/lit8 v1, v1, 0xe

    or-int/lit16 v1, v1, 0xc00

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int v7, v1, v0

    move-object v2, p2

    move v3, p1

    move-object v6, p3

    invoke-static/range {v2 .. v7}, Ld1/r;->a(Ljava/lang/Object;ILv/B;LR/a;LJ/p;I)V

    :goto_5
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_8

    new-instance v0, Lu/h;

    invoke-direct {v0, p0, p1, p2, p4}, Lu/h;-><init>(Lu/i;ILjava/lang/Object;I)V

    iput-object v0, p3, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public final b(I)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lu/i;->b:Lu/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lu/g;->a:LC/l;

    invoke-virtual {v0, p1}, LC/l;->d(I)Lv/h;

    move-result-object v0

    iget v1, v0, Lv/h;->a:I

    sub-int/2addr p1, v1

    iget-object v0, v0, Lv/h;->c:LI0/h;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c()I
    .locals 1

    iget-object v0, p0, Lu/i;->b:Lu/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lu/g;->a:LC/l;

    iget v0, v0, LC/l;->e:I

    return v0
.end method

.method public final d(I)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lu/i;->d:LC/l;

    iget v1, v0, LC/l;->e:I

    sub-int v1, p1, v1

    if-ltz v1, :cond_0

    iget-object v0, v0, LC/l;->g:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    const-string v2, "<this>"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v2, v0

    add-int/lit8 v2, v2, -0x1

    if-gt v1, v2, :cond_0

    aget-object v0, v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    iget-object v0, p0, Lu/i;->b:Lu/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lu/g;->a:LC/l;

    invoke-virtual {v0, p1}, LC/l;->d(I)Lv/h;

    move-result-object v0

    iget v1, v0, Lv/h;->a:I

    sub-int v1, p1, v1

    iget-object v0, v0, Lv/h;->c:LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LD2/c;

    if-eqz v0, :cond_1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Lv/f;

    invoke-direct {v0, p1}, Lv/f;-><init>(I)V

    :cond_2
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lu/i;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lu/i;

    iget-object p1, p1, Lu/i;->b:Lu/g;

    iget-object v0, p0, Lu/i;->b:Lu/g;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lu/i;->b:Lu/g;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
